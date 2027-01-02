package fhg.tooling.semver.cli.subcommands;

import fhg.tooling.semver.cli.CommandResult;
import fhg.tooling.semver.cli.ExitCodes;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import picocli.CommandLine;

import static org.assertj.core.api.Assertions.assertThat;

@Isolated
class ExtractSubcommandTest {
    private CommandResult extract(String... args) {
        return CommandResult.capture(() -> new CommandLine(new ExtractSubcommand()).execute(args));
    }

    @Nested
    class CommandlineArguments {
        @ParameterizedTest
        @ValueSource(strings = {"-1", "--major"})
        void callWithEachOptionToGetTheMajorVersionWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "4.5.6");

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option)).isNotNull();

            assertThat(parseResult.matchedPositionals()).hasSize(1);
            assertThat(parseResult.hasMatchedPositional(0)).isTrue();
            assertThat(parseResult.matchedPositional(0).<String>getValue()).isEqualTo("4.5.6");
        }


        @ParameterizedTest
        @ValueSource(strings = {"-2", "--minor"})
        void callWithEachOptionToGetTheMinorVersionWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "4.5.6");

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option)).isNotNull();

            assertThat(parseResult.matchedPositionals()).hasSize(1);
            assertThat(parseResult.hasMatchedPositional(0)).isTrue();
            assertThat(parseResult.matchedPositional(0).<String>getValue()).isEqualTo("4.5.6");
        }


        @ParameterizedTest
        @ValueSource(strings = {"-3", "--patch"})
        void callWithEachOptionToGetThePatchVersionWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "4.5.6");

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option)).isNotNull();

            assertThat(parseResult.matchedPositionals()).hasSize(1);
            assertThat(parseResult.hasMatchedPositional(0)).isTrue();
            assertThat(parseResult.matchedPositional(0).<String>getValue()).isEqualTo("4.5.6");
        }

        @ParameterizedTest
        @ValueSource(strings = {"-4", "--prerelease"})
        void callWithEachOptionToGetThePreReleaseIdentifierWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "4.5.6-SNAPSHOT");

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option)).isNotNull();

            assertThat(parseResult.matchedPositionals()).hasSize(1);
            assertThat(parseResult.hasMatchedPositional(0)).isTrue();
            assertThat(parseResult.matchedPositional(0).<String>getValue()).isEqualTo("4.5.6-SNAPSHOT");
        }

        @ParameterizedTest
        @ValueSource(strings = {"-5", "--build"})
        void callWithEachOptionToGetTheBuildInformationWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "4.5.6+1");

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option)).isNotNull();

            assertThat(parseResult.matchedPositionals()).hasSize(1);
            assertThat(parseResult.hasMatchedPositional(0)).isTrue();
            assertThat(parseResult.matchedPositional(0).<String>getValue()).isEqualTo("4.5.6+1");
        }

        @ParameterizedTest
        @ValueSource(strings = {"-1", "-2", "-3", "-4", "-5"})
        void callWithOptionToOmidTheNewlineWorks(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option, "-n", "4.5.6-SNAPSHOT+1");

            assertThat(parseResult.matchedOptions()).hasSize(2);
            assertThat(parseResult.matchedOption("-n")).isNotNull();
        }

        @ParameterizedTest
        @ValueSource(strings = {"-h", "--help"})
        void callWithHelpOptionIsPossible(String option) {
            ExtractSubcommand command = new ExtractSubcommand();
            CommandLine cmdline = new CommandLine(command);

            CommandLine.ParseResult parseResult = cmdline.parseArgs(option);

            assertThat(parseResult.matchedOptions()).hasSize(1);
            assertThat(parseResult.matchedOption(option).isOption()).isTrue();
        }

    }


    @Nested
    class Functional {
        @ParameterizedTest
        @ValueSource(strings = {"-1", "--major"})
        void extractingOfMajorNumberWorks(String option) {
            CommandResult result = extract(option, "--no-newline", "4.6.0-pre+build");

            assertThat(result.stdout()).isEqualTo("4");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @ParameterizedTest
        @ValueSource(strings = {"-2", "--minor"})
        void extractingOfMinorNumberWorks(String option) {
            CommandResult result = extract(option, "--no-newline", "4.6.0-pre+build");

            assertThat(result.stdout()).isEqualTo("6");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @ParameterizedTest
        @ValueSource(strings = {"-3", "--patch"})
        void extractingOfPatchLevelWorks(String option) {
            CommandResult result = extract(option, "--no-newline", "4.6.0-pre+build");

            assertThat(result.stdout()).isEqualTo("0");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @ParameterizedTest
        @ValueSource(strings = {"-4", "--prerelease"})
        void extractingOfPreReleaseWorks(String option) {
            CommandResult result = extract(option, "--no-newline", "4.6.0-pre+build");

            assertThat(result.stdout()).isEqualTo("pre");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @ParameterizedTest
        @ValueSource(strings = {"-5", "--build"})
        void extractingOfBuildWorks(String option) {
            CommandResult result = extract(option, "--no-newline", "4.6.0-pre+build");

            assertThat(result.stdout()).isEqualTo("build");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @Test
        void extractingOfBuildIfBuildIsNotPresentLeadsToAFailureIfNotFailsafe() {
            CommandResult result = extract("--no-newline", "--build", "1.4.5-alpha");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEqualTo("The requested part of the version information is not present" + System.lineSeparator());
            assertThat(result.exitCode()).isEqualTo(ExitCodes.MISSING_SEGMENT);
        }

        @Test
        void extractingOfBuildIfBuildIsNotPresentReturnsEmptyStringIfFailsafe() {
            CommandResult result = extract("--no-newline", "--build", "--fail-safe", "1.4.5-alpha");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @Test
        void extractingOfMajorNumberMajorNumberIsNotPresentReturnsEmptyString() {
            CommandResult result = extract("--no-newline", "--major", ".4.5-alpha");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEqualTo(".4.5-alpha is not a valid semantic version" + System.lineSeparator());
            assertThat(result.exitCode()).isEqualTo(ExitCodes.INVALID_VERSION_IDENTIFIER);
        }

        @Test
        void extractingOfMinorNumberMinorNumberIsNotPresentReturnsEmptyString() {
            CommandResult result = extract("--no-newline", "--minor", "1-alpha");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEqualTo("1-alpha is not a valid semantic version" + System.lineSeparator());
            assertThat(result.exitCode()).isEqualTo(ExitCodes.INVALID_VERSION_IDENTIFIER);
        }

        @Test
        void extractingOfPatchLevelIfPatchLevelIsNotPresentReturnsEmptyString() {
            CommandResult result = extract("--no-newline", "--patch", "1.4.");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEqualTo("1.4. is not a valid semantic version" + System.lineSeparator());
            assertThat(result.exitCode()).isEqualTo(ExitCodes.INVALID_VERSION_IDENTIFIER);
        }

        @Test
        void extractingOfPreReleaseIfPreReleaseIsNotPresentLeadsToAFailureIfNotFailsafe() {
            CommandResult result = extract("--no-newline", "--prerelease", "4.6.0");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEqualTo("The requested part of the version information is not present" + System.lineSeparator());
            assertThat(result.exitCode()).isEqualTo(ExitCodes.MISSING_SEGMENT);
        }

        @Test
        void extractingOfPreReleaseIfPreReleaseIsNotPresentReturnsEmptyStringIfFailsafe() {
            CommandResult result = extract("--no-newline", "--prerelease", "--fail-safe", "4.6.0");

            assertThat(result.stdout()).isEmpty();
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }
    }

    @Nested
    class Formatting {
        @Test
        void defaultBehaviorIsToAddNewline() {
            CommandResult result = extract("--major", "4.5.6");

            assertThat(result.stdout()).isEqualTo("4" + System.lineSeparator());
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }

        @Test
        void optionMinusNSuppressesNewLine() {
            CommandResult result = extract("-n", "--major", "4.5.6");

            assertThat(result.stdout()).isEqualTo("4");
            assertThat(result.stderr()).isEmpty();
            assertThat(result.exitCode()).isEqualTo(ExitCodes.SUCCESS);
        }
    }
}
