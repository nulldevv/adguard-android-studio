package o2;
import e.l;

/** LowLevelSettingsCatalog.kt */
public final class a0$E1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;

    public a0$E1(android.content.Context context) {
        super(1);
        this.e = context;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        android.content.Context context2 = this.e;
        int value = l.Hp;
        String text = context2.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
