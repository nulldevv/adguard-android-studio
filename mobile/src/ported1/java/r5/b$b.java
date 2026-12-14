package r5;

/** ProgressWrapper.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;

    public b$b(android.view.View view) {
        super(1);
        this.e = view;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.view.View view = this.e;
        view.setVisibility(4);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
