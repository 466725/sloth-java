package selfhealing;

import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LocatorHealerTest {

    @Test
    public void shouldHealByIdAndTextSimilarity() {
        String html = """
                <html>
                  <body>
                    <button id="login_button" class="primary">Login</button>
                    <button id="signup_button">Sign Up</button>
                  </body>
                </html>
                """;

        HealingHints hints = HealingHints.builder()
                .expectedText("Login")
                .build();

        HealedSelector healed = LocatorHealer.healHtml(html, "#login", hints, 200, 0.20);
        assertThat(healed).as("Expected a healed selector").isNotNull();
        assertThat(healed.selector()).as("Healed selector should target the login button").contains("login_button");
        assertThat(healed.score()).as("Expected a score above the test threshold").isGreaterThanOrEqualTo(0.20);
    }
}

