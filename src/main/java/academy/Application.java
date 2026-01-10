package academy;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import domain.InputLogs;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import service.FileStorageService;
import service.LogAnalysis;
import service.LogProcess;
import validation.ValidationLogProcess;
import validation.ValidationParams;

@Command(
    name = "log-analyzer",
    version = "hard",
    mixinStandardHelpOptions = true,
    exitCodeOnInvalidInput = 2,
    exitCodeOnExecutionException = 1
)
public class Application implements Runnable {
    private static final String UNDEFINED_PARAMETER = "undefined";
    private final LogAnalysis logAnalysis = new LogAnalysis();
    private final LogProcess logProcess = new LogProcess();
    private final FileStorageService fileStorageService = new FileStorageService();
    @CommandLine.Option(
        names = {"-p", "--path"},
        required = true,
        arity = "1..*",
        description = "Path(s) or glob(s) to local NGINX log files (.txt/.log)."
    )
    private String inputPaths;
    @CommandLine.Option(
        names = {"--format", "-f"},
        required = true,
        description = "Формат вывода: markdown, json")
    private String format;
    @CommandLine.Option(
        names = {"-o", "--output"},
        required = true,
        description = "Output report path (.md,.json). Must not exist."
    )
    private String output;
    @CommandLine.Option(
        names = "--from",
        description = "Начальная дата в формате ISO8601")
    private String fromDate;
    @CommandLine.Option(
        names = "--to",
        description = "Конечная дата в формате ISO8601")
    private String toDate;

    public static void main(String[] args) {
        // Логирование входных параметров для проверки работоспособности black-box тестов
        debugArgs(Arrays.asList(args));

        // Запуск программы
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    // Note: нужно только для отладки, удалить в случае ненадобности
    @Deprecated(forRemoval = true)
    private static void debugArgs(List<String> args) {
        var argsPerParam = getArgumentsPerParameter(args);
        System.out.printf("Входные параметры программы: %s%n", argsPerParam);

        logPaths("Пути к лог-файлам", argsPerParam, "p", "path");
        logPaths("Пути к отчетам", argsPerParam, "o", "output");
    }

    private static Map<String, List<String>> getArgumentsPerParameter(List<String> args) {
        var argsPerParameter = new HashMap<String, List<String>>();
        argsPerParameter.put(UNDEFINED_PARAMETER, new ArrayList<>());

        var queue = new ArrayDeque<>(args);
        String currentParameter = null;
        while (!queue.isEmpty()) {
            var element = queue.removeFirst();
            if (element.startsWith("-")) {
                currentParameter = element.startsWith("--") ? element.substring(2) : element.substring(1);
                argsPerParameter.putIfAbsent(currentParameter, new ArrayList<>());
            } else {
                argsPerParameter
                    .get(Optional.ofNullable(currentParameter).orElse(UNDEFINED_PARAMETER))
                    .add(element);
            }
        }

        return argsPerParameter;
    }

    private static void logPaths(String description, Map<String, List<String>> argsPerParam, String... params) {
        var paths = new ArrayList<String>();
        for (var param : params) {
            paths.addAll(argsPerParam.getOrDefault(param, List.of()));
        }
        System.out.printf(
            "%s: %s%n",
            description,
            paths.stream()
                .map(it -> it.contains("*")
                    ? "glob: " + it
                    : "path: %s, exists: %s".formatted(it, Files.exists(Path.of(it))))
                .collect(Collectors.joining(";")));
    }

    @Override
    public void run() {
        // реализуйте логику по парсингу лог-файлов :)

        /*Path storage = Paths.get(output).getParent();
        if (storage == null) {
            storage = Paths.get(".");
        }*/
        Path storage = Paths.get("C:\\Users\\Динар\\IdeaProjects\\hard-homework-birthdays\\scripts\\data\\output");
        ValidationParams.validateInputParams(inputPaths, format, output);
        ValidationParams.validateFormatInputFile(".txt", inputPaths);
        ValidationParams.validateInputPath(inputPaths);
        ValidationParams.validateOutput(output, format);
        ValidationParams.validateDate(fromDate, toDate);
        ValidationParams.ValidateOutputPath(storage.toString(), output);

        List<InputLogs> logs = logProcess.parseLog(inputPaths, fromDate, toDate);
        logAnalysis.generateJsonReport(inputPaths, logs);

        if (output.endsWith(".json")) {
            fileStorageService.saveJsonFile(storage, inputPaths, output, logs);
        } else fileStorageService.saveMarkdownFile(storage, inputPaths, output, logs, fromDate, toDate);

        System.out.println("Анализ завершен. Отчет сохранен в: " + output);

    }
}

