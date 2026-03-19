package level1.restaurant;

import level1.restaurant.builder.MenuBuilder;
import level1.restaurant.model.Menu;

public class Main {
    public static void main(String[] args) {


        Menu executiveMenu = MenuBuilder.create()
            .withEntrant("Amanida Mediterrània")
                .isVegan()
                .isGlutenFree()
            .withMainCourse("Filet de Vedella")
                .withSupplement("Guarnició extra")
                .done()
            .withDessert("Mousse de xocolata")
                .done()
            .withDrink("Vi Negre")
            .build();

        System.out.println("=== Menú Executiu ===");
        System.out.print(executiveMenu);


        Menu kidsMenu = MenuBuilder.create()
            .withMainCourse("Macarrons amb tomàquet")
                .done()
            .withDessert("Gelat de Vainilla")
                .done()
            .withDrink("Suc de taronja")
            .build();

        System.out.println("=== Menú Infantil ===");
        System.out.print(kidsMenu);


        Menu halfMenu = MenuBuilder.create()
            .withMainCourse("Risotto de bolets")
                .isVegan()
                .done()
            .withCoffee("Espresso")
            .withDrink("Aigua")
            .build();

        System.out.println("=== Mig Menú (amb cafè) ===");
        System.out.print(halfMenu);


        Menu noDrinkMenu = MenuBuilder.create()
            .withMainCourse("Paella Valenciana")
                .isGlutenFree()
                .done()
            .withDessert("Crema catalana")
                .isGlutenFree()
                .done()
            .build();

        System.out.println("=== Menú sense Beguda ===");
        System.out.print(noDrinkMenu);

        System.out.println("Tots els menús construïts correctament.");
    }
}
