package com.bravi;

import com.bravi.command.CommandLineReader;
import com.bravi.command.OptionFactory;
import org.apache.commons.cli.CommandLine;

public class ArgumentsApplication {

    public static void main(String[] args) {
        CommandLineReader commandLineReader = new CommandLineReader(new OptionFactory());

        CommandLine line = commandLineReader.parse(args);
        commandLineReader.run(line);
    }

}
