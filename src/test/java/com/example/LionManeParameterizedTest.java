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

@ExtendWith(MockitoExtension.class)
@Epic("Животные")
@Feature("Лев (Lion)")
@Story("Грива")
@Tag("unit")
public class LionManeParameterizedTest {

    @Mock
    private Feline feline;

    @ParameterizedTest(name = "пол «{0}» → грива {1}")
    @MethodSource("testData")
    @DisplayName("Грива льва зависит от пола:")
    @Severity(SeverityLevel.NORMAL)
    @Description("Самец льва имеет гриву, самка — не имеет; результат проверяется через doesHaveMane().")
    void constructorSetsManeAccordingToSex(
            @Param("Пол льва") String sex,
            @Param("Наличие гривы") boolean expectedHasMane) throws Exception {
        Lion lion = createLion(sex);

        boolean actualHasMane = hasMane(lion);

        assertEquals(expectedHasMane, actualHasMane,
                "Наличие гривы должно зависеть от пола льва");
    }

    static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Самец", true),
                Arguments.of("Самка", false)
        );
    }

    @Step("Создать льва с полом «{0}»")
    public Lion createLion(String sex) throws Exception {
        return new Lion(sex, feline);
    }

    @Step("Проверить наличие гривы у льва")
    public boolean hasMane(Lion lion) {
        return lion.doesHaveMane();
    }
}
