package V1;

/** BasePaywallFragment.kt */
public final class e$j$a extends kotlin.jvm.internal.r implements t7.a {
    public final V1.e e;
    public final android.widget.Button i;
    public final android.widget.Button j;
    public final android.widget.Button k;

    public e$j$a(V1.e item, android.widget.Button button, android.widget.Button button2, android.widget.Button button3) {
        super(0);
        this.e = item;
        this.i = button;
        this.j = button2;
        this.k = button3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V1.e item = this.e;
        android.widget.Button button = this.i;
        int value = item.w();
        item.J(button, value);
        V1.e item2 = this.e;
        android.widget.Button button2 = this.j;
        android.content.Context context = ((androidx.fragment.app.Fragment) item2).getContext();
        if (context != null) {
            CharSequence charSequence = V1.e.m(item2, context);
            item2.H(button2, charSequence);
            V1.e item3 = this.e;
            android.widget.Button button3 = this.k;
            item3.E(button3);
            return;
        }
    }
}
