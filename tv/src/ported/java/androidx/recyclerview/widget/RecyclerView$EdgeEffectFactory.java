package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$EdgeEffectFactory {
    public static final int DIRECTION_BOTTOM = 3;
    public static final int DIRECTION_LEFT = 0;
    public static final int DIRECTION_RIGHT = 2;
    public static final int DIRECTION_TOP = 1;

    public RecyclerView$EdgeEffectFactory() {}

    public android.widget.EdgeEffect createEdgeEffect(androidx.recyclerview.widget.RecyclerView recyclerView, int value) {
        android.content.Context context = ((android.view.View) recyclerView).getContext();
        return new android.widget.EdgeEffect(context);
    }
}
