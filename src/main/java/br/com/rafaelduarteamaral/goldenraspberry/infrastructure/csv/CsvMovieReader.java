package br.com.rafaelduarteamaral.goldenraspberry.infrastructure.csv;

import jakarta.enterprise.context.ApplicationScoped;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@ApplicationScoped
public class CsvMovieReader {

    private static final Pattern PRODUCER_SPLITTER = Pattern.compile("\\s*,\\s*|\\s+and\\s+");

    public List<CsvMovieRecord> readAll() {
        InputStream csvStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("Movielist.csv");
        if (csvStream == null) {
            throw new IllegalStateException("Arquivo Movielist.csv nao encontrado no classpath");
        }

        try (Reader reader = new InputStreamReader(csvStream, StandardCharsets.UTF_8)) {
            CSVParser parser = CSVFormat.DEFAULT.builder()
                    .setDelimiter(';')
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setTrim(true)
                    .build()
                    .parse(reader);

            return parser.stream()
                    .map(this::toRecord)
                    .toList();
        } catch (IOException exception) {
            throw new UncheckedIOException("Nao foi possivel ler o arquivo Movielist.csv", exception);
        }
    }

    private CsvMovieRecord toRecord(CSVRecord record) {
        return new CsvMovieRecord(
                Integer.parseInt(record.get("year")),
                record.get("title"),
                record.get("studios"),
                splitProducers(record.get("producers")),
                "yes".equalsIgnoreCase(record.get("winner"))
        );
    }

    private Set<String> splitProducers(String producers) {
        Set<String> result = new LinkedHashSet<>();
        for (String producer : PRODUCER_SPLITTER.split(producers)) {
            String normalized = producer.trim();
            if (!normalized.isEmpty()) {
                result.add(normalized);
            }
        }
        return result;
    }
}
