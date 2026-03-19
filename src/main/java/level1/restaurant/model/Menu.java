package level1.restaurant.model;

public class Menu {
    private final Dish entrant;
    private final Dish mainCourse;
    private final Dish dessert;
    private final String drink;

    public Menu(Dish entrant, Dish mainCourse, Dish dessert, String drink) {
        this.entrant = entrant;
        this.mainCourse = mainCourse;
        this.dessert = dessert;
        this.drink = drink;
    }

    public Dish getEntrant() { return entrant; }
    public Dish getMainCourse() { return mainCourse; }
    public Dish getDessert() { return dessert; }
    public String getDrink() { return drink; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Menu:\n");
        if (entrant != null)    sb.append(" - Entrant: ").append(entrant).append("\n");
        if (mainCourse != null) sb.append(" - Plat Principal: ").append(mainCourse).append("\n");
        if (dessert != null)    sb.append(" - Postres: ").append(dessert).append("\n");
        if (drink != null)      sb.append(" - Beguda: ").append(drink).append("\n");
        return sb.toString();
    }
}
