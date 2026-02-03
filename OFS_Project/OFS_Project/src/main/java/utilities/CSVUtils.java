package utilities;

import java.io.*;
import java.util.*;

public class CSVUtils {

    public static Object[][] getCSVData(String path) {
        List<Object[]> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                list.add(line.split(","));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list.toArray(new Object[0][]);
    }
}
