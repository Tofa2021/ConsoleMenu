package io.github.tofa2021.core.render.label;

import java.util.Map;

public final class EnglishMapLabelSupplier extends MapLabelSupplier {
    public EnglishMapLabelSupplier() {
        super(Map.of(
                LabelType.EXIT, "Exit",
                LabelType.BACK, "Back"
        ));
    }
}
