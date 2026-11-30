package task8_2;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Task8_2 {

    public static void main(String[] args) throws Exception {

        // Task 1. Generic Classes
        OMasyvas<String> values = new OMasyvas<>(3);

        values.set(0, "Pirmas");
        values.set(1, "Antras");
        values.set(2, "Trečias");

        System.out.println("OMasyvas: " + values);
        System.out.println("Antras elementas: " + values.get(1));

        // Task 2. Temperature Data Analysis
        List<Double> temperatures = new ArrayList<>();

        // Ieško failo tiek paleidus iš projekto šakninio aplanko, tiek iš src aplanko.
        File file = new File("src/task8_2/temperatures.txt");
        if (!file.isFile()) {
            file = new File("task8_2/temperatures.txt");
        }

        try (Scanner scanner = new Scanner(file)) {
            scanner.useLocale(Locale.US);

            while (scanner.hasNextDouble()) {
                temperatures.add(scanner.nextDouble());
            }

            if (scanner.hasNext()) {
                throw new IllegalArgumentException(
                    "Invalid temperature: " + scanner.next());
            }
        }

        if (temperatures.isEmpty()) {
            throw new Exception("No temperature readings.");
        }

        double minimum = Collections.min(temperatures);
        double maximum = Collections.max(temperatures);

        double sum = 0;

        for (double temperature : temperatures) {
            sum += temperature;
        }

        double average = sum / temperatures.size();

        System.out.println("Minimum temperature: " + minimum);
        System.out.println("Maximum temperature: " + maximum);
        System.out.println("Average temperature: " + average);
    }
}
