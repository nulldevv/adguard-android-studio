package o2;

/** LowLevelSettingActions.kt */
public final class O$u$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;

    public O$u$c$a(android.app.Activity activity, int value) {
        super(1);
        this.e = activity;
        this.i = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.app.Activity activity = this.e;
        int value = this.i;
        o2.O$u$c$a$a item2 = new o2.O$u$c$a$a(activity, value);
        item.q((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
