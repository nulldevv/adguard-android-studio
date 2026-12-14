package u4;

/** BottomSelectionIndicatorListener.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final u4.b e;

    public b$a(u4.b item) {
        super(0);
        this.e = item;
    }

    public final Integer a() {
        u4.b item = this.e;
        android.view.ViewGroup viewGroup = u4.b.a(item);
        int value = viewGroup.getChildCount();
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
