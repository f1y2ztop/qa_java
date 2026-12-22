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

@Epic("Животные")
@Feature("Кошачьи (Feline)")
@Tag("unit")
public class FelineTest {

    private Feline feline;

    @BeforeEach
    public void setUp() {
        feline = new Feline();
    }

    @Test
    @Story("Питание")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("eatMeat возвращает рацион хищника")
    @Description("Feline.eatMeat возвращает рацион хищника: животных, птиц и рыбу.")
    public void eatMeatReturnsPredatorDiet() throws Exception {
        List<String> expectedDiet = List.of("Животные", "Птицы", "Рыба");

        List<String> actualDiet = requestPredatorDiet();

        assertEquals(expectedDiet, actualDiet,
                "Кошачьи — хищники, их рацион должен состоять из животных, птиц и рыбы");
    }

    @Test
    @Story("Семейство")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("getFamily возвращает семейство «Кошачьи»")
    @Description("Feline.getFamily переопределяет семейство и возвращает «Кошачьи».")
    public void getFamilyReturnsFelineFamily() {
        String actualFamily = requestFamily();

        assertEquals("Кошачьи", actualFamily, "Feline относится к семейству кошачьих");
    }

    @Test
    @Story("Потомство")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("getKittens без аргументов возвращает одного котёнка")
    @Description("Вызов getKittens() без аргументов должен вернуть одного котёнка.")
    public void getKittensReturnsOneByDefault() {
        int actualKittens = requestDefaultKittens();

        assertEquals(1, actualKittens, "По умолчанию у Feline должен быть один котёнок");
    }

    @Step("Запросить рацион хищника")
    public List<String> requestPredatorDiet() throws Exception {
        return feline.eatMeat();
    }

    @Step("Запросить название семейства")
    public String requestFamily() {
        return feline.getFamily();
    }

    @Step("Запросить количество котят по умолчанию")
    public int requestDefaultKittens() {
        return feline.getKittens();
    }
}
