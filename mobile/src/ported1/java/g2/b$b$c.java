package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public b$b$c(String text) {
        super(1);
        this.e = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        String text = this.e;
        if (text == null) {
            return "";
        }
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
