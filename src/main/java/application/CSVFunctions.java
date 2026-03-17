package application;


import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class CSVFunctions {

	

    private static final String CSV_FILE = "users.csv";

    public static List<String[]> readCsv() throws IOException {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                rows.add(line.split(","));
            }
        }
        return rows;
    }

    public static void writeCsvRow(String[] row) throws IOException {
        try (FileWriter writer = new FileWriter(CSV_FILE, true)) {
            writer.write(String.join(",", row) + "\n");
        }
    }

    public static boolean emailExists(String email) throws IOException {
        List<String[]> rows = readCsv();
        for (String[] row : rows) {
            if (row[2].equals(email)) {
                return true;
            }
        }
        return false;
    }
}

