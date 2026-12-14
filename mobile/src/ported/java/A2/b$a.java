package A2;

/** TransitiveWarningHandler.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A2.b e;
    public final A2.a i;

    public b$a(A2.b item, A2.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A2.b item = this.e;
        item.b();
        A2.a item2 = this.i;
        kotlin.jvm.functions.Function1 function1 = item2.f();
        function1.invoke((Object) it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
