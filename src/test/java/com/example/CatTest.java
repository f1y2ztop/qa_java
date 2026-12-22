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
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Epic("Животные")
@Feature("Кошка (Cat)")
@Tag("unit")
public class CatTest {

    @Mock
    private Feline feline;

    private Cat cat;

    @BeforeEach
    public void setUp() {
        cat = new Cat(feline);
    }

    @Test
    @Story("Голос")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Кошка издаёт звук «Мяу»")
    @Description("Кошка должна издавать звук «Мяу».")
    public void getSoundReturnsMeow() {
        String actualSound = requestSound();

        assertEquals("Мяу", actualSound, "Кошка должна мяукать");
    }

    @Test
    @Story("Питание")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("getFood возвращает рацион, полученный от Feline")
    @Description("Cat.getFood делегирует получение рациона объекту Feline и возвращает его результат без изменений.")
    public void getFoodReturnsFelineDiet() throws Exception {
        List<String> expectedDiet = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedDiet);

        List<String> actualDiet = requestFood();

        assertEquals(expectedDiet, actualDiet,
                "Кошка должна получать рацион хищника от Feline");
        verify(feline).eatMeat();
    }

    @Test
    @Story("Питание")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("getFood пробрасывает исключение Feline")
    @Description("Если Feline.eatMeat завершился исключением, Cat.getFood должен пробросить то же исключение.")
    public void getFoodPropagatesFelineException() throws Exception {
        Exception foodError = new Exception("Feline: ошибка получения рациона");
        when(feline.eatMeat()).thenThrow(foodError);

        Exception actualException = requestFoodExpectingException();

        assertSame(foodError, actualException,
                "Исключение Feline должно пробрасываться без подмены");
        verify(feline).eatMeat();
    }

    @Step("Запросить у кошки звук")
    public String requestSound() {
        return cat.getSound();
    }

    @Step("Запросить у кошки рацион")
    public List<String> requestFood() throws Exception {
        return cat.getFood();
    }

    @Step("Запросить рацион кошки и ожидать исключение")
    public Exception requestFoodExpectingException() {
        return assertThrows(Exception.class, cat::getFood);
    }
}
