package com.beymen.util;

import java.io.File;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;

public final class FileUtil {
    private FileUtil(){}

    public static void writeProductInfo(String name, String price) {
        try {
            File dir = new File("target/artifacts");
            if (!dir.exists()) dir.mkdirs();
            File f = new File(dir, "product.txt");
            try (FileWriter fw = new FileWriter(f, StandardCharsets.UTF_8, false)) {
                fw.write(name + System.lineSeparator());
                fw.write(price + System.lineSeparator());
            }
        } catch (Exception e) {
            throw new RuntimeException("product.txt yazılamadı", e);
        }
    }
}
