package mis.javafxtemperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    // 宣告 UI 元件
    private TextField temperatureField;
    private Text resultText;
    private Temperature temperature = new Temperature();

    @Override
    public void start(Stage primaryStage) {

        // --- 1. 設定 GridPane 容器 ---
        GridPane grid = new GridPane();

        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        // --- 2. 建立 UI 元件 ---

        // 標題
        Text title = new Text("溫度換算器");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        grid.add(title, 0, 0, 2, 1);

        // 攝氏溫度標籤
        Label temperatureLabel = new Label("攝氏溫度 (°C)：");
        temperatureLabel.setStyle("-fx-font-size: 14px;");
        grid.add(temperatureLabel, 0, 1);

        // 輸入框
        temperatureField = new TextField();
        temperatureField.setText("25");
        temperatureField.setPromptText("請輸入攝氏溫度");
        grid.add(temperatureField, 1, 1);

        // 換算按鈕
        Button calcButton = new Button("換算溫度");
        calcButton.setStyle(
                "-fx-font-size: 14px;"
                + "-fx-background-color: #4A90E2;"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 8px;"
        );
        calcButton.setOnAction(e -> calculateTemperature());
        grid.add(calcButton, 1, 2);

        // 結果文字
        resultText = new Text("換算結果");
        resultText.setStyle("-fx-font-size: 16px;");
        grid.add(resultText, 0, 3, 2, 1);

        // --- 3. 設定 Scene 和 Stage ---
        Scene scene = new Scene(grid, 420, 250);

        grid.setStyle(
                "-fx-background-color: #F0F6FC;"
        );

        primaryStage.setTitle("JavaFX 溫度換算器");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 讀取輸入並計算溫度
    private void calculateTemperature() {

        try {
            double celsius =
                    Double.parseDouble(temperatureField.getText());

            temperature.setCelsius(celsius);

            String result = String.format(
                    "華氏溫度：%.1f °F\n%s",
                    temperature.toFahrenheit(),
                    temperature.suggest()
            );

            resultText.setText(result);
            resultText.setStyle(
                    "-fx-font-size: 16px; -fx-fill: #287A45;"
            );

        } catch (NumberFormatException e) {
            resultText.setText("請輸入有效的數字！");
            resultText.setStyle(
                    "-fx-font-size: 16px; -fx-fill: red;"
            );
        }
    }

    // 程式進入點
    public static void main(String[] args) {
        launch(args);
    }
}