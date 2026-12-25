package com.tui.challenge.runner;

import com.tui.challenge.config.Config;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RetryAnalyzer implements IRetryAnalyzer {
    private final Map<String, Integer> attempts = new ConcurrentHashMap<>();

    @Override
    public boolean retry(ITestResult result) {
        String key = Arrays.toString(result.getParameters());
        int used = attempts.merge(key, 1, Integer::sum);
        return used <= Integer.parseInt(Config.get("retry.count"));
    }
}
