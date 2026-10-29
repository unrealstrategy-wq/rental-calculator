package lab4.rental;

/**
 * Коммерческая недвижимость. Дополнительные поля: тип помещения (магазин, офис, ресторан и др.),
 * наличие парковки и этаж.
 */
public class Commercial extends RentalProperty {

    /** Тип помещения. */
    private String type;
    /** Наличие парковки. */
    private boolean parking;
    /** Этаж (не меньше 1). */
    private int floor;

    /**
     * Создаёт коммерческий объект со значениями по умолчанию.
     */
    public Commercial() {
        super();
        this.type = "другое";
        this.parking = false;
        this.floor = 1;
    }

    /**
     * Создаёт коммерческий объект с заданными данными.
     *
     * @param address     адрес
     * @param area        площадь, кв.м
     * @param pricePerSqm цена 1 кв.м, руб.
     * @param termMonths  срок аренды, месяцев
     * @param type        тип помещения
     * @param parking     есть ли парковка
     * @param floor       этаж (не меньше 1)
     * @throws IllegalArgumentException если любое из значений некорректно
     */
    public Commercial(String address, double area, double pricePerSqm, int termMonths,
                      String type, boolean parking, int floor) {
        super(address, area, pricePerSqm, termMonths);
        this.type = "другое";
        this.floor = 1;
        setType(type);
        this.parking = parking;
        setFloor(floor);
    }

    /**
     * Возвращает тип помещения.
     *
     * @return тип помещения
     */
    public String getType() {
        return type;
    }

    /**
     * Возвращает признак наличия парковки.
     *
     * @return {@code true}, если парковка есть
     */
    public boolean isParking() {
        return parking;
    }

    /**
     * Возвращает этаж.
     *
     * @return этаж
     */
    public int getFloor() {
        return floor;
    }

    /**
     * Устанавливает тип помещения.
     *
     * @param type тип помещения (не пустой; регистр не важен)
     * @throws IllegalArgumentException если тип пустой
     */
    public void setType(String type) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Тип помещения не может быть пустым");
        }
        this.type = type.trim().toLowerCase();
    }

    /**
     * Устанавливает наличие парковки.
     *
     * @param parking {@code true}, если парковка есть
     */
    public void setParking(boolean parking) {
        this.parking = parking;
    }

    /**
     * Устанавливает этаж.
     *
     * @param floor этаж (не меньше 1)
     * @throws IllegalArgumentException если этаж меньше 1
     */
    public void setFloor(int floor) {
        if (floor < 1) {
            throw new IllegalArgumentException("Этаж должен быть не меньше 1");
        }
        this.floor = floor;
    }

    /**
     * Коэффициент типа помещения: магазин 1,3; офис 1,1; ресторан 1,6; остальные 1.
     *
     * @return коэффициент типа
     */
    private double typeCoefficient() {
        switch (type) {
            case "магазин":
                return 1.3;
            case "офис":
                return 1.1;
            case "ресторан":
                return 1.6;
            default:
                return 1.0;
        }
    }

    /**
     * Рассчитывает аренду коммерческого помещения: базовая сумма сразу увеличивается в 2 раза,
     * затем учитываются тип помещения, парковка (+30%) и первый этаж (+40%).
     *
     * @return арендная плата, руб.
     */
    @Override
    public double calculateRent() {
        double rent = baseRent() * 2;
        rent *= typeCoefficient();
        if (parking) {
            rent *= 1.3;
        }
        if (floor == 1) {
            rent *= 1.4;
        }
        return rent;
    }

    /**
     * Возвращает информацию об объекте с признаками коммерческой недвижимости.
     *
     * @return многострочное описание
     */
    @Override
    public String toString() {
        return super.toString() + String.format("%nТип: коммерческая; помещение: %s; парковка: %s; этаж: %d",
                type, parking ? "есть" : "нет", floor);
    }
}
