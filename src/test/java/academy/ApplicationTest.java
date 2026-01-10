package academy;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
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

public class ApplicationTest {
    @TempDir
    Path tempDirInput;

    @TempDir
    Path tempDirOutput;

    @Test
    @DisplayName("Базовая проверка работоспособности программы")
    void happyPathTest() throws IOException {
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

        String json = "test.json";
        String md = "test.md";
        fileStorageService.saveJsonFile(tempDirOutput, tempDirInput.toString(), json, list);
        fileStorageService.saveMarkdownFile(tempDirOutput, tempDirInput.toString(), md, list, fromDate, toDate);
        System.out.println(list);

        Path jsonFile = tempDirOutput.resolve(json);
        Path markdownFile = tempDirOutput.resolve(md);
        //String contentJson = Files.readString(jsonFile);
        //String contentMd = Files.readString(markdownFile);
        //System.out.println(contentJson);
        //System.out.println(contentMd);

        assertAll(
            () -> assertEquals(3, list.size()),
            () -> assertTrue(Files.readString(jsonFile).contains("{\"files\":[\"test.txt\"],\"totalRequestsCount\":3,\"responceSizeInBytes\":{\"average\":0,\"max\":0,\"p95\":0},\"resources\":[{\"resource\":\"/downloads/product_1\",\"totalRequestCount\":3}],\"responseCodes\":[{\"code\":304,\"description\":\"Not modified\",\"totalResponsesCount\":3}],\"requestPerDate\":[{\"date\":\"2015-05-17\",\"weekday\":\"Sunday\",\"totalRequestCount\":3,\"totalRequestPercentage\":100.0}],\"uniqueProtocols\":[\"HTTP/1.1\"]}"
                )),
            () -> assertTrue(Files.readString(markdownFile).contains("| 304 | Not modified | 3 |"))

            );
    }
}
