package com.aurafarming.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class FileStoreUtil {
    private FileStoreUtil() {
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> readList(Path path) {
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            return (List<T>) input.readObject();
        } catch (EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Failed to read file: " + path, e);
        }
    }

    public static <T> void writeList(Path path, List<T> data) {
        try {
            Files.createDirectories(path.getParent());
            try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
                output.writeObject(data);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file: " + path, e);
        }
    }

    public static List<String> readTextLines(Path path) {
        try {
            if (!Files.exists(path)) {
                return new ArrayList<>();
            }
            return Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read text file: " + path, e);
        }
    }

    public static void writeText(Path path, String text) {
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, text, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write text file: " + path, e);
        }
    }

    public static void appendText(Path path, String text) {
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, text, StandardCharsets.UTF_8,
                    Files.exists(path) ? java.nio.file.StandardOpenOption.APPEND
                            : java.nio.file.StandardOpenOption.CREATE);
        } catch (IOException e) {
            throw new RuntimeException("Failed to append text file: " + path, e);
        }
    }
}
