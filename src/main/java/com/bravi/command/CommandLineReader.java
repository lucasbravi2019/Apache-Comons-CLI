package com.bravi.command;

import org.apache.commons.cli.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.logging.Level;

public class CommandLineReader {

    private static final Logger log = LoggerFactory.getLogger(CommandLineReader.class);
    public static final String WORLD = "World";
    private final Options options = new Options();
    private final OptionFactory optionFactory;

    public CommandLineReader(OptionFactory optionFactory) {
        this.optionFactory = optionFactory;
        this.options.addOption(optionFactory.getUsernameOption());
        this.options.addOption(optionFactory.getLogLevelOption());
    }

    public CommandLine parse(String[] args) {
        CommandLineParser commandLineParser = new DefaultParser();
        CommandLine line = null;
        try {
            line = commandLineParser.parse(this.options, args);
        } catch (ParseException e) {
            log.error(e.getMessage(), e);
        }

        return line;
    }

    public void run(CommandLine commandLine) {
        String username;
        String logLevel;
        if (commandLine.hasOption(optionFactory.getUsername())) {
            username = getOptionValue(commandLine, optionFactory.getUsername());
        } else {
            username = WORLD;
        }

        if (commandLine.hasOption(optionFactory.getLogLevel())) {
            logLevel = getOptionValue(commandLine, optionFactory.getLogLevel());
        } else {
            logLevel = Level.INFO.getName();
        }

        log.info("Hello {}", username);
        log.info("Log Level: {}", logLevel);
    }

    private String getOptionValue(CommandLine commandLine, String option) {
        try {
            return commandLine.getParsedOptionValue(option);
        } catch (ParseException e) {
            return null;
        }
    }

}
