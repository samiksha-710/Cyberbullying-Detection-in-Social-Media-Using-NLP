package com.mycompany.servlets;

import com.major.ocr.OCRUtil;
import org.json.JSONObject;

import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

@WebServlet("/ImageCommentServlet")
@MultipartConfig
public class ImageCommentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // ---------- 1. CHECK IMAGE ----------
        Part filePart = request.getPart("image");
        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("error", "Please upload an image first!");
            request.getRequestDispatcher("comment.jsp").forward(request, response);
            return;
        }

        // ---------- 2. SAVE IMAGE ----------
        String uploadPath = getServletContext().getRealPath("/") + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
        File uploadedFile = new File(uploadDir, fileName);
        filePart.write(uploadedFile.getAbsolutePath());

        // ---------- 3. OCR EXTRACTION ----------
        String extractedText = OCRUtil.extractTextFromImage(uploadedFile);
        System.out.println("🔍 OCR OUTPUT: " + extractedText);

        if (extractedText == null || extractedText.trim().isEmpty()) {
            request.setAttribute("error", "OCR failed to extract text! Please upload a clear image.");
            request.getRequestDispatcher("comment.jsp").forward(request, response);
            return;
        }

        // ---------- 4. SEND TEXT TO PYTHON API ----------
        String apiUrl = "http://127.0.0.1:5000/predict";
        JSONObject requestBody = new JSONObject();
        requestBody.put("text", extractedText);

        String apiResult = "";
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // Send request
            OutputStream os = conn.getOutputStream();
            os.write(requestBody.toString().getBytes());
            os.flush();
            os.close();

            // Read response
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder apiResponse = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                apiResponse.append(line);
            }
            br.close();

            apiResult = apiResponse.toString();

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to connect to Sentiment API! Make sure sentiment_api.py is running.");
            request.getRequestDispatcher("comment.jsp").forward(request, response);
            return;
        }

        // ---------- 5. PARSE JSON SAFELY ----------
        JSONObject jsonResponse;
        try {
            jsonResponse = new JSONObject(apiResult);
        } catch (Exception ex) {
            request.setAttribute("error",
                    "API returned invalid response (not JSON). Start Python API again!");
            request.getRequestDispatcher("comment.jsp").forward(request, response);
            return;
        }

        // ---------- 6. SEND RESULT BACK TO JSP ----------
        request.setAttribute("positive", jsonResponse.optInt("positive", 0));
        request.setAttribute("neutral", jsonResponse.optInt("neutral", 0));
        request.setAttribute("negative", jsonResponse.optInt("negative", 0));
        request.setAttribute("comments_analyzed", extractedText);

        request.getRequestDispatcher("comment.jsp").forward(request, response);
    }
}
