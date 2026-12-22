package com.example;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Param;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
@Epic("Животные")
@Feature("Лев (Lion)")
@Story("Валидация пола")
@Tag("unit")
public class LionInvalidSexParameterizedTest {

    private static final String EXPECTED_MESSAGE =
            "Используйте допустимые значения пола животного - самей или самка";

    @Mock
    private Feline feline;

    @ParameterizedTest(name = "пол = [{0}]")
    @MethodSource("testData")
    @DisplayName("Конструктор Lion отклоняет недопустимый пол:")
    @Severity(SeverityLevel.NORMAL)
    @Description("Конструктор Lion выбрасывает Exception для значений, отличных от «Самец» и «Самка»: неизвестного значения, пустой строки, другого регистра и null.")
    void constructorRejectsInvalidSex(@Param("Пол льва") String invalidSex) {
        Exception actualException = createLionExpectingException(invalidSex);

        assertEquals(EXPECTED_MESSAGE, actualException.getMessage(),
                "Сообщение должно объяснять, какие значения пола допустимы");
    }

    static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Неизвестный"),
                Arguments.of(""),
                Arguments.of("самец"),
                Arguments.of((Object) null)
        );
    }

    @Step("Создать льва с недопустимым полом «{0}» и ожидать исключение")
    public Exception createLionExpectingException(String sex) {
        return assertThrows(Exception.class, () -> new Lion(sex, feline));
    }
}
