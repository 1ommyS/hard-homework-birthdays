package validation;

import java.nio.file.Path;

public class ValidationLogProcess {
    public static void ValidateLocalFile(Path path) {
        if (path == null && path.endsWith(".txt")) {
            throw new InvalidNameExpection("Файл не сущесвует или имеет другой формат");
        }
    }

    public static void ValidateRemoteFile(String remote) {
        if (remote == null) throw new InvalidNameExpection("Ссылка не может быть пустая");
        if (!remote.startsWith("https://")&& !remote.startsWith("http://")) throw new InvalidNameExpection("Неправильный формат ссылки");

    }
}
