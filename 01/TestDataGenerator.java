//import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;

void generateNumbers(String filepath, int count, int min, int max) throws IOException {
    try (var writer = Files.newBufferedWriter(Path.of(filepath))) {
        for (int i=0; i<count; ++i) {
            int num = (int) ThreadLocalRandom.current().nextLong(min, (long) max+1);
            writer.write(Integer.toString(num));
            writer.newLine();
        }
    }
}

void main() throws IOException {
    generateNumbers("data/test_input.txt", 2000, 200, 500);
}
