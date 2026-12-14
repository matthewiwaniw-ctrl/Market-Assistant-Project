
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import java.util.Collections;

public class AIStockAnalyst {

    public String generateAnalysis(String ticker, String statistics) {

        String apiKey = System.getenv("OPENAI_API_KEY");

        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException(
                    "OpenAI API key was not found."
            );
        }

        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        String prompt =
                "You are a stock market data analyst. " +
                "Interpret the following historical stock statistics " +
                "for " + ticker + ". " +
                "Explain the overall performance, price variation, " +
                "and notable trading days. " +
                "Base your explanation only on the supplied data. " +
                "Do not make predictions or investment recommendations.\n\n" +
                statistics;

        ResponseCreateParams params =
                ResponseCreateParams.builder()
                        .input(prompt)
                        .model("gpt-4.1-mini")
                        .build();

        Response response = client.responses().create(params);

        StringBuilder analysis = new StringBuilder();

        response.output().orElse(Collections.emptyList()).stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().orElse(Collections.emptyList()).stream())
                .flatMap(content -> content.outputText().stream())
                .forEach(outputText ->
                        analysis.append(outputText.text())
                );

        return analysis.toString();
    }
}