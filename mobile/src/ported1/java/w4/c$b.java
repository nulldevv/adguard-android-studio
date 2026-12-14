package w4;

/** ChartPackager.kt */
public final class c$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.view.ViewGroup e;

    public c$b(android.view.ViewGroup viewGroup) {
        super(0);
        this.e = viewGroup;
    }

    public final Float a() {
        android.view.ViewGroup viewGroup = this.e;
        float value = ((android.view.View) viewGroup).getX();
        return Float.valueOf(value);
    }

    public Object invoke() {
        Float item = this.a();
        return item;
    }
}
