package V1;

/** BasePaywallFragment.kt */
public final class e$m$a extends kotlin.jvm.internal.r implements t7.a {
    public final V1.e e;
    public final android.widget.Button i;
    public final android.widget.Button j;
    public final android.widget.Button k;

    public e$m$a(V1.e item, android.widget.Button button, android.widget.Button button2, android.widget.Button button3) {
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
        android.widget.Button button2 = this.j;
        W4.r.b((android.view.View) button2, false, 1, (Object) null);
        V1.e item2 = this.e;
        android.widget.Button button3 = this.k;
        item2.E(button3);
    }
}
