package academy.acceptance;

import static org.junit.jupiter.api.Assertions.fail;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import service.LogProcess;
import validation.FileNotFoundException;
import validation.InvalidDateExpection;
import validation.InvalidFormatException;
import validation.InvalidNameExpection;
import validation.ValidationParams;

public class ArgumentValidationTest {

    @Test
    @DisplayName("На вход передан несуществующий локальный файл")
    void test1() {
        String filePath = "алохаДэнс";
        LogProcess logProcess = new LogProcess();

        assertThrows(RuntimeException.class, () -> {
            logProcess.readFromStorage(filePath);
        });
    }

    @Test
    @DisplayName("На вход передан несуществующий удаленный файл")
    void test2() {
        String filePath = "алохаДэнс";
        LogProcess logProcess = new LogProcess();

        assertThrows(RuntimeException.class, () -> {
            logProcess.readingLogFromURL(filePath);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = ".txt")
    @DisplayName("На вход передан файл в неподдерживаемом формате")
    void test3(String extension) {
        String path = "C:\\Users\\Динар\\IdeaProjects\\hard-homework-birthdays\\scripts\\data\\input\\logs";
        assertThrows(InvalidNameExpection.class, () ->
            ValidationParams.validateFormatInputFile(path, extension));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"2025.01.01", "today"})
    @DisplayName("На вход переданы невалидные параметры --from / --to - {0}")
    void test4(String from) {
        String today = "2024.01.01";
        assertThrows(InvalidDateExpection.class, () ->
            ValidationParams.validateDate(from, today));
    }

    @ParameterizedTest
    @ValueSource(strings = "txt")
    @DisplayName("Результаты запрошены в неподдерживаемом формате {0}")
    void test5(String format) {
        String output = "sdfsdf";


        assertThrows(InvalidFormatException.class, () ->
            ValidationParams.validateOutput(format, output));
    }

    @ParameterizedTest
    @MethodSource("test6ArgumentsSource")
    @DisplayName("По пути в аргументе --output указан файл с некоректным расширением")
    void test6(String format, String output) {

        assertThrows(InvalidFormatException.class, () ->
            ValidationParams.validateOutput(format, output));
    }

    @Test
    @DisplayName("По пути в аргументе --output уже существует файл")
    void test7() {
        String outputFolder = "C:\\Users\\Динар\\IdeaProjects\\hard-homework-birthdays\\scripts\\data\\output";
        String outputFile = "existing.json";
        assertThrows(InvalidNameExpection.class, () ->
            ValidationParams.ValidateOutputPath(outputFolder,outputFile));
    }

    @ParameterizedTest
    //@ValueSource(strings = {"--path", "--output", "--format", "-p", "-o", "-f"})
    @NullSource
    @DisplayName("На вход не передан обязательный параметр \"{0}\"")
    void test8(String argument) {

        assertThrows(InvalidNameExpection.class, () ->
            ValidationParams.validateInputParams(argument, argument, argument));
    }

    @ParameterizedTest
    @ValueSource(strings = {"--input", "--filter"})
    @DisplayName("На вход передан неподдерживаемый параметр \"{0}\"")
    void test9(String argument) {

        assertThrows(InvalidNameExpection.class, () ->
            ValidationParams.validateFormatInputFile(argument, argument));
    }

    @Test
    @DisplayName("Значение параметра --from больше, чем значение параметра --to")
    void test10() {
        String from = "10.01.2026";
        String to = "09.01.2024";
        assertThrows(InvalidDateExpection.class, () ->
            ValidationParams.validateDate(from , to));
    }

    private static Stream<Arguments> test6ArgumentsSource() {
        return Stream.of(
                Arguments.of("markdown", "./results.txt"),
                Arguments.of("json", "./results.md"),
                Arguments.of("adoc", "./results.ad1"));
    }
}
