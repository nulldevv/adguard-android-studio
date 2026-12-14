package o2;

/** LowLevelSettingActions.kt */
public final class O$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public O$t$a(int value) {
        super(1);
        this.e = value;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = this.e;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
