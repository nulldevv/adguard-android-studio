package C1;
import e.f;

/** RoutingActivity.kt */
public final class g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C1.g$a e;

    static {
        C1.g$a item = new C1.g$a();
        e = item;
    }

    public g$a() {
        super(1);
    }

    public final Integer a(android.app.Activity it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = f.a;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.app.Activity activity = (android.app.Activity) object;
        Integer integer = this.a(activity);
        return integer;
    }
}
