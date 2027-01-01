package unit;

import config.EnvironmentConfig;
import core.TestGroups;
import core.UnitTestCase;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class EnvironmentConfigTest extends UnitTestCase {
    private static final String TEST_KEY = "SLOTH_ENV_CONFIG_TEST_KEY";

    @Test(groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION})
    public void readsRootEnvFromRootAndModule() throws Exception {
        Path root = Files.createTempDirectory("sloth-env-");
        Path module = Files.createDirectory(root.resolve("tests"));
        Path env = root.resolve(".env");
        try {
            Files.writeString(env, "# Local test fixture\n" + TEST_KEY + "=\"test-key\"\n");
            assertThat(EnvironmentConfig.getRequired(TEST_KEY, root)).isEqualTo("test-key");
            assertThat(EnvironmentConfig.getRequired(TEST_KEY, module)).isEqualTo("test-key");
        } finally {
            Files.deleteIfExists(env);
            Files.delete(module);
            Files.delete(root);
        }
    }

    @DataProvider
    public Object[][] missingValues() {
        return new Object[][] {{null}, {""}, {TEST_KEY + "=\n"}, {TEST_KEY + "=\"   \"\n"}};
    }

    @Test(dataProvider = "missingValues", groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION})
    public void rejectsMissingOrBlankValues(String content) throws Exception {
        Path root = Files.createTempDirectory("sloth-env-");
        Path boundary = Files.createDirectory(root.resolve(".git"));
        Path env = root.resolve(".env");
        try {
            if (content != null) {
                Files.writeString(env, content);
            }
            assertThatThrownBy(() -> EnvironmentConfig.getRequired(TEST_KEY, root))
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessage("Required configuration " + TEST_KEY
                            + " is missing or blank. Set the environment variable or add it to .env.");
        } finally {
            Files.deleteIfExists(env);
            Files.delete(boundary);
            Files.delete(root);
        }
    }

    @Test(groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION})
    public void environmentOverridesFile() throws Exception {
        Path root = Files.createTempDirectory("sloth-env-");
        Path env = root.resolve(".env");
        try {
            Files.writeString(env, "PATH=file-value\n");
            assertThat(EnvironmentConfig.getRequired("PATH", root)).isEqualTo(System.getenv("PATH"));
        } finally {
            Files.deleteIfExists(env);
            Files.delete(root);
        }
    }
}
