package Z4;

/** DefaultNavigationFragmentActivity.kt */
public final class e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public e$a(int value) {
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
