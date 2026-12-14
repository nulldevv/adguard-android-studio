package o2;
import e.l;

/** LowLevelSettingsCatalog.kt */
public final class a0$w1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;

    public a0$w1(android.content.Context context) {
        super(1);
        this.e = context;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        android.content.Context context2 = this.e;
        int value = l.Qp;
        Object[] array = new Object[0];
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 0);
            String text = context2.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text, 63);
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
