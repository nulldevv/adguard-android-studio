package Z4;

/** BottomNavigationFragmentActivity.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public d$a(int value) {
        super(1);
        this.e = value;
    }

    public final Integer a(android.app.Activity it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.app.Activity activity = (android.app.Activity) object;
        Integer integer = this.a(activity);
        return integer;
    }
}
