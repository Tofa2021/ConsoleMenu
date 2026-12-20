package io.github.tofa2021.core.render.label;

import java.util.Map;

public final class RussianMapLabelSupplier extends MapLabelSupplier {
    public RussianMapLabelSupplier() {
        super(Map.of(
                LabelType.EXIT, "Выход",
                LabelType.BACK, "Назад"
        ));
    }
}
