package V1;

/** BasePaywallFragment.kt */
public final class e$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.Button e;
    public final android.widget.Button i;
    public final android.widget.Button j;
    public final android.view.View k;

    public e$i(android.widget.Button button, android.widget.Button button2, android.widget.Button button3, android.view.View view) {
        super(1);
        this.e = button;
        this.i = button2;
        this.j = button3;
        this.k = view;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        h5.a item = h5.a.a;
        android.widget.Button button = this.e;
        android.widget.Button button2 = this.i;
        android.widget.Button button3 = this.j;
        android.view.View[] array = new android.view.View[3];
        array[0] = button;
        array[1] = button2;
        array[2] = button3;
        h5.a.l(item, array, true, 0L, (t7.a) null, 8, (Object) null);
        android.view.View view = this.k;
        android.view.View[] array2 = new android.view.View[] {view};
        item.f(array2, true, 0L);
    }
}
