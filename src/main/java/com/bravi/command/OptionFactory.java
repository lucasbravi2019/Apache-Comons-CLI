package com.bravi.command;

import org.apache.commons.cli.Option;

public class OptionFactory {

    public static final String NAME = "name";
    public static final String LOG_LEVEL = "logLevel";

    public String getUsername() {
        return NAME;
    }

    public Option getUsernameOption() {
        return Option.builder("n")
                .argName(NAME)
                .hasArg()
                .desc("Username de usuario")
                .valueSeparator('=')
                .longOpt(NAME)
                .get();
    }

    public String getLogLevel() {
        return LOG_LEVEL;
    }

    public Option getLogLevelOption() {
        return Option.builder("l")
                .argName(LOG_LEVEL)
                .hasArg()
                .desc("Nivel de logeo")
                .valueSeparator('=')
                .longOpt(LOG_LEVEL)
                .get();
    }

}
