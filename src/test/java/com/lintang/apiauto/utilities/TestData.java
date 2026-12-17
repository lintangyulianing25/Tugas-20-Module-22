package com.lintang.apiauto.utilities;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileReader;
import java.io.IOException;

public class TestData {

    public static JSONObject readJson(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            return new JSONObject(new JSONTokener(reader));
        } catch (IOException e) {
            throw new RuntimeException("Gagal membaca file JSON", e);
        }
    }
}