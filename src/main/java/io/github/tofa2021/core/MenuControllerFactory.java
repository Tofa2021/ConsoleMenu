package io.github.tofa2021.core;

import io.github.tofa2021.core.node.Node;
import io.github.tofa2021.core.node.NodeRouteService;
import io.github.tofa2021.core.render.MenuLayout;
import io.github.tofa2021.core.render.RenderService;
import io.github.tofa2021.core.render.label.EnglishMapLabelSupplier;
import io.github.tofa2021.core.render.label.LabelSupplier;
import io.github.tofa2021.core.render.label.RussianMapLabelSupplier;
import io.github.tofa2021.io.*;
import io.github.tofa2021.io.error.EnglishMapInputErrorMessageSupplier;
import io.github.tofa2021.io.error.InputErrorMessageSupplier;
import io.github.tofa2021.io.error.RussianMapInputErrorMessageSupplier;

/**
 * Create MenuController with variant configs.
 */
public final class MenuControllerFactory {
    public MenuController create(InputService inputService, OutputService outputService, Node root, LabelSupplier labelSupplier) {
        MenuLayout menuLayout = new MenuLayout();
        NodeRouteService nodeRouteService = new NodeRouteService(root);
        RenderService renderService = new RenderService(outputService, menuLayout, labelSupplier);

        return new MenuController(inputService, nodeRouteService, renderService, menuLayout);
    }

    public MenuController createSystemIn(Node root, InputErrorMessageSupplier errorMessageSupplier, LabelSupplier labelSupplier) {
        OutputManager outputManager = new SystemOutOutputManager();
        OutputService outputService = new OutputService(outputManager);

        InputManager inputManager = new SystemInInputManager();
        InputService inputService = new InputService(inputManager, outputManager, errorMessageSupplier);

        return create(inputService, outputService, root, labelSupplier);
    }

    public MenuController createSystemInEnglish(Node root) {
        return createSystemIn(root, new EnglishMapInputErrorMessageSupplier(), new EnglishMapLabelSupplier());
    }

    public MenuController createSystemInRussian(Node root) {
        return createSystemIn(root, new RussianMapInputErrorMessageSupplier(), new RussianMapLabelSupplier());
    }
}
