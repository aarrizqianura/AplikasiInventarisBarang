package controller;

import model.Item;
import java.io.*;
import java.util.*;

public class CsvHandler {

    public void exportCsv(List<Item> data, File file) throws Exception {
        FileWriter writer = new FileWriter(file);

        writer.write("Nama,Jumlah,Harga,Kategori\n");

        for (Item i : data) {
            writer.append(i.getNama()).append(",");
            writer.append(String.valueOf(i.getJumlah())).append(",");
            writer.append(String.valueOf(i.getHarga())).append(",");
            writer.append(i.getKategori()).append("\n");
        }

        writer.flush();
        writer.close();
    }

    public List<Item> importCsv(File file) throws Exception {
        List<Item> list = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        boolean isHeader = true;

        while ((line = reader.readLine()) != null) {
            if (isHeader) { isHeader = false; continue; }

            String[] parts = line.split(",");
            if (parts.length == 4) {
                list.add(new Item(
                        parts[0],
                        Integer.parseInt(parts[1]),
                        Double.parseDouble(parts[2]),
                        parts[3]
                ));
            }
        }

        reader.close();
        return list;
    }
}
