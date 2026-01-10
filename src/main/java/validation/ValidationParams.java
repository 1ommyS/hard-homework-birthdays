package validation;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ValidationParams {
    public static void validateInputParams(String inputPath, String format, String output) {
        if (inputPath == null || format == null || output == null) {
            throw new InvalidNameExpection("Ошибка. Входные параметры не могут быть пустые");
        }
    }

    public static void validateInputPath(String inputPath) {
        File folder = new File(inputPath);
        File[] listFiles = folder.listFiles();
        if (listFiles == null) {
            throw new FileNotFoundException("Ошибка. Такого пути не существует");
        }

    }

    public static void validateFormatInputFile(String txt, String inputPath) {
        if (inputPath == null || txt == null) {
            throw new InvalidNameExpection("Путь или расширение не могут быть null");
        }

        File folder = new File(inputPath);
        if (!folder.exists() || !folder.isDirectory()) {
            throw new InvalidNameExpection("Папка не найдена по пути: " + inputPath);
        }

        File[] files = folder.listFiles();
        for (File file : files) {
            if (!file.getName().endsWith(txt)) {
                throw new InvalidNameExpection("Ошибка. файл должен иметь расширение" + txt);
            }
        }
    }

    public static void ValidateOutputPath(String outputFolder, String outputFile) {
        if (outputFolder == null) {
            throw new InvalidNameExpection("Путь не найден");
        }

        File folder = new File(outputFolder);
        if (!folder.exists() || !folder.isDirectory()) {
            throw new InvalidNameExpection("Папка не найдена по пути: " + outputFolder);
        }
        File[] listFiles = folder.listFiles();
        for (File file : listFiles) {
            if (file.getName().equals(outputFile)) {
                throw new InvalidNameExpection("Ошибка. Файл с таким именем уже существует" + outputFile);
            }
        }
    }

    public static void validateOutput(String output, String format) {
        List<String> validFormat = List.of("markdown", "json");
        if (!validFormat.contains(format.toLowerCase())) {
            throw new InvalidFormatException("Ошибка. Непредвиденный формат");
        }

        String expected = switch (format.toLowerCase()) {
            case "markdown" -> ".md";
            case "json" -> ".json";
            default -> "";
        };

        if (output != null && !output.endsWith(expected)) {
            throw new InvalidFormatException("Ошибка. Файл должен иметь расширение" + format);
        }
    }

    public static void validateDate(String fromDate, String toDate) {
        if (fromDate == null || toDate == null) {
            throw new InvalidDateExpection("Даты не могут быть пустые");
        }

        try {
            LocalDate from = LocalDate.parse(fromDate);
            LocalDate to = LocalDate.parse(toDate);
            if (from.isAfter(to)) {
                throw new InvalidDateExpection("Ошибка. from не может быть позже to");
            }
        } catch (DateTimeParseException e) {
            throw new InvalidDateExpection("Ошибка парсинга");
        }


    }
}
