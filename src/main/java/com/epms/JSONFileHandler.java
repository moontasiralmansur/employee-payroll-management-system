package com.epms;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JSONFileHandler {
    private String filePath;
    private Gson gson;

    public JSONFileHandler(String filePath) {
        this.filePath = filePath;
        this.gson = new Gson();
    }

    public void saveEmployees(List<Employee> employees) {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(employees, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Employee> loadEmployees() {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(filePath)) {
            Type employeeListType = new TypeToken<ArrayList<Employee>>(){}.getType();
            return gson.fromJson(reader, employeeListType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}