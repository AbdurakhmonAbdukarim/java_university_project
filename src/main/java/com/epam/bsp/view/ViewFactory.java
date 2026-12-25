package com.epam.bsp.view;

/**
 * Single-initialization singleton factory for {@link View}.
 */
public final class ViewFactory {
    private static final ViewFactory INSTANCE = new ViewFactory();
    private View view;

    private ViewFactory() {
    }

    public static ViewFactory getInstance() {
        return INSTANCE;
    }

    public synchronized void init(View view) {
        if (this.view != null) {
            throw new IllegalStateException("ViewFactory has already been initialized");
        }
        if (view == null) {
            throw new IllegalArgumentException("View must not be null");
        }
        this.view = view;
    }

    public View getView() {
        if (view == null) {
            throw new IllegalStateException("ViewFactory has not been initialized");
        }
        return view;
    }
}
