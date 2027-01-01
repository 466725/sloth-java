package ui.tangerine.cucumber;

import io.cucumber.core.cli.Main;
import org.testng.annotations.Test;

import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

public class CucumberRunnerTest {
    @Test
    public void runCucumberFeatures() {
        byte exitStatus = Main.run(
                new String[]{"--glue", "ui.tangerine.cucumber", "--plugin", "pretty", "classpath:features"},
                Objects.requireNonNull(Thread.currentThread().getContextClassLoader()));

        assertThat(exitStatus).as("Cucumber scenarios failed").isZero();
    }
}
