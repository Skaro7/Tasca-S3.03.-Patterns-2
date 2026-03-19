package level1.restaurant.builder;

import level1.restaurant.model.Dish;
import level1.restaurant.model.Menu;


public class MenuBuilder {

    private MenuBuilder() {}

    public static StartStep create() {
        return new EntrantStepImpl(new MenuState());
    }


    public interface StartStep {
        EntrantConfig withEntrant(String name);
        MainCourseConfig withMainCourse(String name);
    }

    public interface EntrantConfig {
        EntrantConfig isVegan();
        EntrantConfig isGlutenFree();
        MainCourseConfig withMainCourse(String name);
    }

    public interface MainCourseConfig {
        MainCourseConfig isVegan();
        MainCourseConfig isGlutenFree();
        MainCourseConfig withSupplement(String supplement);
        AfterMainCourseStep done();
    }

    public interface AfterMainCourseStep {
        DessertConfig withDessert(String name);
        DrinkOrBuildStep withCoffee(String name);
        BuildStep withDrink(String drink);
        Menu build();
    }

    public interface DessertConfig {
        DessertConfig isVegan();
        DessertConfig isGlutenFree();
        DrinkOrBuildStep done();
    }

    public interface DrinkOrBuildStep {
        BuildStep withDrink(String drink);
        Menu build();
    }

    public interface BuildStep {
        Menu build();
    }

    private static class MenuState {
        Dish.Builder entrant;
        Dish.Builder mainCourse;
        Dish.Builder dessert;
        String drink;
    }

    private static class EntrantStepImpl implements StartStep {
        private final MenuState state;
        EntrantStepImpl(MenuState state) { this.state = state; }

        @Override
        public EntrantConfig withEntrant(String name) {
            state.entrant = new Dish.Builder(name);
            return new EntrantConfigImpl(state);
        }

        @Override
        public MainCourseConfig withMainCourse(String name) {
            state.mainCourse = new Dish.Builder(name);
            return new MainCourseConfigImpl(state);
        }
    }

    private static class EntrantConfigImpl implements EntrantConfig {
        private final MenuState state;
        EntrantConfigImpl(MenuState state) { this.state = state; }

        @Override public EntrantConfig isVegan()      { state.entrant.vegan();      return this; }
        @Override public EntrantConfig isGlutenFree() { state.entrant.glutenFree(); return this; }

        @Override
        public MainCourseConfig withMainCourse(String name) {
            state.mainCourse = new Dish.Builder(name);
            return new MainCourseConfigImpl(state);
        }
    }

    private static class MainCourseConfigImpl implements MainCourseConfig {
        private final MenuState state;
        MainCourseConfigImpl(MenuState state) { this.state = state; }

        @Override public MainCourseConfig isVegan()                { state.mainCourse.vegan();        return this; }
        @Override public MainCourseConfig isGlutenFree()           { state.mainCourse.glutenFree();   return this; }
        @Override public MainCourseConfig withSupplement(String s) { state.mainCourse.supplement(s); return this; }

        @Override
        public AfterMainCourseStep done() {
            return new AfterMainCourseStepImpl(state);
        }
    }

    private static class AfterMainCourseStepImpl implements AfterMainCourseStep {
        private final MenuState state;
        AfterMainCourseStepImpl(MenuState state) { this.state = state; }

        @Override
        public DessertConfig withDessert(String name) {
            state.dessert = new Dish.Builder(name);
            return new DessertConfigImpl(state);
        }

        @Override
        public DrinkOrBuildStep withCoffee(String name) {
            state.dessert = new Dish.Builder(name);
            return new DrinkOrBuildStepImpl(state);
        }

        @Override
        public BuildStep withDrink(String drink) {
            state.drink = drink;
            return new BuildStepImpl(state);
        }

        @Override
        public Menu build() { return MenuBuilder.build(state); }
    }

    private static class DessertConfigImpl implements DessertConfig {
        private final MenuState state;
        DessertConfigImpl(MenuState state) { this.state = state; }

        @Override public DessertConfig isVegan()      { state.dessert.vegan();      return this; }
        @Override public DessertConfig isGlutenFree() { state.dessert.glutenFree(); return this; }

        @Override
        public DrinkOrBuildStep done() {
            return new DrinkOrBuildStepImpl(state);
        }
    }

    private static class DrinkOrBuildStepImpl implements DrinkOrBuildStep {
        private final MenuState state;
        DrinkOrBuildStepImpl(MenuState state) { this.state = state; }

        @Override
        public BuildStep withDrink(String drink) {
            state.drink = drink;
            return new BuildStepImpl(state);
        }

        @Override
        public Menu build() { return MenuBuilder.build(state); }
    }

    private static class BuildStepImpl implements BuildStep {
        private final MenuState state;
        BuildStepImpl(MenuState state) { this.state = state; }

        @Override
        public Menu build() { return MenuBuilder.build(state); }
    }

    private static Menu build(MenuState state) {
        return new Menu(
            state.entrant    != null ? state.entrant.build()    : null,
            state.mainCourse != null ? state.mainCourse.build() : null,
            state.dessert    != null ? state.dessert.build()    : null,
            state.drink
        );
    }
}
