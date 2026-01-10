package service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import config.JacksonConfiguration;
import domain.InputLogs;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class LogProcess {
    private final Path storage;


    public LogProcess() {
        this.storage = Paths.get("C:\\Users\\Динар\\IdeaProjects\\hard-homework-birthdays\\scripts\\data\\output");
    }

    public List<String> readFromStorage(String path) {
        File folder = new File(path);
        File[] listFiles = folder.listFiles();
        List<String> list = new ArrayList<>();
        for (File file : listFiles) {
            if (file.isFile()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(file));){

                    String line;
                    while ((line = reader.readLine()) != null) {
                        list.add(line);
                    }
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return list;
    }

    public List<String> readingLogFromURL(String path) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(path))
            .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            List<String> logLines = response.body()
                .lines()
                .toList();
            return logLines;
        } catch (InterruptedException | IOException e) {
            System.err.println("Ошибка при чтении URL" + e.getMessage());
        }

        return null;
    }


    public List<InputLogs> parseLog(String path, String fromDate, String toDate) {
            DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("d/MMM/yyyy:HH:mm:ss Z", Locale.ENGLISH);
            LocalDate from = LocalDate.parse(fromDate);
            LocalDate to = LocalDate.parse(toDate);
            List<String> list = readFromStorage(path);
            String regex = "^(?<IP>\\S+)\\s+(?<ID>\\S+)\\s+-\\s+\\[(?<createdAT>.*?)\\]\\s+\"(?<request>(?<method>\\S+)\\s+(?<resource>\\S+)\\s+(?<protocol>\\S+))\"\\s+(?<status>\\d{3})\\s+(?<bodyBytesSent>\\d+)\\s+\"(?<httpReferer>.*?)\"\\s+\"(?<httpUserAgent>.*?)\"$";
            Pattern pattern = Pattern.compile(regex);

            List<InputLogs> logs = list
                .stream()
                .map(pattern::matcher)
                .filter(Matcher::find)
                .map(x -> new InputLogs(
                    x.group("IP"),
                    x.group("ID"),
                    LocalDate.parse(x.group("createdAT"), dateFormat),
                    x.group("request"),
                    x.group("method"),
                    x.group("resource"),
                    x.group("protocol"),
                    Integer.parseInt(x.group("status")),
                    Integer.parseInt(x.group("bodyBytesSent")),
                    x.group("httpReferer"),
                    x.group("httpUserAgent")
                ))
                .filter(inputLogs -> {
                    LocalDate logDate = inputLogs.getCreatedAT();
                    return !logDate.isBefore(from) && !logDate.isAfter(to);
                })
                .toList();

            return logs;
    }
}
