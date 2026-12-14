package V1;

/** BasePaywallFragment.kt */
public final class e$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V1.e e;
    public final android.widget.Button i;
    public final android.widget.Button j;
    public final android.widget.Button k;
    public final android.view.View l;

    public e$n(V1.e item, android.widget.Button button, android.widget.Button button2, android.widget.Button button3, android.view.View view) {
        super(1);
        this.e = item;
        this.i = button;
        this.j = button2;
        this.k = button3;
        this.l = view;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        V1.e item = this.e;
        android.widget.Button button = this.i;
        android.widget.Button button2 = this.j;
        android.widget.Button button3 = this.k;
        android.view.View view = this.l;
        item.A(button, button2, button3, view);
    }
}
