package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.Layout.Alignment;
import android.text.StaticLayout.Builder;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl;
import io.sentry.android.core.w0;

/** AppCompatTextViewAutoSizeHelper.java */
final class AppCompatTextViewAutoSizeHelper$Api23Impl {
    private AppCompatTextViewAutoSizeHelper$Api23Impl() {
    }

    public static StaticLayout createStaticLayoutForMeasuring(CharSequence charSequence, Alignment alignment, int number, int number2, TextView textView, TextPaint textPaint, AppCompatTextViewAutoSizeHelper$Impl impl) {
        Builder builder = Builder.obtain(charSequence, 0, charSequence.length(), textPaint, number);
        Builder builder2 = builder.setAlignment(alignment)
            .setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier())
            .setIncludePad(textView.getIncludeFontPadding())
            .setBreakStrategy(textView.getBreakStrategy())
            .setHyphenationFrequency(textView.getHyphenationFrequency());
        number = number2;
        if (number2 == -1) {
            number = Integer.MAX_VALUE;
        }

        builder2.setMaxLines(number);

        try {
            impl.computeAndSetTextDirection(builder, textView);
        } catch (ClassCastException classCastException) {
            w0.f("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }

        return builder.build();
    }
}
