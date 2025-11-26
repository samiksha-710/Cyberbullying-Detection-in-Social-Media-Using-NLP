package com.major.ocr;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.*;
import java.io.File;

public class OCRUtil {

    public static String extractTextFromImage(File imageFile) {

        try {
            // READ IMAGE
            BufferedImage img = ImageIO.read(imageFile);
            if (img == null) {
                System.err.println("❌ ERROR: Image could not be read");
                return "";
            }

            // -------------------------------
            // 1. Convert to grayscale
            // -------------------------------
            BufferedImage gray = new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
            Graphics2D g = gray.createGraphics();
            g.drawImage(img, 0, 0, null);
            g.dispose();

            // -------------------------------
            // 2. Increase contrast
            // -------------------------------
            RescaleOp rescaleOp = new RescaleOp(1.8f, 10, null);
            BufferedImage contrastImg = rescaleOp.filter(gray, null);

            // -------------------------------
            // 3. Sharpen image
            // -------------------------------
            float[] sharpKernel = {
                    0, -1, 0,
                    -1, 5, -1,
                    0, -1, 0
            };
            ConvolveOp convolveOp = new ConvolveOp(new Kernel(3, 3, sharpKernel));
            BufferedImage sharpImg = convolveOp.filter(contrastImg, null);

            // -------------------------------
            // 4. Binarize (threshold)
            // -------------------------------
            BufferedImage finalImage = new BufferedImage(sharpImg.getWidth(), sharpImg.getHeight(), BufferedImage.TYPE_BYTE_BINARY);
            Graphics2D g2 = finalImage.createGraphics();
            g2.drawImage(sharpImg, 0, 0, null);
            g2.dispose();

            // Debug cleaned image
            File cleanedOutput = new File(imageFile.getParent(), "cleaned_debug.png");
            ImageIO.write(finalImage, "png", cleanedOutput);

            // -------------------------------
            // 5. TESSERACT CONFIGURATION
            // -------------------------------
            ITesseract tesseract = new Tesseract();

            // FIXED DATAPATH: MUST point to folder containing tessdata
            tesseract.setDatapath("D:/Tesseract-OCR/tessdata");

            // Language
            tesseract.setLanguage("eng");

            // ACCURACY MODES
            tesseract.setOcrEngineMode(1); // OEM_LSTM_ONLY
            tesseract.setPageSegMode(3);   // PSM_AUTO

            // -------------------------------
            // 6. PERFORM OCR
            // -------------------------------
            String result = tesseract.doOCR(finalImage);

            if (result == null) return "";

            // Clean output
            result = result
                    .replaceAll("[^\\p{L}\\p{N}@._:!?,'\\s-]", " ")
                    .replaceAll("\\s+", " ")
                    .trim();

            System.out.println("✔ Extracted Text: " + result);
            return result;

        } catch (TesseractException tex) {
            tex.printStackTrace();
            return "";
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }
}
