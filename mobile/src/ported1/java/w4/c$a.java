package w4;

/** ChartPackager.kt */
public final class c$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.view.ViewGroup e;

    public c$a(android.view.ViewGroup viewGroup) {
        super(0);
        this.e = viewGroup;
    }

    public final Integer a() {
        android.view.ViewGroup viewGroup = this.e;
        int value = ((android.view.View) viewGroup).getScrollY();
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
