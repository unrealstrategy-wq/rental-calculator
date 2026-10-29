package lab4.rental;

/**
 * Жилая недвижимость. Дополнительные поля: этаж (первый / последний / другой),
 * ремонт (нет / косметический / евро) и наличие мебели.
 */
public class Residential extends RentalProperty {

    /** Этаж: «первый», «последний» или «другой». */
    private String floor;
    /** Ремонт: «нет», «косметический» или «евро». */
    private String repair;
    /** Наличие мебели. */
    private boolean furniture;

    /**
     * Создаёт жилой объект со значениями по умолчанию.
     */
    public Residential() {
        super();
        this.floor = "другой";
        this.repair = "нет";
        this.furniture = false;
    }

    /**
     * Создаёт жилой объект с заданными данными.
     *
     * @param address     адрес
     * @param area        площадь, кв.м
     * @param pricePerSqm цена 1 кв.м, руб.
     * @param termMonths  срок аренды, месяцев
     * @param floor       этаж («первый», «последний», «другой»)
     * @param repair      ремонт («нет», «косметический», «евро»)
     * @param furniture   есть ли мебель
     * @throws IllegalArgumentException если любое из значений некорректно
     */
    public Residential(String address, double area, double pricePerSqm, int termMonths,
                       String floor, String repair, boolean furniture) {
        super(address, area, pricePerSqm, termMonths);
        this.floor = "другой";
        this.repair = "нет";
        setFloor(floor);
        setRepair(repair);
        this.furniture = furniture;
    }

    /**
     * Возвращает этаж.
     *
     * @return «первый», «последний» или «другой»
     */
    public String getFloor() {
        return floor;
    }

    /**
     * Возвращает вид ремонта.
     *
     * @return «нет», «косметический» или «евро»
     */
    public String getRepair() {
        return repair;
    }

    /**
     * Возвращает признак наличия мебели.
     *
     * @return {@code true}, если мебель есть
     */
    public boolean isFurniture() {
        return furniture;
    }

    /**
     * Устанавливает этаж.
     *
     * @param floor «первый», «последний» или «другой» (регистр не важен)
     * @throws IllegalArgumentException если значение не из списка
     */
    public void setFloor(String floor) {
        String f = floor == null ? "" : floor.trim().toLowerCase();
        if (f.equals("первый") || f.equals("последний") || f.equals("другой")) {
            this.floor = f;
        } else {
            throw new IllegalArgumentException("Этаж должен быть «первый», «последний» или «другой»");
        }
    }

    /**
     * Устанавливает вид ремонта.
     *
     * @param repair «нет», «косметический» или «евро» (регистр не важен)
     * @throws IllegalArgumentException если значение не из списка
     */
    public void setRepair(String repair) {
        String r = repair == null ? "" : repair.trim().toLowerCase();
        if (r.equals("нет") || r.equals("косметический") || r.equals("евро")) {
            this.repair = r;
        } else {
            throw new IllegalArgumentException("Ремонт должен быть «нет», «косметический» или «евро»");
        }
    }

    /**
     * Устанавливает наличие мебели.
     *
     * @param furniture {@code true}, если мебель есть
     */
    public void setFurniture(boolean furniture) {
        this.furniture = furniture;
    }

    /**
     * Рассчитывает аренду жилья. К базовой сумме применяются: этаж (первый −10%, последний +10%),
     * ремонт (нет −15%, евро +20%) и мебель (+50%).
     *
     * @return арендная плата, руб.
     */
    @Override
    public double calculateRent() {
        double rent = baseRent();
        if (floor.equals("первый")) {
            rent *= 0.9;
        } else if (floor.equals("последний")) {
            rent *= 1.1;
        }
        if (repair.equals("нет")) {
            rent *= 0.85;
        } else if (repair.equals("евро")) {
            rent *= 1.2;
        }
        if (furniture) {
            rent *= 1.5;
        }
        return rent;
    }

    /**
     * Возвращает информацию об объекте с признаками жилой недвижимости.
     *
     * @return многострочное описание
     */
    @Override
    public String toString() {
        return super.toString() + String.format("%nТип: жилая; этаж: %s; ремонт: %s; мебель: %s",
                floor, repair, furniture ? "есть" : "нет");
    }
}
