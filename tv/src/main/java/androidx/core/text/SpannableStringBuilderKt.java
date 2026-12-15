package androidx.core.text;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;
import kotlin.jvm.functions.Function1;

/** SpannableStringBuilder.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a$\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a<\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\n\u0010\u000b\u001a0\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\n\u0010\r\u001a(\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0010\u0010\u000f\u001a(\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0011\u0010\u000f\u001a2\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0013\u0010\u0014\u001a2\u0010\u0015\u001a\u00020\u0001*\u00020\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0015\u0010\u0014\u001a(\u0010\u0016\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0016\u0010\u000f\u001a0\u0010\u0019\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\u001a\u001a(\u0010\u001b\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u001b\u0010\u000f\u001a(\u0010\u001c\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\b\u00a2\u0006\u0004\b\u001c\u0010\u000f\u00a8\u0006\u001d"},
    d2 = {"Lkotlin/Function1;", "Landroid/text/SpannableStringBuilder;", "Lm6/E;", "builderAction", "Landroid/text/SpannedString;", "buildSpannedString", "(Lkotlin/jvm/functions/Function1;)Landroid/text/SpannedString;", "", "", "spans", "inSpans", "(Landroid/text/SpannableStringBuilder;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "span", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "bold", "(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "italic", "underline", "", "color", "(Landroid/text/SpannableStringBuilder;ILkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "backgroundColor", "strikeThrough", "", "proportion", "scale", "(Landroid/text/SpannableStringBuilder;FLkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "superscript", "subscript", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class SpannableStringBuilderKt {
    private SpannableStringBuilderKt() {}

    public static final SpannableStringBuilder backgroundColor(SpannableStringBuilder spannableStringBuilder, int number, Function1 action) {
        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(number);
        number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(backgroundColorSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder bold(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        StyleSpan styleSpan = new StyleSpan(1);
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannedString buildSpannedString(Function1 builderAction) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        builderAction.invoke(spannableStringBuilder);
        return new SpannedString(spannableStringBuilder);
    }

    public static final SpannableStringBuilder color(SpannableStringBuilder spannableStringBuilder, int number, Function1 action) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(number);
        number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(foregroundColorSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder inSpans(SpannableStringBuilder spannableStringBuilder, Object value, Function1 action) {
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(value, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder inSpans(SpannableStringBuilder spannableStringBuilder, Object[] items, Function1 action) {
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        int number2 = items.length;

        for (int index = 0; index < number2; index++) {
            spannableStringBuilder.setSpan(items[index], number, spannableStringBuilder.length(), 17);
        }

        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder italic(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        StyleSpan styleSpan = new StyleSpan(2);
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder scale(SpannableStringBuilder spannableStringBuilder, float amount, Function1 action) {
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(amount);
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(relativeSizeSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder strikeThrough(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(strikethroughSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder subscript(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        SubscriptSpan subscriptSpan = new SubscriptSpan();
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(subscriptSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder superscript(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        SuperscriptSpan superscriptSpan = new SuperscriptSpan();
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(superscriptSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder underline(SpannableStringBuilder spannableStringBuilder, Function1 action) {
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int number = spannableStringBuilder.length();
        action.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(underlineSpan, number, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }
}
