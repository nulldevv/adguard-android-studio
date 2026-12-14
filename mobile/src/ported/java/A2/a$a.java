package A2;

/** TransitiveWarningBundle.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public a$a(t7.a item) {
        super(1);
        this.e = item;
    }

    public final void a(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        t7.a item = this.e;
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
