package service;

import com.fasterxml.jackson.databind.ObjectMapper;
import config.JacksonConfiguration;
import domain.InputLogs;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileStorageService {
    private final ObjectMapper mapper;
    private final LogAnalysis logAnalysis = new LogAnalysis();


    public FileStorageService() {
        this.mapper = JacksonConfiguration.initJackson();
    }

    public void saveJsonFile(Path storage, String inputPath, String outputFile, List<InputLogs> logs) {
        String json;
        Path jsonFile = storage.resolve(outputFile);

        try {

            json = mapper.writeValueAsString(logAnalysis.generateJsonReport(inputPath, logs));
            Files.write(jsonFile, json.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveMarkdownFile(Path storage,String inputPath, String outputFile, List<InputLogs> logs, String fromDate, String toDate) {
        Path markdownFile = storage.resolve(outputFile);
        String markdown = logAnalysis.generateMarkdownReport(inputPath, logs, fromDate, toDate);
        try {
            Files.writeString(markdownFile, markdown, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
