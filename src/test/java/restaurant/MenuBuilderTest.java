package restaurant;

import org.junit.jupiter.api.Test;
import level1.restaurant.builder.MenuBuilder;
import level1.restaurant.model.Menu;

import static org.junit.jupiter.api.Assertions.*;

public class MenuBuilderTest {

    @Test
    void menuExecutiu() {
        Menu menu = MenuBuilder.create()
                .withEntrant("Amanida Mediterrània").isVegan().isGlutenFree()
                .withMainCourse("Filet de Vedella").withSupplement("Guarnició extra").done()
                .withDessert("Mousse de xocolata").done()
                .withDrink("Vi Negre")
                .build();

        assertEquals("Amanida Mediterrània", menu.getEntrant().getName());
        assertTrue(menu.getEntrant().isVegan());
        assertTrue(menu.getEntrant().isGlutenFree());
        assertEquals("Guarnició extra", menu.getMainCourse().getSupplement());
        assertEquals("Mousse de xocolata", menu.getDessert().getName());
        assertEquals("Vi Negre", menu.getDrink());
    }

    @Test
    void menuInfantil() {
        Menu menu = MenuBuilder.create()
                .withMainCourse("Macarrons amb tomàquet").done()
                .withDessert("Gelat de Vainilla").done()
                .withDrink("Suc de taronja")
                .build();

        assertNull(menu.getEntrant());
        assertNotNull(menu.getMainCourse());
        assertNotNull(menu.getDessert());
        assertEquals("Suc de taronja", menu.getDrink());
    }

    @Test
    void migMenuAmbCafe() {
        Menu menu = MenuBuilder.create()
                .withMainCourse("Risotto de bolets").isVegan().done()
                .withCoffee("Espresso")
                .withDrink("Aigua")
                .build();

        assertTrue(menu.getMainCourse().isVegan());
        assertEquals("Espresso", menu.getDessert().getName());
        assertEquals("Aigua", menu.getDrink());
    }

    @Test
    void menuSenseBeguda() {
        Menu menu = MenuBuilder.create()
                .withMainCourse("Paella Valenciana").done()
                .build();

        assertNotNull(menu.getMainCourse());
        assertNull(menu.getDrink());
        assertNull(menu.getDessert());
    }
}
