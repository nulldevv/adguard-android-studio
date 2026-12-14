package androidx.constraintlayout.helper.widget;

/** Carousel.java */
public interface Carousel$Adapter {
    int count();

    void onNewItem(int value);

    void populate(android.view.View view, int value);
}
