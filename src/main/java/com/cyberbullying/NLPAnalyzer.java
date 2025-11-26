package com.cyberbullying;

import edu.stanford.nlp.pipeline.*;
import edu.stanford.nlp.ling.CoreAnnotations.SentencesAnnotation;
import edu.stanford.nlp.util.CoreMap;
import java.util.*;

public class NLPAnalyzer {

    private static StanfordCoreNLP pipeline;

    static {
        Properties props = new Properties();
        props.setProperty("annotators", "tokenize,ssplit,pos,lemma,parse,sentiment");
        pipeline = new StanfordCoreNLP(props);
    }

    public static String analyzeSentiment(String text) {
        CoreDocument doc = new CoreDocument(text);
        pipeline.annotate(doc);

        int score = 0;
        for (CoreSentence sentence : doc.sentences()) {
            String sentiment = sentence.sentiment();
            switch (sentiment) {
                case "Very negative": score -= 2; break;
                case "Negative": score -= 1; break;
                case "Positive": score += 1; break;
                case "Very positive": score += 2; break;
            }
        }

        if (score < 0) return "Abusive";
        else if (score == 0) return "Neutral";
        else return "Non-abusive";
    }
}
