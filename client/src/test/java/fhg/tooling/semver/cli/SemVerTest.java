package fhg.tooling.semver.cli;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import picocli.CommandLine;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;

import static org.assertj.core.api.Assertions.assertThat;

class SemVerTest {
    @BeforeEach
    void disableAnsi() {
        System.setProperty("picocli.ansi", "false");
    }

    @Nested
    class HelpAndVersion {
        @ParameterizedTest
        @CsvSource({
                "extract,         0 2 10 20",
                "ismavensnapshot, 0 1 2 10",
                "nextmajor,       0 1 2 10",
                "nextminor,       0 1 2 10",
                "nextpatch,       0 1 2 10",
                "strip,           0 2 10",
                "validate,        0 2 10"
        })
        void subcommandHelpListsExitCodes(String subcommand, String expectedCodes) {
            StringWriter output = new StringWriter();
            CommandLine cmdline = new CommandLine(new SemVer()).setOut(new PrintWriter(output));

            assertThat(cmdline.execute(subcommand, "--help")).isEqualTo(ExitCodes.SUCCESS);
            assertThat(output.toString()).contains("Exit codes:");
            assertThat(output.toString().lines()
                    .map(String::stripLeading)
                    .filter(line -> line.matches("\\d+\\s+.+"))
                    .map(line -> line.split("\\s+", 2)[0]))
                    .containsExactly(expectedCodes.split(" "));
        }

        @Test
        void helpOutputIsCorrect() {
            PrintStream stdoutStream = System.out;
            ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStreamCaptor));
            int exitCode = -1;

            try {
                SemVer command = new SemVer();
                CommandLine cmdline = new CommandLine(command);

                exitCode = cmdline.execute("--help");
            } finally {
                System.setOut(stdoutStream);
            }

            String expectedOutput = """
                    Usage: semver [-hV] [COMMAND]
                      -h, --help      Show this help message and exit.
                      -V, --version   Print version information and exit.
                    Commands:
                      extract          Allows to extract single parts from a version number
                      ismavensnapshot  Checks if the given semantic version is a Maven snapshot
                                         version or not
                      nextmajor        Return the next major version for a given version
                      nextminor        Return the next minor version for a given version
                      nextpatch        Return the next patch version for a given version
                      strip            Returns the version without suffix and build number
                      validate         Validates a given version
                    """;

            assertThat(outputStreamCaptor.toString()).isEqualTo(expectedOutput);
            assertThat(exitCode).isEqualTo(0);
        }
    }

}
