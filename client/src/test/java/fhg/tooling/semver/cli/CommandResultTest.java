package fhg.tooling.semver.cli;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;

import java.io.PrintStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Isolated
class CommandResultTest {
    @Test
    void capturesBothStreamsSeparatelyAndRestoresThem() {
        PrintStream out = System.out;
        PrintStream err = System.err;

        CommandResult result = CommandResult.capture(() -> {
            System.out.print("version");
            System.err.print("diagnostic");
            return 7;
        });

        assertThat(result.stdout()).isEqualTo("version");
        assertThat(result.stderr()).isEqualTo("diagnostic");
        assertThat(result.exitCode()).isEqualTo(7);
        assertThat(System.out).isSameAs(out);
        assertThat(System.err).isSameAs(err);
    }

    @Test
    void restoresBothStreamsWhenTheCommandThrows() {
        PrintStream out = System.out;
        PrintStream err = System.err;
        IllegalStateException failure = new IllegalStateException();

        assertThatThrownBy(() -> CommandResult.capture(() -> {
            throw failure;
        })).isSameAs(failure);

        assertThat(System.out).isSameAs(out);
        assertThat(System.err).isSameAs(err);
    }
}
