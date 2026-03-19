package level1.restaurant.model;

public class Dish {
    private final String name;
    private final boolean vegan;
    private final boolean glutenFree;
    private final String supplement;

    private Dish(Builder builder) {
        this.name = builder.name;
        this.vegan = builder.vegan;
        this.glutenFree = builder.glutenFree;
        this.supplement = builder.supplement;
    }

    public String getName() { return name; }
    public boolean isVegan() { return vegan; }
    public boolean isGlutenFree() { return glutenFree; }
    public String getSupplement() { return supplement; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        if (vegan) sb.append(" (Vegan)");
        if (glutenFree) sb.append(" (Gluten Free)");
        if (supplement != null) sb.append(", Supplement: ").append(supplement);
        return sb.toString();
    }

    public static class Builder {
        private final String name;
        private boolean vegan = false;
        private boolean glutenFree = false;
        private String supplement = null;

        public Builder(String name) {
            this.name = name;
        }

        public Builder vegan() { this.vegan = true; return this; }
        public Builder glutenFree() { this.glutenFree = true; return this; }
        public Builder supplement(String supplement) { this.supplement = supplement; return this; }

        public Dish build() { return new Dish(this); }
    }
}
