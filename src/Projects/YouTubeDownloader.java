package Projects;

import java.io.*;
import java.util.Scanner;
//
//public class YouTubeDownloader {
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("=== YouTube Video Downloader (Educational) ===");
//        System.out.print("Enter YouTube URL: ");
//        String url = scanner.nextLine().trim();
//
//        if (!url.contains("youtube.com") && !url.contains("youtu.be")) {
//            System.out.println("Invalid YouTube URL!");
//            return;
//        }
//
//        System.out.println("\nChoose format:");
//        System.out.println("1. Best video + audio (mp4)");
//        System.out.println("2. Best audio only (m4a)");
//        System.out.println("3. Highest resolution video");
//        System.out.print("Enter choice (1-3): ");
//
//        int choice = scanner.nextInt();
//        scanner.nextLine(); // consume newline
//
//        String outputDir = "downloads";
//        new File(outputDir).mkdirs();
//
//        try {
//            ProcessBuilder pb = new ProcessBuilder();
//            pb.directory(new File(System.getProperty("user.dir")));
//
//            switch (choice) {
//                case 1: // Best video + audio
//                    pb.command("yt-dlp",
//                            "-f", "bestvideo+bestaudio/best",
//                            "--merge-output-format", "mp4",
//                            "-o", outputDir + "/%(title)s.%(ext)s",
//                            url);
//                    break;
//
//                case 2: // Audio only
//                    pb.command("yt-dlp",
//                            "-x", "--audio-format", "m4a",
//                            "-o", outputDir + "/%(title)s.%(ext)s",
//                            url);
//                    break;
//
//                case 3: // Highest resolution
//                    pb.command("yt-dlp",
//                            "-f", "bestvideo[height<=1080]+bestaudio/best",
//                            "--merge-output-format", "mp4",
//                            "-o", outputDir + "/%(title)s.%(ext)s",
//                            url);
//                    break;
//            }
//
//            System.out.println("\nDownloading... Please wait.\n");
//
//            Process process = pb.inheritIO().start();
//            int exitCode = process.waitFor();
//
//            if (exitCode == 0) {
//                System.out.println("✅ Download completed successfully!");
//                System.out.println("Files saved in: ./" + outputDir);
//            } else {
//                System.out.println("❌ Download failed.");
//            }
//
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//            System.out.println("Make sure yt-dlp is installed and in your PATH.");
//        }
//    }
//}

import java.io.*;
import java.util.Scanner;

public class YouTubeDownloader {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== YouTube Video Downloader ===\n");
        System.out.print("Enter YouTube URL: ");
        String url = scanner.nextLine().trim();

        System.out.println("\nChoose format:");
        System.out.println("1. Best video + audio (mp4)");
        System.out.println("2. Best audio only (m4a)");
        System.out.println("3. Highest resolution video");
        System.out.print("Enter choice (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        String outputDir = "downloads";
        new File(outputDir).mkdirs();

        try {
            ProcessBuilder pb = new ProcessBuilder();
            pb.directory(new File(System.getProperty("user.dir")));

            switch (choice) {
                case 1:
                    pb.command("yt-dlp",
                            "--ffmpeg-location", "./ffmpeg.exe",   // Add this line
                            "-f", "bestvideo+bestaudio/best",
                            "--merge-output-format", "mp4",
                            "-o", outputDir + "/%(title)s.%(ext)s",
                            url);
                    break;

                case 2:
                    pb.command("yt-dlp",
                            "--ffmpeg-location", "./ffmpeg.exe",
                            "-x", "--audio-format", "m4a",
                            "-o", outputDir + "/%(title)s.%(ext)s",
                            url);
                    break;

                case 3:
                    pb.command("yt-dlp",
                            "--ffmpeg-location", "./ffmpeg.exe",
                            "-f", "bestvideo[height<=1080]+bestaudio/best",
                            "--merge-output-format", "mp4",
                            "-o", outputDir + "/%(title)s.%(ext)s",
                            url);
                    break;
            }

            System.out.println("\nDownloading... Please wait...\n");

            Process process = pb.inheritIO().start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("✅ Download Completed Successfully!");
            } else {
                System.out.println("❌ Download failed with code: " + exitCode);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("\n💡 Tips:");
            System.out.println("1. Make sure yt-dlp.exe and ffmpeg.exe are in the same folder");
            System.out.println("2. Try running as Administrator");
        }
    }
}