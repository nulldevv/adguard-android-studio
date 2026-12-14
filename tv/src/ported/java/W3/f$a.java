package W3;

/** NavigationFragmentActivity.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public f$a(int value) {
        super(1);
        this.e = value;
    }

    public final Integer a(android.app.Activity it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = this.e;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.app.Activity activity = (android.app.Activity) object;
        Integer integer = this.a(activity);
        return integer;
    }
}
