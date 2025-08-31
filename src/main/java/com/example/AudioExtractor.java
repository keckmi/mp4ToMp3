package com.example;

import java.io.IOException;

public class AudioExtractor {
    public static void main(String[] args) {
        // Paths
        String inputVideo = "C:/Users/ASUS/Videos/input.mp4";
        String outputAudio = "C:/Users/ASUS/Videos/output.mp3";

        // FFmpeg command to extract audio
        String[] command = {
            "ffmpeg",
            "-i", inputVideo,
            "-q:a", "0",
            "-map", "a",
            outputAudio
        };

        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.inheritIO(); // Show FFmpeg logs in console
            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("Audio extracted successfully to " + outputAudio);
            } else {
                System.err.println("Error while extracting audio.");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}