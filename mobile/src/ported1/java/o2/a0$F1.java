package o2;
import e.l;

/** LowLevelSettingsCatalog.kt */
public final class a0$F1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final String i;

    public a0$F1(android.content.Context context, String text) {
        super(1);
        this.e = context;
        this.i = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        android.content.Context context2 = this.e;
        int value = l.Jp;
        String text = this.i;
        Object[] array = new Object[] {text, "configureRouting"};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 2);
            String text2 = context2.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            if (spanned != null) {
                return spanned;
            }
            return "";
        }
        if (0 != 0) {
            return null;
        }
        return "";
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
