package com.tui.challenge.data;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

public final class TestData {
    private TestData() { }

    public static String get(String pointer) {
        try (InputStream in = TestData.class.getResourceAsStream("/testdata.json")) {
            return new ObjectMapper().readTree(in).at(pointer).asText();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read testdata.json", e);
        }
    }
}
