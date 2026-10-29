package lab4.rental;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Приложение «Калькулятор аренды недвижимости».
 * <p>
 * Пользователь выбирает вид недвижимости (жилая или коммерческая), вводит данные
 * и получает сведения об объекте и сумму арендной платы. Расчёт выполняют классы
 * {@link Residential} и {@link Commercial}; вызов {@link RentalProperty#calculateRent()}
 * демонстрирует динамический полиморфизм.
 * <p>
 * Главное меню: «Файл» («Новый расчет», «Выход») и «Справка» («Об авторе»).
 */
public class RentalApplication extends Application {

    /**
     * Создаёт приложение; окно строится позже, в методе {@link #start(Stage)}.
     */
    public RentalApplication() {
    }

    /** Название вида недвижимости «жилая». */
    private static final String RESIDENTIAL = "Жилая";
    /** Название вида недвижимости «коммерческая». */
    private static final String COMMERCIAL = "Коммерческая";

    /** Выбор вида недвижимости. */
    private final ComboBox<String> kindBox = new ComboBox<>();
    /** Адрес. */
    private final TextField addressField = new TextField();
    /** Площадь. */
    private final TextField areaField = new TextField();
    /** Цена 1 кв.м. */
    private final TextField priceField = new TextField();
    /** Срок аренды. */
    private final TextField termField = new TextField();

    /** Этаж жилой недвижимости. */
    private final ComboBox<String> resFloorBox = new ComboBox<>();
    /** Ремонт жилой недвижимости. */
    private final ComboBox<String> repairBox = new ComboBox<>();
    /** Наличие мебели. */
    private final CheckBox furnitureCheck = new CheckBox("Есть мебель");

    /** Тип коммерческого помещения. */
    private final ComboBox<String> typeBox = new ComboBox<>();
    /** Этаж коммерческого помещения. */
    private final TextField comFloorField = new TextField();
    /** Наличие парковки. */
    private final CheckBox parkingCheck = new CheckBox("Есть парковка");

    /** Блок полей жилой недвижимости. */
    private GridPane residentialPane;
    /** Блок полей коммерческой недвижимости. */
    private GridPane commercialPane;
    /** Поле вывода результата. */
    private final TextArea resultArea = new TextArea();

    /**
     * Создаёт интерфейс и показывает главное окно.
     *
     * @param stage главное окно приложения
     */
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(createMenuBar());
        root.setCenter(createContent());

        resetForm();

        stage.setTitle("Аренда недвижимости");
        stage.setScene(new Scene(root, 560, 640));
        stage.show();
    }

    /**
     * Создаёт главное меню: «Файл» («Новый расчет», «Выход») и «Справка» («Об авторе»).
     *
     * @return панель меню
     */
    private MenuBar createMenuBar() {
        MenuItem newItem = new MenuItem("Новый расчет");
        newItem.setOnAction(e -> resetForm());
        MenuItem exitItem = new MenuItem("Выход");
        exitItem.setOnAction(e -> Platform.exit());
        Menu fileMenu = new Menu("Файл");
        fileMenu.getItems().addAll(newItem, new SeparatorMenuItem(), exitItem);

        MenuItem aboutItem = new MenuItem("Об авторе");
        aboutItem.setOnAction(e -> showAlert(Alert.AlertType.INFORMATION, "Об авторе",
                "Автор: Юденков А.Д.\nГруппа: ЭТ-31\n\n"
                        + "Лабораторная работа №4, задание 2, вариант 12\n"
                        + "Тема: аренда недвижимости (классы RentalProperty, Residential, Commercial)"));
        Menu helpMenu = new Menu("Справка");
        helpMenu.getItems().add(aboutItem);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(fileMenu, helpMenu);
        return menuBar;
    }

    /**
     * Создаёт основное содержимое окна: поля ввода, кнопки и область результата.
     *
     * @return контейнер с содержимым
     */
    private VBox createContent() {
        kindBox.setItems(FXCollections.observableArrayList(RESIDENTIAL, COMMERCIAL));
        kindBox.setOnAction(e -> updatePanels());

        GridPane common = new GridPane();
        common.setHgap(10);
        common.setVgap(8);
        common.add(new Label("Вид недвижимости:"), 0, 0);
        common.add(kindBox, 1, 0);
        common.add(new Label("Адрес:"), 0, 1);
        common.add(addressField, 1, 1);
        common.add(new Label("Площадь, кв.м:"), 0, 2);
        common.add(areaField, 1, 2);
        common.add(new Label("Цена 1 кв.м, руб.:"), 0, 3);
        common.add(priceField, 1, 3);
        common.add(new Label("Срок аренды, мес.:"), 0, 4);
        common.add(termField, 1, 4);
        addressField.setPrefWidth(280);

        resFloorBox.setItems(FXCollections.observableArrayList("первый", "последний", "другой"));
        repairBox.setItems(FXCollections.observableArrayList("нет", "косметический", "евро"));
        residentialPane = new GridPane();
        residentialPane.setHgap(10);
        residentialPane.setVgap(8);
        residentialPane.add(new Label("Этаж:"), 0, 0);
        residentialPane.add(resFloorBox, 1, 0);
        residentialPane.add(new Label("Ремонт:"), 0, 1);
        residentialPane.add(repairBox, 1, 1);
        residentialPane.add(furnitureCheck, 1, 2);

        typeBox.setItems(FXCollections.observableArrayList("магазин", "офис", "ресторан", "другое"));
        commercialPane = new GridPane();
        commercialPane.setHgap(10);
        commercialPane.setVgap(8);
        commercialPane.add(new Label("Тип помещения:"), 0, 0);
        commercialPane.add(typeBox, 1, 0);
        commercialPane.add(new Label("Этаж:"), 0, 1);
        commercialPane.add(comFloorField, 1, 1);
        commercialPane.add(parkingCheck, 1, 2);

        Button calcButton = new Button("Рассчитать");
        calcButton.setDefaultButton(true);
        calcButton.setOnAction(e -> calculate());
        Button clearButton = new Button("Новый расчет");
        clearButton.setOnAction(e -> resetForm());
        HBox buttons = new HBox(10, calcButton, clearButton);

        resultArea.setEditable(false);
        resultArea.setPrefRowCount(8);

        VBox box = new VBox(12, common, residentialPane, commercialPane, buttons,
                new Label("Результат:"), resultArea);
        box.setPadding(new Insets(16));
        return box;
    }

    /**
     * Показывает блок полей, соответствующий выбранному виду недвижимости,
     * и скрывает другой блок.
     */
    private void updatePanels() {
        boolean residential = RESIDENTIAL.equals(kindBox.getValue());
        residentialPane.setVisible(residential);
        residentialPane.setManaged(residential);
        commercialPane.setVisible(!residential);
        commercialPane.setManaged(!residential);
    }

    /**
     * Возвращает форму в исходное состояние (пункт «Новый расчет»).
     */
    private void resetForm() {
        kindBox.setValue(RESIDENTIAL);
        addressField.clear();
        areaField.clear();
        priceField.clear();
        termField.clear();
        resFloorBox.setValue("другой");
        repairBox.setValue("нет");
        furnitureCheck.setSelected(false);
        typeBox.setValue("офис");
        comFloorField.setText("1");
        parkingCheck.setSelected(false);
        resultArea.clear();
        updatePanels();
        addressField.requestFocus();
    }

    /**
     * Читает данные формы, создаёт объект {@link Residential} или {@link Commercial}
     * и выводит информацию о нём и арендную плату. Ошибки ввода показываются в окне сообщения.
     */
    private void calculate() {
        try {
            String address = addressField.getText();
            double area = parseDouble(areaField.getText(), "Площадь");
            double price = parseDouble(priceField.getText(), "Цена 1 кв.м");
            int term = parseInt(termField.getText(), "Срок аренды");

            // Переменная базового типа: конкретный класс определяется выбором пользователя
            RentalProperty property;
            if (RESIDENTIAL.equals(kindBox.getValue())) {
                property = new Residential(address, area, price, term,
                        resFloorBox.getValue(), repairBox.getValue(), furnitureCheck.isSelected());
            } else {
                int floor = parseInt(comFloorField.getText(), "Этаж");
                property = new Commercial(address, area, price, term,
                        typeBox.getValue(), parkingCheck.isSelected(), floor);
            }

            // Динамический полиморфизм: вызывается метод того класса, к которому относится объект
            resultArea.setText(property + String.format("%n%nАрендная плата: %.2f руб.", property.calculateRent()));
        } catch (IllegalArgumentException ex) {
            resultArea.clear();
            showAlert(Alert.AlertType.ERROR, "Ошибка ввода", ex.getMessage());
        }
    }

    /**
     * Преобразует текст в вещественное число (допускается запятая).
     *
     * @param text  введённый текст
     * @param title название поля для сообщения об ошибке
     * @return число
     * @throws IllegalArgumentException если поле пустое или не является числом
     */
    private double parseDouble(String text, String title) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(title + ": поле не заполнено");
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(title + ": «" + text + "» не является числом");
        }
    }

    /**
     * Преобразует текст в целое число.
     *
     * @param text  введённый текст
     * @param title название поля для сообщения об ошибке
     * @return число
     * @throws IllegalArgumentException если поле пустое или не является целым числом
     */
    private int parseInt(String text, String title) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(title + ": поле не заполнено");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(title + ": «" + text + "» не является целым числом");
        }
    }

    /**
     * Показывает стандартное диалоговое окно.
     *
     * @param type    тип окна
     * @param title   заголовок
     * @param message текст сообщения
     */
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Запуск приложения.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
