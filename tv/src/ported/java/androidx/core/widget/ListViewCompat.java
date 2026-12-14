package androidx.core.widget;

/** ListViewCompat.java */
public final class ListViewCompat {
    private ListViewCompat() {}

    public static boolean canScrollList(android.widget.ListView listView, int value) {
        return ((android.widget.AbsListView) listView).canScrollList(value);
    }

    public static void scrollListBy(android.widget.ListView listView, int value) {
        ((android.widget.AbsListView) listView).scrollListBy(value);
    }
}
