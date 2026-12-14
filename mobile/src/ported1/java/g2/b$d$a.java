package g2;
import e.l;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public b$d$a(String text) {
        super(1);
        this.e = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        String text = this.e;
        if (text == null) {
            int value = l.Ks;
            String text2 = context.getString(value);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
