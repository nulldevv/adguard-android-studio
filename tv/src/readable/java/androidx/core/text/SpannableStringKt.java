package androidx.core.text;

import H6.h;
import android.text.Spannable;
import android.text.SpannableString;

/** SpannableString.kt */
@kotlin.Metadata(
    d1 = {"\u0000,\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\f\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0086\n\u00a2\u0006\u0004\b\f\u0010\r\u001a$\u0010\f\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086\n\u00a2\u0006\u0004\b\f\u0010\u0010\u00a8\u0006\u0011"},
    d2 = {"", "Landroid/text/Spannable;", "toSpannable", "(Ljava/lang/CharSequence;)Landroid/text/Spannable;", "Lm6/E;", "clearSpans", "(Landroid/text/Spannable;)V", "", "start", "end", "", "span", "set", "(Landroid/text/Spannable;IILjava/lang/Object;)V", "LH6/h;", "range", "(Landroid/text/Spannable;LH6/h;Ljava/lang/Object;)V", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class SpannableStringKt {
    private SpannableStringKt() {}

    public static final void clearSpans(Spannable spannable) {
        int number = spannable.length();
        int number2 = 0;
        Object[] spans = spannable.getSpans(0, number, Object.class);

        for (int index = spans.length; number2 < index; number2++) {
            spannable.removeSpan(spans[number2]);
        }
    }

    public static final void set(Spannable spannable, int number, int number2, Object value) {
        spannable.setSpan(value, number, number2, 17);
    }

    public static final void set(Spannable spannable, h value, Object value2) {
        spannable.setSpan(value2, value.k(), value.j(), 17);
    }

    public static final Spannable toSpannable(CharSequence charSequence) {
        return SpannableString.valueOf(charSequence);
    }
}
