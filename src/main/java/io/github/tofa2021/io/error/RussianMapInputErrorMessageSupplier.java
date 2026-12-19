package io.github.tofa2021.io.error;

import java.util.Map;

public final class RussianMapInputErrorMessageSupplier extends MapInputErrorMessageSupplier {
    public RussianMapInputErrorMessageSupplier() {
        super(Map.of(
                InputError.BLANK, "Ввод не может быть непустым",
                InputError.WRONG_DATE_TIME_PATTERN, "Неправильный формат для даты и времени",
                InputError.WRONG_DATE_PATTERN, "Неправильный формат для даты",
                InputError.EMPTY_LIST, "Список пуст",
                InputError.NOT_A_NUMBER, "Ввод должен быть числом",
                InputError.NOT_IN_RANGE, "Число не входит в разрешенный диапазон"
        ));
    }
}
