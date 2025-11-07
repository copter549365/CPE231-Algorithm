package th.ac.kmutt.cpe.algorithm.nantakorn.lab6;

import java.util.*;
import th.ac.kmutt.cpe.algorithm.nantakorn.lab6.CSVReader.CSVReaderUtil;
import th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching.Bin;
import th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching.FirstFitDecreasing;
import th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching.Item;

public class Main {
    public static void main(String[] args) {
        // กำหนดค่าเริ่มต้น
        String csv = "D:\\LABPAC\\src\\th\\ac\\kmutt\\cpe\\algorithm\\nantakorn\\lab6\\fee\\boxSize1.csv"; 
        double binW = args.length > 1 ? Double.parseDouble(args[1]) : 20.0;
        double binH = args.length > 2 ? Double.parseDouble(args[2]) : 20.0;

        // อ่านข้อมูลจาก CSV
        List<String[]> raw = CSVReaderUtil.readCSV(csv);
        List<Item> items = new ArrayList<>();
        for (String[] row : raw) {
            if (row.length >= 2) {
                double w = Double.parseDouble(row[0].trim());
                double h = Double.parseDouble(row[1].trim());
                items.add(new Item("I" + items.size(), w, h));
            }
        }

        // FirstDecreasing
        FirstFitDecreasing ffd = new FirstFitDecreasing();
        List<Bin> bins = ffd.pack(items, binW, binH);

        // แสดงผล
        System.out.println("จำนวนกล่องที่ใช้: " + bins.size());
        for (int i = 0; i < bins.size(); i++) {
            Bin b = bins.get(i);
            System.out.println("Bin#" + (i + 1) + " มี Item " + b.getItems() + " พื้นที่เหลือ: " + b.remaining());
        }
    }
}