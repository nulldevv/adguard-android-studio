package o2;

/** SettingText.kt */
public final class F0$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;

    public F0$i(android.content.Context context) {
        super(1);
        this.e = context;
    }

    public final CharSequence a(o2.F0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.content.Context context = this.e;
        return it.c(context);
    }

    public Object invoke(Object object) {
        o2.F0 item = (o2.F0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
