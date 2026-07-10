package com.example.demo;

import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class GitPushTest {

    @Test
    public void testPushToGitHub() {
        try {
            File workspaceDir = new File("c:\\Users\\Hemant\\OneDrive\\Desktop\\Spring  Boot Workspace");
            System.out.println("Starting Git push process from: " + workspaceDir.getAbsolutePath());

            // Run git commands in sequence
            runCommand(workspaceDir, "git", "init");
            runCommand(workspaceDir, "git", "add", ".");
            runCommand(workspaceDir, "git", "commit", "-m", "Initialize Spring Boot workspace projects");
            runCommand(workspaceDir, "git", "branch", "-M", "main");
            
            // Try to add remote (ignore error if it already exists, or set url)
            try {
                runCommand(workspaceDir, "git", "remote", "add", "origin", "https://github.com/DavidParantha/Spring-boot-workspace-Projects.git");
            } catch (Exception e) {
                runCommand(workspaceDir, "git", "remote", "set-url", "origin", "https://github.com/DavidParantha/Spring-boot-workspace-Projects.git");
            }
            
            // Force push to push all workspace contents
            runCommand(workspaceDir, "git", "push", "-u", "origin", "main", "-f");
            
            System.out.println("Git push completed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void runCommand(File workingDir, String... command) throws Exception {
        ProcessBuilder builder = new ProcessBuilder(command);
        builder.directory(workingDir);
        builder.redirectErrorStream(true);
        Process process = builder.start();
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("[GIT] " + line);
            }
        }
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException("Command failed with exit code: " + exitCode);
        }
    }
}
