package io.github.tofa2021.core.render.label;

import java.util.Map;

public abstract class MapLabelSupplier implements LabelSupplier {
    private final Map<LabelType, String> labels;

    public MapLabelSupplier(Map<LabelType, String> labels) {
        this.labels = Map.copyOf(labels);
    }

    @Override
    public String get(LabelType type) {
        String label = labels.get(type);
        if (label == null) {
            throw new IllegalStateException("Missing label for " + type);
        }
        return label;
    }
}
