package academy.acceptance;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import domain.InputLogs;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import service.FileStorageService;
import service.LogAnalysis;
import service.LogProcess;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class StatsReportTest {
    @TempDir
    Path tempDirInput;

    @TempDir
    Path tempDirOutput;

    @Test
    @DisplayName("Сохранение статистики в формате JSON")
    void jsonTest() throws IOException {
        String fromDate = "2015-05-10";
        String toDate = "2015-05-20";
        LogProcess logProcess = new LogProcess();
        LogAnalysis logAnalysis = new LogAnalysis();
        FileStorageService fileStorageService = new FileStorageService();
        Path logFile = tempDirInput.resolve("test.txt");
        Files.write(logFile, ("93.180.71.3 - - [17/May/2015:08:05:32 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "93.180.71.3 - - [17/May/2015:08:05:23 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "80.91.33.133 - - [17/May/2015:08:05:24 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.17)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:34 +0000] \"GET /downloads/product_1 HTTP/1.1\" 200 490 \"-\" \"Debian APT-HTTP/1.3 (0.8.10.3)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:09 +0000] \"GET /downloads/product").getBytes());

        List<InputLogs> list = logProcess.parseLog(tempDirInput.toString(), fromDate, toDate);
        Path fileJson = tempDirOutput.resolve("test.json");
        fileStorageService.saveJsonFile(tempDirOutput, tempDirInput.toString(), fileJson.toString(), list);

        assertTrue(Files.exists(fileJson), "Файл должен быть создан");
    }

    @Test
    @DisplayName("Сохранение статистики в формате MARKDOWN")
    void markdownTest() throws IOException {
        String fromDate = "2015-05-10";
        String toDate = "2015-05-20";
        LogProcess logProcess = new LogProcess();
        LogAnalysis logAnalysis = new LogAnalysis();
        FileStorageService fileStorageService = new FileStorageService();
        Path logFile = tempDirInput.resolve("test.txt");
        Files.write(logFile, ("93.180.71.3 - - [17/May/2015:08:05:32 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "93.180.71.3 - - [17/May/2015:08:05:23 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "80.91.33.133 - - [17/May/2015:08:05:24 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.17)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:34 +0000] \"GET /downloads/product_1 HTTP/1.1\" 200 490 \"-\" \"Debian APT-HTTP/1.3 (0.8.10.3)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:09 +0000] \"GET /downloads/product").getBytes());

        List<InputLogs> list = logProcess.parseLog(tempDirInput.toString(), fromDate, toDate);

        Path fileMarkdown = tempDirOutput.resolve("test.markdown");

        fileStorageService.saveMarkdownFile(tempDirOutput, tempDirInput.toString(), fileMarkdown.toString(), list, fromDate, toDate);

        assertTrue(Files.exists(fileMarkdown));
    }

    @Test
    @DisplayName("Сохранение статистики в формате ADOC")
    void adocTest() {

    }
}
