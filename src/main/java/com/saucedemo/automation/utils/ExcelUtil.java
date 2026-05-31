package com.saucedemo.automation.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil {

    public static Object[][] getLoginData() {

        List<Object[]> data = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "src/test/resources/TestData.csv"));

            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] values = line.split(",");

                data.add(new Object[]{
                        values[0],
                        values[1]
                });
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        Object[][] result =
                new Object[data.size()][2];

        for (int i = 0; i < data.size(); i++) {

            result[i] = data.get(i);
        }

        return result;
    }
}