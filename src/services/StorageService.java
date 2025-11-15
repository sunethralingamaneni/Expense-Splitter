package services;

import models.*;
import org.json.*;
import java.nio.file.*;
import java.io.*;
import java.util.*;

public class StorageService {

    private static final String FILE_PATH = "src/data/database.json";

    public static JSONObject loadData() {
        try {
            String content = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
            return new JSONObject(content);
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    public static void saveData(JSONObject data) {
        try {
            FileWriter file = new FileWriter(FILE_PATH);
            file.write(data.toString(4));
            file.close();
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }
}
