package z3;

/** DialogViewExtensions.kt */
public final class h$a extends kotlin.jvm.internal.r implements B6.a {
    public final android.view.ViewGroup e;
    public final int i;

    public h$a(android.view.ViewGroup viewGroup, int value) {
        super(0);
        this.e = viewGroup;
        this.i = value;
    }

    public final android.widget.TextView a() {
        android.view.ViewGroup viewGroup = this.e;
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        int value = this.i;
        return new android.widget.TextView(context, (android.util.AttributeSet) null, 0, value);
    }

    public Object invoke() {
        android.widget.TextView textView = this.a();
        return textView;
    }
}
