package service;

import domain.Code;
import domain.InputLogs;
import domain.OutputLogs;
import domain.RequestPerDate;
import domain.Resources;
import domain.ResponceSizeInBytes;
import domain.ResponseCodes;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class LogAnalysis {
    private final LogProcess logProcess = new LogProcess();


    public List<String> getFilesURL(String path) {
        File folder = new File(path);
        File[] listFiles = folder.listFiles();
        List<String> list = new ArrayList<>();
        for (File file : listFiles) {
            if (file.isFile()) {
                list.add(file.getName());
            }
        }
        return list;
    }

    public int totalRequestCount(List<InputLogs> logs) {
        return logs.size();
    }

    public int averageResponceSizeInBytes(List<InputLogs> logs) {
        return (int) logs
            .stream()
            .mapToInt(InputLogs::getBodyBytesSent)
            .average()
            .orElse(0);
    }

    public int maxResponceSizeInBytes(List<InputLogs> logs) {
        return logs
            .stream()
            .mapToInt(InputLogs::getBodyBytesSent)
            .max()
            .orElse(0);
    }

    public int p95calculate(List<InputLogs> logs) {
        int index = (int) (0.95 * logs.size());

        List<InputLogs> modifiedList = new ArrayList<>(logs);
        modifiedList.sort(Comparator.comparing(InputLogs::getBodyBytesSent));

        return modifiedList.get(index).getBodyBytesSent();
    }

    public List<Resources> groupingByResources(List<InputLogs> logs) {
        Map<String, Long> countsPerCategory = logs
            .stream()
            .collect(Collectors.groupingBy(InputLogs::getResource, Collectors.counting()));

        return countsPerCategory.entrySet()
            .stream()
            .map(entry -> {
                String resource = entry.getKey();
                Long count = entry.getValue();

                return new Resources(resource, count);
            }).toList();
    }

    public List<ResponseCodes> groupingByCode(List<InputLogs> logs) {
        Map<Integer, Long> countsPerCode = logs
            .stream()
            .collect(Collectors.groupingBy(InputLogs::getStatus, Collectors.counting()));

        return countsPerCode.entrySet()
            .stream()
            .map(entry -> {
                Integer code = entry.getKey();
                String description = Code.getCodeName(code);
                Long count = entry.getValue();

                return new ResponseCodes(code, description, count);
            }).toList();

    }

    public List<RequestPerDate> groupingByDate(List<InputLogs> logs) {
        Map<LocalDate, Long> countsByDate = logs
            .stream()
            .collect(Collectors.groupingBy(InputLogs::getCreatedAT, Collectors.counting()));

        return countsByDate.entrySet()
            .stream()
            .map(entry -> {
                LocalDate date = entry.getKey();
                Long totalRequestCount = entry.getValue();
                Double totalRequestPercentage = BigDecimal.valueOf((double)totalRequestCount / logs.size() * 100).setScale(2, RoundingMode.HALF_UP).doubleValue();

                return new RequestPerDate(date.toString(),
                    date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH),
                    totalRequestCount,
                    totalRequestPercentage);
            }).toList();
    }

    public List<String> uniqueProtocolsGetName(List<InputLogs> logs) {
        return logs
            .stream()
            .map(InputLogs::getProtocol)
            .distinct().toList();
    }

    public OutputLogs generateJsonReport(String path, List<InputLogs> logs) {
        List<String> files = getFilesURL(path);
        int totalRequestCount = totalRequestCount(logs);
        int avg = averageResponceSizeInBytes(logs);
        int max = maxResponceSizeInBytes(logs);
        int p95 = p95calculate(logs);
        List<Resources> resources = groupingByResources(logs);
        List<ResponseCodes> responseCodes = groupingByCode(logs);
        List<String> uniqueProtocols = uniqueProtocolsGetName(logs);
        List<RequestPerDate> requestPerDates = groupingByDate(logs);

        OutputLogs outputLogs = new OutputLogs(
            files,
            totalRequestCount,
            new ResponceSizeInBytes(avg, max, p95),
            resources,
            responseCodes,
            requestPerDates,
            uniqueProtocols
        );
        return outputLogs;
    }

    public String generateMarkdownReport(String inputPath, List<InputLogs> logs, String fromDate, String toDate) {
        StringBuilder sb = new StringBuilder();
        List<String> files = getFilesURL(inputPath);
        int totalRequestCount = totalRequestCount(logs);
        int avg = averageResponceSizeInBytes(logs);
        int max = maxResponceSizeInBytes(logs);
        int p95 = p95calculate(logs);
        List<Resources> resources = groupingByResources(logs);
        List<ResponseCodes> responseCodes = groupingByCode(logs);
        List<String> uniqueProtocols = uniqueProtocolsGetName(logs);
        List<RequestPerDate> requestPerDates = groupingByDate(logs);

        sb.append("#### Общая информация\n\n");
        sb.append("| Метрика | Значение |\n");
        sb.append("|:----------------:|-----------:|\n");
        sb.append(String.format("| Файл(-ы) | %s|\n",  files));
        sb.append(String.format("| Начальная дата | %s |\n", fromDate));
        sb.append(String.format("| Конечная дата | %s |\n", toDate));
        sb.append(String.format("| Количество запросов | %d |\n", totalRequestCount));
        sb.append(String.format("| Средний размер ответа | %d |\n", avg));
        sb.append(String.format("| 95p размера ответа | %d |\n\n", p95));
        sb.append("#### Запрашиваемые ресурсы\n\n");
        sb.append("| Ресурс | Количество |\n");
        sb.append("|:---:|----------:|\n");
        resources.forEach(resource -> {
            sb.append(String.format("| %s | %d |\n", resource.getResource(), resource.getTotalRequestCount()));
        });
        sb.append("#### Коды ответа\n\n");
        sb.append("| Код | Имя | Количество |\n");
        sb.append("|:---:|:-----------------------|-----------:|\n");
        responseCodes.forEach(code -> {
            sb.append(String.format("| %d | %s | %d |\n", code.getCode(), code.getDescription(), code.getTotalResponsesCount()));
        });


    return sb.toString();
    }
}
