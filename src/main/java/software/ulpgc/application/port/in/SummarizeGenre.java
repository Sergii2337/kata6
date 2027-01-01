package software.ulpgc.application.port.in;

import software.ulpgc.application.GenreSummary;

public interface SummarizeGenre {
    GenreSummary summarize(String genre);
}
