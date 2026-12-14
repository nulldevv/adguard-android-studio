package f2;
import g.j;
import H0.a;

/** TabFragment.kt */
public final class L$z$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;

    public L$z$b$a(a item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        a item = this.e;
        android.text.SpannableStringBuilder spannableStringBuilder = j.d(context, item);
        android.text.Layout.Alignment alignment = android.text.Layout.Alignment.ALIGN_NORMAL;
        android.text.style.AlignmentSpan.Standard standard = new android.text.style.AlignmentSpan.Standard(alignment);
        int value = spannableStringBuilder.length();
        spannableStringBuilder.setSpan((Object) standard, 0, value, 33);
        return spannableStringBuilder;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
