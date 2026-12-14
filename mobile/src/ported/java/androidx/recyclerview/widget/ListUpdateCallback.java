package androidx.recyclerview.widget;

/** ListUpdateCallback.java */
public interface ListUpdateCallback {
    void onChanged(int value, int value2, Object object);

    void onInserted(int value, int value2);

    void onMoved(int value, int value2);

    void onRemoved(int value, int value2);
}
