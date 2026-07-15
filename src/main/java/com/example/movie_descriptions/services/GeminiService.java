package com.example.movie_descriptions.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private static final String MODEL_NAME = "gemini-3.5-flash";

    public String generateMovieDescription(String movieTitle) {

        String prompt = """
                Write a concise, spoiler-free description of the movie titled "%s".

                Requirements:
                - Write two or three sentences.
                - Do not include spoilers.
                - Do not include a heading.
                - Return only the description.
                """.formatted(movieTitle);

        try (Client client = new Client()) {

            GenerateContentResponse response =
                    client.models.generateContent(
                            MODEL_NAME,
                            prompt,
                            null
                    );

            String description = response.text();

            if (description == null || description.isBlank()) {
                return "No description was generated.";
            }

            return description.trim();

        } catch (Exception exception) {
            System.err.println(
                    "Gemini request failed: " + exception.getMessage()
            );

            return "Description could not be generated at this time.";
        }
    }
}