package com.example;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Epic("Животные")
@Feature("Животное (Animal)")
@Tag("unit")
public class AnimalTest {

    private static final String UNKNOWN_KIND = "Всеядное";
    private static final String EXPECTED_UNKNOWN_KIND_MESSAGE =
            "Неизвестный вид животного, используйте значение Травоядное или Хищник";

    private Animal animal;

    @BeforeEach
    public void setUp() {
        animal = new Animal();
    }

    @Test
    @Story("Рацион")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("getFood(\"Травоядное\") возвращает растительный рацион")
    @Description("Для вида «Травоядное» метод должен вернуть список «Трава», «Различные растения».")
    public void getFoodReturnsHerbivoreDiet() throws Exception {
        List<String> expectedDiet = List.of("Трава", "Различные растения");

        List<String> actualDiet = requestFood("Травоядное");

        assertEquals(expectedDiet, actualDiet,
                "Травоядному животному предназначен растительный рацион");
    }

    @Test
    @Story("Рацион")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("getFood(\"Хищник\") возвращает рацион хищника")
    @Description("Для вида «Хищник» метод должен вернуть список «Животные», «Птицы», «Рыба».")
    public void getFoodReturnsPredatorDiet() throws Exception {
        List<String> expectedDiet = List.of("Животные", "Птицы", "Рыба");

        List<String> actualDiet = requestFood("Хищник");

        assertEquals(expectedDiet, actualDiet,
                "Хищнику предназначен рацион из животных, птиц и рыбы");
    }

    @Test
    @Story("Рацион")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("getFood отклоняет неизвестный вид животного")
    @Description("Для неизвестного вида животного метод выбрасывает Exception с подсказкой о допустимых значениях.")
    public void getFoodThrowsForUnknownKind() {
        Exception exception = requestFoodExpectingException(UNKNOWN_KIND);

        assertEquals(EXPECTED_UNKNOWN_KIND_MESSAGE, exception.getMessage(),
                "Сообщение должно подсказывать допустимые значения вида животного");
    }

    @Test
    @Story("Семейства")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("getFamily возвращает перечень семейств животных")
    @Description("Метод возвращает полный перечень семейств животных, перечисленных в требованиях.")
    public void getFamilyReturnsAllFamilies() {
        String expectedFamilies =
                "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";

        String actualFamilies = requestFamilies();

        assertEquals(expectedFamilies, actualFamilies,
                "Animal должен перечислять все известные семейства");
    }

    @Step("Запросить рацион для вида «{0}»")
    public List<String> requestFood(String animalKind) throws Exception {
        return animal.getFood(animalKind);
    }

    @Step("Запросить рацион для недопустимого вида «{0}» и ожидать исключение")
    public Exception requestFoodExpectingException(String animalKind) {
        return assertThrows(Exception.class, () -> animal.getFood(animalKind));
    }

    @Step("Запросить перечень семейств")
    public String requestFamilies() {
        return animal.getFamily();
    }
}
