package ru.oivt.rectanglecli.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import ru.oivt.rectanglecli.model.Rectangle;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Создаём элементы интерфейса
        Label labelA = new Label("Длина a:");
        TextField fieldA = new TextField();
        Label labelB = new Label("Ширина b:");
        TextField fieldB = new TextField();

        Button btnPerimeter = new Button("Периметр");
        Button btnArea = new Button("Площадь");

        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(4);

        // 2. Обработчик кнопки "Периметр"
        btnPerimeter.setOnAction(e -> {
            try {
                double a = Double.parseDouble(fieldA.getText());
                double b = Double.parseDouble(fieldB.getText());
                if (a <= 0 || b <= 0) {
                    resultArea.setText("Ошибка: числа должны быть > 0");
                    return;
                }
                Rectangle rect = new Rectangle(a, b);
                resultArea.setText(String.format("Периметр: %.2f", rect.perimeter()));
            } catch (NumberFormatException ex) {
                resultArea.setText("Ошибка: введите числа (например 10 или 3.5)");
            }
        });

        // 3. Обработчик кнопки "Площадь"
        btnArea.setOnAction(e -> {
            try {
                double a = Double.parseDouble(fieldA.getText());
                double b = Double.parseDouble(fieldB.getText());
                if (a <= 0 || b <= 0) {
                    resultArea.setText("Ошибка: числа должны быть > 0");
                    return;
                }
                Rectangle rect = new Rectangle(a, b);
                resultArea.setText(String.format("Площадь: %.2f", rect.area()));
            } catch (NumberFormatException ex) {
                resultArea.setText("Ошибка: введите числа");
            }
        });

        // 4. Верстка (GridPane — сетка)
        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(10);
        root.setVgap(10);

        root.add(labelA, 0, 0);
        root.add(fieldA, 1, 0);
        root.add(labelB, 0, 1);
        root.add(fieldB, 1, 1);
        root.add(btnPerimeter, 0, 2);
        root.add(btnArea, 1, 2);
        root.add(resultArea, 0, 3, 2, 1); // занимает 2 колонки

        // 5. Настройка окна
        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("Rectangle Calculator (GUI)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}