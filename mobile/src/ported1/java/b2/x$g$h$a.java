package b2;
import e.l;
import N2.b;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public x$g$h$a(b item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.jm;
        b item = this.e;
        String text = item.K();
        Object[] array = new Object[] {text};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text2 = context.getString(value, array2);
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
