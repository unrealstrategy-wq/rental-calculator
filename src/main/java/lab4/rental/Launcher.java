package lab4.rental;

import javafx.application.Application;

/**
 * Вспомогательный класс запуска. Позволяет стартовать приложение из IntelliJ IDEA
 * без настройки VM options (главный класс, наследующий {@link Application},
 * при запуске с classpath требует модульную конфигурацию).
 */
public class Launcher {

    /**
     * Создаёт вспомогательный объект запуска (не используется напрямую).
     */
    public Launcher() {
    }

    /**
     * Запуск приложения.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Application.launch(RentalApplication.class, args);
    }
}
