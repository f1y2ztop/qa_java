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
@Feature("Лев (Lion)")
@Tag("unit")
public class LionTest {

    @Mock
    private Feline feline;

    private Lion lion;

    @BeforeEach
    public void setUp() throws Exception {
        lion = new Lion("Самец", feline);
    }

    @Test
    @Story("Потомство")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("getKittens возвращает количество котят, которое вернул Feline")
    @Description("Lion.getKittens вызывает Feline.getKittens() и возвращает полученное значение.")
    public void getKittensReturnsValueFromFeline() {
        when(feline.getKittens()).thenReturn(3);

        int actualKittens = requestKittens();

        assertEquals(3, actualKittens,
                "Количество котят льва должно совпадать со значением Feline");
        verify(feline).getKittens();
    }

    @Test
    @Story("Питание")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("getFood возвращает рацион, полученный от Feline")
    @Description("Lion.getFood делегирует получение рациона объекту Feline и возвращает его результат без изменений.")
    public void getFoodReturnsFelineDiet() throws Exception {
        List<String> expectedDiet = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedDiet);

        List<String> actualDiet = requestFood();

        assertEquals(expectedDiet, actualDiet,
                "Лев должен получать рацион хищника от Feline");
        verify(feline).eatMeat();
    }

    @Test
    @Story("Питание")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("getFood пробрасывает исключение Feline")
    @Description("Если Feline.eatMeat завершился исключением, Lion.getFood должен пробросить то же исключение.")
    public void getFoodPropagatesFelineException() throws Exception {
        Exception foodError = new Exception("Feline: ошибка получения рациона");
        when(feline.eatMeat()).thenThrow(foodError);

        Exception actualException = requestFoodExpectingException();

        assertSame(foodError, actualException,
                "Исключение Feline должно пробрасываться без подмены");
        verify(feline).eatMeat();
    }

    @Step("Запросить у льва количество котят")
    public int requestKittens() {
        return lion.getKittens();
    }

    @Step("Запросить у льва рацион")
    public List<String> requestFood() throws Exception {
        return lion.getFood();
    }

    @Step("Запросить рацион льва и ожидать исключение")
    public Exception requestFoodExpectingException() {
        return assertThrows(Exception.class, lion::getFood);
    }
}
