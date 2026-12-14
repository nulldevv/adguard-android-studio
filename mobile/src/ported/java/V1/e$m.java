package V1;

/** BasePaywallFragment.kt */
public final class e$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final android.widget.Button i;
    public final android.widget.Button j;
    public final android.widget.Button k;
    public final V1.e l;

    public e$m(android.view.View view, android.widget.Button button, android.widget.Button button2, android.widget.Button button3, V1.e item) {
        super(1);
        this.e = view;
        this.i = button;
        this.j = button2;
        this.k = button3;
        this.l = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        h5.a item = h5.a.a;
        android.view.View view = this.e;
        android.view.View[] array = new android.view.View[] {view};
        android.widget.Button button = this.i;
        android.widget.Button button2 = this.j;
        android.widget.Button button3 = this.k;
        android.view.View[] array2 = new android.view.View[3];
        array2[0] = button;
        array2[1] = button2;
        array2[2] = button3;
        V1.e item2 = this.l;
        V1.e$m$a item3 = new V1.e$m$a(item2, button, button2, button3);
        item.o(array, true, array2, true, (t7.a) item3);
    }
}
