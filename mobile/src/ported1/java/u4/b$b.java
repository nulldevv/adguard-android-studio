package u4;

/** BottomSelectionIndicatorListener.kt */
public final class b$b extends kotlin.jvm.internal.r implements t7.a {
    public final u4.b e;

    public b$b(u4.b item) {
        super(0);
        this.e = item;
    }

    public final Float a() {
        u4.b item = this.e;
        android.view.ViewGroup viewGroup = u4.b.a(item);
        float value = ((android.view.View) viewGroup).getX();
        return Float.valueOf(value);
    }

    public Object invoke() {
        Float item = this.a();
        return item;
    }
}
