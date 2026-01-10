package academy.acceptance;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import domain.InputLogs;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import service.LogAnalysis;
import service.LogProcess;
import validation.ValidationLogProcess;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LogFileParsingTest {
    @TempDir
    Path tempDir;

    @Test
    @DisplayName("На вход передан валидный локальный log-файл")
    void localFileProcessingTest() throws Exception {
        Path logFile = tempDir.resolve("test.log");
        Files.write(logFile, "asdasd".getBytes());
        LogProcess logProcess = new LogProcess();

        assertDoesNotThrow(() -> {
            ValidationLogProcess.ValidateLocalFile(logFile);
        });
    }

    @Test
    @DisplayName("На вход передан валидный удаленный log-файл")
    void remoteFileProcessingTest() {
        String remote = "https://raw.githubusercontent.com/elastic/examples/master/Common%20Data%20Formats/nginx_logs/nginx_logs";

        assertDoesNotThrow(() -> {
            ValidationLogProcess.ValidateRemoteFile(remote);
        });
    }

    @Test
    @DisplayName("На вход передан валидный локальный log-файл, "
        + "часть строк в котором нужно отфильтровать по --from и --to")
    void localFileProcessingAndFilteringTest() throws Exception {
        String fromDate = "2015-05-10";
        String toDate = "2015-05-20";
        LogProcess logProcess = new LogProcess();
        LogAnalysis logAnalysis = new LogAnalysis();
        Path logFile = tempDir.resolve("test.txt");
        Files.write(logFile, ("93.180.71.3 - - [17/May/2015:08:05:32 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "93.180.71.3 - - [17/May/2015:08:05:23 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "80.91.33.133 - - [17/May/2015:08:05:24 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.17)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:34 +0000] \"GET /downloads/product_1 HTTP/1.1\" 200 490 \"-\" \"Debian APT-HTTP/1.3 (0.8.10.3)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:09 +0000] \"GET /downloads/product").getBytes());

        List<InputLogs> list = logProcess.parseLog(tempDir.toString(), fromDate, toDate);
        System.out.println(list);
        assertEquals(3, logAnalysis.totalRequestCount(list));


    }

    @Test
    @DisplayName("На вход передан локальный log-файл, часть строк в котором не подходит под формат")
    void damagedLocalFileProcessingTest() throws IOException {
        String fromDate = "2015-05-10";
        String toDate = "2015-05-20";
        LogProcess logProcess = new LogProcess();
        LogAnalysis logAnalysis = new LogAnalysis();
        Path logFile = tempDir.resolve("test1.txt");
        Files.write(logFile, ("93.180.71.3 - - [17/May/2015:08:05:32 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "Невалидная строка\"\n" +
            "Невалидная строка\"\n" +
            "92.180.71.3 - - [17/May/2015:08:05:23 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"\n" +
            "80.91.33.133 - - [17/May/2015:08:05:24 +0000] \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.17)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:34 +0000] \"GET /downloads/product_1 HTTP/1.1\" 200 490 \"-\" \"Debian APT-HTTP/1.3 (0.8.10.3)\"\n" +
            "217.168.17.5 - - [1/May/2015:08:05:09 +0000] \"GET /downloads/product").getBytes());

        List<InputLogs> list = logProcess.parseLog(tempDir.toString(), fromDate, toDate);
        System.out.println(list);
        assertEquals(3, logAnalysis.totalRequestCount(list));

    }
}
