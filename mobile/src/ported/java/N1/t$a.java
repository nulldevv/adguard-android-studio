package N1;
import e.g;

/** RoutingActivity.kt */
public final class t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N1.t$a e;

    static {
        N1.t$a item = new N1.t$a();
        e = item;
    }

    public t$a() {
        super(1);
    }

    public final Integer a(android.app.Activity it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = g.h;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.app.Activity activity = (android.app.Activity) object;
        Integer integer = this.a(activity);
        return integer;
    }
}
