package th.ac.kmutt.cpe.algorithm.nantakorn.lab5;

import java.util.*;
import th.ac.kmutt.cpe.algorithm.naphat.CSVReader.CSVReaderUtil;
import th.ac.kmutt.cpe.algorithm.naphat.searching.*;

public class feeCalculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select your delivery type ('D for Domestic, W for World')");
        String type = sc.nextLine().trim();
        boolean isDomestic;

        List<String[]> csvData = null;
        if (type.equalsIgnoreCase("D")) {
            csvData = CSVReaderUtil.readCSV("src/th/ac/kmutt/cpe/algorithm/naphat/CSVReader/EMS_Domestic.csv");
            isDomestic = true;
        } else if (type.equalsIgnoreCase("W")) {
            csvData = CSVReaderUtil.readCSV("src/th/ac/kmutt/cpe/algorithm/naphat/CSVReader/EMS_World.csv");
            isDomestic = false;
        } else {
            System.out.println("Unknown type");
            return;
        }

        int weight = sc.nextInt();
        ArrayList<FeeRange> feeList = new ArrayList<>();

        if (isDomestic) {
            for (int i = 1; i < csvData.size(); i++) { // ข้าม header
                String[] row = csvData.get(i);
                int maxWeight = -1;
                int cost = -1;

                // แปลงค่า maxWeight
                if (!row[1].trim().isEmpty()) {
                    try {
                        maxWeight = Integer.parseInt(row[1].trim());
                    } catch (NumberFormatException e) {
                        maxWeight = -1;
                    }
                }

                // แปลงค่า cost
                if (!row[2].trim().isEmpty()) {
                    try {
                        cost = Integer.parseInt(row[2].trim());
                    } catch (NumberFormatException e) {
                        cost = -1;
                    }
                }

                feeList.add(new FeeRange(maxWeight, cost));
            }
        } else {
            int zone = sc.nextInt();
            for (int i = 1; i < csvData.size(); i++) { // ข้าม header
                String[] row = csvData.get(i);
                int maxWeight = -1;
                int cost = -1;

                // maxWeight column 2
                if (!row[1].trim().isEmpty()) {
                    try {
                        maxWeight = Integer.parseInt(row[1].trim());
                    } catch (NumberFormatException e) {
                        maxWeight = -1;
                    }
                }

                // cost column depends on zone
                if (zone + 1 < row.length && !row[zone + 1].trim().isEmpty()) {
                    try {
                        cost = Integer.parseInt(row[zone + 1].trim());
                    } catch (NumberFormatException e) {
                        cost = -1;
                    }
                }

                feeList.add(new FeeRange(maxWeight, cost));
            }
        }

        // ค้นหาด้วย BinarySearch
        BinarySearchFee bs = new BinarySearchFee();
        int index = bs.search(feeList, new FeeRange(weight, 0));

        if (index != -1) {
            FeeRange result = feeList.get(index);
            if (result.getCost() == -1 || result.getMaxWeight() == -1) {
                System.out.println("No Data Result");
            } else {
                System.out.println(result.getCost() + " Baht");
            }
        } else {
            System.out.println("No Weight Data Result");
        }
    }
}
