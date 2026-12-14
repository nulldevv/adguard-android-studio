package f2;
import e.l;

/** BrowserHomeFragment.kt */
public final class f$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final f2.f$j$a e;

    static {
        f2.f$j$a item = new f2.f$j$a();
        e = item;
    }

    public f$j$a() {
        super(1);
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.gA;
        Object[] array = new Object[0];
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 0);
            String text = context.getString(value, array2);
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
