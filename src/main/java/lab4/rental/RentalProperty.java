package lab4.rental;

/**
 * Абстрактный базовый класс «Аренда недвижимости».
 * <p>
 * Хранит общие для всех видов недвижимости данные: адрес, площадь, цену 1 кв.м и срок аренды.
 * Расчёт арендной платы ({@link #calculateRent()}) задаётся абстрактным методом и реализуется
 * в подклассах {@link Residential} и {@link Commercial}.
 */
public abstract class RentalProperty {

    /** Адрес объекта. */
    private String address;
    /** Площадь, кв.м. */
    private double area;
    /** Цена 1 кв.м, руб. */
    private double pricePerSqm;
    /** Срок аренды, месяцев. */
    private int termMonths;

    /**
     * Создаёт объект со значениями по умолчанию (адрес «не указан», срок 1 месяц).
     */
    public RentalProperty() {
        this.address = "не указан";
        this.area = 0;
        this.pricePerSqm = 0;
        this.termMonths = 1;
    }

    /**
     * Создаёт объект с заданными данными. Значения проверяются сеттерами.
     *
     * @param address     адрес
     * @param area        площадь, кв.м
     * @param pricePerSqm цена 1 кв.м, руб.
     * @param termMonths  срок аренды, месяцев
     * @throws IllegalArgumentException если любое из значений некорректно
     */
    public RentalProperty(String address, double area, double pricePerSqm, int termMonths) {
        this();
        setAddress(address);
        setArea(area);
        setPricePerSqm(pricePerSqm);
        setTermMonths(termMonths);
    }

    /**
     * Возвращает адрес.
     *
     * @return адрес объекта
     */
    public String getAddress() {
        return address;
    }

    /**
     * Возвращает площадь.
     *
     * @return площадь, кв.м
     */
    public double getArea() {
        return area;
    }

    /**
     * Возвращает цену 1 кв.м.
     *
     * @return цена 1 кв.м, руб.
     */
    public double getPricePerSqm() {
        return pricePerSqm;
    }

    /**
     * Возвращает срок аренды.
     *
     * @return срок, месяцев
     */
    public int getTermMonths() {
        return termMonths;
    }

    /**
     * Устанавливает адрес.
     *
     * @param address адрес (не пустой)
     * @throws IllegalArgumentException если адрес пустой
     */
    public void setAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Адрес не может быть пустым");
        }
        this.address = address.trim();
    }

    /**
     * Устанавливает площадь.
     *
     * @param area площадь, кв.м (больше 0)
     * @throws IllegalArgumentException если значение не положительное
     */
    public void setArea(double area) {
        if (!(area > 0) || Double.isInfinite(area)) {
            throw new IllegalArgumentException("Площадь должна быть больше 0");
        }
        this.area = area;
    }

    /**
     * Устанавливает цену 1 кв.м.
     *
     * @param pricePerSqm цена, руб. (больше 0)
     * @throws IllegalArgumentException если значение не положительное
     */
    public void setPricePerSqm(double pricePerSqm) {
        if (!(pricePerSqm > 0) || Double.isInfinite(pricePerSqm)) {
            throw new IllegalArgumentException("Цена 1 кв.м должна быть больше 0");
        }
        this.pricePerSqm = pricePerSqm;
    }

    /**
     * Устанавливает срок аренды.
     *
     * @param termMonths срок, месяцев (больше 0)
     * @throws IllegalArgumentException если значение не положительное
     */
    public void setTermMonths(int termMonths) {
        if (termMonths <= 0) {
            throw new IllegalArgumentException("Срок аренды должен быть больше 0 месяцев");
        }
        this.termMonths = termMonths;
    }

    /**
     * Коэффициент срока аренды: 0,9 при сроке не менее 6 месяцев, иначе 1,5.
     *
     * @return коэффициент срока
     */
    public double getTermCoefficient() {
        return termMonths >= 6 ? 0.9 : 1.5;
    }

    /**
     * Общая часть расчёта: площадь × цена 1 кв.м × коэффициент срока.
     *
     * @return базовая арендная плата, руб.
     */
    protected double baseRent() {
        return area * pricePerSqm * getTermCoefficient();
    }

    /**
     * Рассчитывает итоговую арендную плату. Реализуется в подклассах (динамический полиморфизм).
     *
     * @return арендная плата, руб.
     */
    public abstract double calculateRent();

    /**
     * Возвращает общую информацию об объекте.
     *
     * @return строка с адресом, площадью, ценой и сроком
     */
    @Override
    public String toString() {
        return String.format("Адрес: %s%nПлощадь: %.1f кв.м; цена 1 кв.м: %.2f руб.; срок: %d мес.",
                address, area, pricePerSqm, termMonths);
    }
}
