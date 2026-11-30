package ru.oivt.rectanglecli.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import ru.oivt.rectanglecli.model.Circle;
import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.model.Shape;
import ru.oivt.rectanglecli.model.Triangle;
import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {

    private Shape currentShape;
    private final List<String> history = new ArrayList<>();

    // Элементы интерфейса, к которым нужен доступ из методов
    private TextArea outputArea;
    private TextField fieldA;
    private TextField fieldB;
    private Label labelA;
    private Label labelB;
    private ComboBox<String> shapeCombo;
    private VBox rectOnlyPane; // Панель с кнопками, доступными только для прямоугольника

    @Override
    public void start(Stage primaryStage) {
        // --- 1. Панель настроек (слева) ---
        shapeCombo = new ComboBox<>();
        shapeCombo.getItems().addAll("Прямоугольник", "Квадрат", "Круг", "Треугольник");
        shapeCombo.setValue("Прямоугольник");

        labelA = new Label("Длина a:");
        fieldA = new TextField();
        labelB = new Label("Ширина b:");
        fieldB = new TextField();

        Button btnCreate = new Button("Создать фигуру");
        btnCreate.setMaxWidth(Double.MAX_VALUE);

        VBox inputBox = new VBox(10,
                new Label("Выберите фигуру:"), shapeCombo,
                labelA, fieldA,
                labelB, fieldB,
                btnCreate
        );
        inputBox.setPadding(new Insets(10));
        inputBox.setPrefWidth(200);

        // --- 2. Панель действий (справа) ---
        Button btnPerimeter = new Button("Периметр");
        Button btnArea = new Button("Площадь");
        Button btnDiagonal = new Button("Диагональ");
        Button btnCircumscribed = new Button("Описанная окружность");
        Button btnInscribed = new Button("Вписанная окружность");

        // Кнопки, которые доступны только для прямоугольника/квадрата
        rectOnlyPane = new VBox(5, btnDiagonal, btnCircumscribed, btnInscribed);
        rectOnlyPane.setPadding(new Insets(5));
        rectOnlyPane.setStyle("-fx-border-color: lightgray; -fx-border-radius: 5;");

        Button btnHistory = new Button("История");
        Button btnHelp = new Button("Справка");
        Button btnAbout = new Button("О программе");
        Button btnClear = new Button("Очистить экран");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefHeight(200);

        VBox actionBox = new VBox(8,
                new Label("Действия:"),
                btnPerimeter, btnArea,
                rectOnlyPane,
                new Separator(),
                btnHistory, btnHelp, btnAbout, btnClear,
                new Label("Результат:"), outputArea
        );
        actionBox.setPadding(new Insets(10));
        actionBox.setPrefWidth(300);

        // --- 3. Общая компоновка (SplitPane) ---
        SplitPane root = new SplitPane(inputBox, actionBox);
        root.setDividerPositions(0.35);

        // --- 4. Обработчики событий ---

        // Создание фигуры
        btnCreate.setOnAction(_ -> createShape());

        // Обработчик смены фигуры в ComboBox
        shapeCombo.setOnAction(_ -> updateInputFields());

        // Расчёты
        btnPerimeter.setOnAction(_ -> {
            if (currentShape == null) { print("Сначала создайте фигуру!"); return; }
            String res = String.format("Периметр (%s): %.2f", currentShape.getName(), currentShape.perimeter());
            print(res);
            addHistory(res);
        });

        btnArea.setOnAction(_ -> {
            if (currentShape == null) { print("Сначала создайте фигуру!"); return; }
            String res = String.format("Площадь (%s): %.2f", currentShape.getName(), currentShape.area());
            print(res);
            addHistory(res);
        });

        btnDiagonal.setOnAction(_ -> {
            if (currentShape instanceof Rectangle r) {
                String res = String.format("Диагональ: %.2f", r.diagonal());
                print(res);
                addHistory(res);
            }
        });

        btnCircumscribed.setOnAction(_ -> {
            if (currentShape instanceof Rectangle r) {
                String res = String.format("Описанная окружность: %.2f", Math.PI * r.diagonal());
                print(res);
                addHistory(res);
            }
        });

        btnInscribed.setOnAction(_ -> {
            if (currentShape instanceof Rectangle r) {
                if (r.isSquare()) {
                    String res = String.format("Вписанная окружность: %.2f", r.inscribedCircleRadius());
                    print(res);
                    addHistory(res);
                } else {
                    print("Вписанная окружность существует только для квадрата.");
                }
            }
        });

        btnHistory.setOnAction(_ -> {
            if (history.isEmpty()) {
                print("История пуста.");
            } else {
                print("--- История ---");
                for (int i = 0; i < history.size(); i++) {
                    print((i + 1) + ". " + history.get(i));
                }
                print("---------------");
            }
        });

        btnHelp.setOnAction(_ -> showHelpDialog());

        btnAbout.setOnAction(_ -> {
            print("=== О ПРОГРАММЕ ===");
            print("Shape Calculator v3.0 (GUI Edition)");
            print("Автор: Ковалева Варвара");
            print("Технологии: Java 17, JavaFX.");
        });

        btnClear.setOnAction(_ -> outputArea.clear());

        // --- 5. Настройка окна ---
        Scene scene = new Scene(root, 600, 500);
        primaryStage.setTitle("Shape Calculator (GUI)");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Инициализация полей при старте
        updateInputFields();
    }

    /**
     * Обновляет видимость полей ввода в зависимости от выбранной фигуры.
     */
    private void updateInputFields() {
        String choice = shapeCombo.getValue();
        if ("Круг".equals(choice)) {
            labelA.setText("Радиус r:");
            fieldA.setVisible(true);
            labelB.setVisible(false);
            fieldB.setVisible(false);
        } else if ("Треугольник".equals(choice)) {
            labelA.setText("Сторона a:");
            fieldA.setVisible(true);
            labelB.setVisible(false);
            fieldB.setVisible(false);
        } else if ("Квадрат".equals(choice)) {
            labelA.setText("Сторона a:");
            fieldA.setVisible(true);
            labelB.setVisible(false);
            fieldB.setVisible(false);
        } else { // Прямоугольник
            labelA.setText("Длина a:");
            labelB.setText("Ширина b:");
            fieldA.setVisible(true);
            labelB.setVisible(true);
            fieldB.setVisible(true);
        }
    }

    /**
     * Создаёт фигуру на основе введённых данных.
     */
    private void createShape() {
        try {
            String choice = shapeCombo.getValue();
            double a = Double.parseDouble(fieldA.getText());
            if (a <= 0) { print("Ошибка: значение должно быть > 0"); return; }

            if ("Круг".equals(choice)) {
                currentShape = new Circle(a);
            } else if ("Треугольник".equals(choice)) {
                currentShape = new Triangle(a);
            } else if ("Квадрат".equals(choice)) {
                currentShape = new Rectangle(a, a);
            } else {
                double b = Double.parseDouble(fieldB.getText());
                if (b <= 0) { print("Ошибка: значение должно быть > 0"); return; }
                currentShape = new Rectangle(a, b);
            }

            // Включаем/выключаем панель с доп. кнопками
            boolean isRect = currentShape instanceof Rectangle;
            rectOnlyPane.setVisible(isRect);
            rectOnlyPane.setManaged(isRect); // чтобы не занимала место

            print("Фигура создана: " + currentShape.getName());

        } catch (NumberFormatException ex) {
            print("Ошибка: введите корректные числа.");
        }
    }
    
    /**
     * Открывает отдельное окно со справкой (вместо вывода в TextArea).
     * Так пользователь может читать справку и при этом работать с программой.
     */
    private void showHelpDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Справка");
        alert.setHeaderText("Shape Calculator — руководство пользователя");

        String helpText =
                "ДОСТУПНЫЕ ФИГУРЫ:\n" +
                "  • Прямоугольник — вводятся длина a и ширина b\n" +
                "  • Квадрат — вводится сторона a (a = b)\n" +
                "  • Круг — вводится радиус r\n" +
                "  • Треугольник — вводится сторона a (равносторонний)\n\n" +
                "ОСНОВНЫЕ ОПЕРАЦИИ (для любой фигуры):\n" +
                "  • Периметр:\n" +
                "      - прямоугольник: P = 2(a + b)\n" +
                "      - квадрат:       P = 4a\n" +
                "      - круг:          P = 2πr\n" +
                "      - треугольник:   P = 3a\n" +
                "  • Площадь:\n" +
                "      - прямоугольник: S = a * b\n" +
                "      - квадрат:       S = a²\n" +
                "      - круг:          S = πr²\n" +
                "      - треугольник:   S = (√3 / 4) * a²\n\n" +
                "ОПЕРАЦИИ ТОЛЬКО ДЛЯ ПРЯМОУГОЛЬНИКА / КВАДРАТА:\n" +
                "  • Диагональ:              d = √(a² + b²)\n" +
                "  • Описанная окружность:   C = π * d\n" +
                "  • Вписанная окружность:   r = a / 2 (только для квадрата)\n\n" +
                "ФОРМАТ ВВОДА:\n" +
                "  • Вещественные числа: 10, 3.5, 0.25\n" +
                "  • Разделитель — точка (3.5)\n" +
                "  • Значения строго больше 0\n" +
                "  • При ошибке — сообщение и возможность повторить\n\n" +
                "СЛУЖЕБНЫЕ КНОПКИ:\n" +
                "  • История — показать все вычисления за сессию\n" +
                "  • Справка — это окно\n" +
                "  • О программе — версия и автор\n" +
                "  • Очистить экран — очистить область результата\n\n" +
                "СОВЕТЫ:\n" +
                "  • Для квадрата достаточно ввести одну сторону\n" +
                "  • История очищается при перезапуске программы\n" +
                "  • Результаты округляются до 2 знаков";

        // TextArea позволяет прокручивать длинный текст
        TextArea textArea = new TextArea(helpText);
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefHeight(400);
        textArea.setPrefWidth(500);
        textArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12;");

        alert.getDialogPane().setContent(textArea);
        alert.showAndWait();
    }

    private void print(String text) {
        outputArea.appendText(text + "\n");
    }

    private void addHistory(String record) {
        history.add(record);
    }

    public static void main(String[] args) {
        launch(args);
    }
}