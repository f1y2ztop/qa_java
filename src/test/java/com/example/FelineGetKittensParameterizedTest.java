package com.example;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Param;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Животные")
@Feature("Кошачьи (Feline)")
@Story("Потомство")
@Tag("unit")
public class FelineGetKittensParameterizedTest {

    private Feline feline;

    @BeforeEach
    public void setUp() {
        feline = new Feline();
    }

    @ParameterizedTest(name = "запрошено {0}, ожидается {1}")
    @MethodSource("testData")
    @DisplayName("getKittens(int) возвращает запрошенное количество котят:")
    @Severity(SeverityLevel.NORMAL)
    @Description("getKittens(int) возвращает переданное количество котят; параметризация покрывает ноль и положительные значения.")
    void getKittensReturnsRequestedCount(
            @Param("Запрошенное количество котят") int requestedKittens,
            @Param("Ожидаемое количество котят") int expectedKittens) {
        int actualKittens = requestKittens(requestedKittens);

        assertEquals(expectedKittens, actualKittens,
                "getKittens(int) должен вернуть переданное количество котят");
    }

    static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(0, 0),
                Arguments.of(1, 1),
                Arguments.of(5, 5),
                Arguments.of(10, 10),
                Arguments.of(100, 100)
        );
    }

    @Step("Запросить у Feline количество котят: {0}")
    public int requestKittens(int kittensCount) {
        return feline.getKittens(kittensCount);
    }
}
