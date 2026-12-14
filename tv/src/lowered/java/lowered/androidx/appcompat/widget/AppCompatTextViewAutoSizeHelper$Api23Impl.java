package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Api23Impl */
public final class AppCompatTextViewAutoSizeHelper$Api23Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createStaticLayoutForMeasuring(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;IILandroid/widget/TextView;Landroid/text/TextPaint;Landroidx/appcompat/widget/AppCompatTextViewAutoSizeHelper$Impl;)Landroid/text/StaticLayout; */
    public static Object createStaticLayoutForMeasuring(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    arg1 = api.android.text.StaticLayout$Builder.obtain(arg1, i1, i0, arg6, arg3);
                    arg2 = ((api.android.text.StaticLayout$Builder) arg1).setAlignment(arg2);
                    arg3 = Float.floatToRawIntBits(((api.android.widget.TextView) arg5).getLineSpacingExtra());
                    iA5 = Float.floatToRawIntBits(((api.android.widget.TextView) arg5).getLineSpacingMultiplier());
                    arg2 = ((api.android.text.StaticLayout$Builder) arg2).setLineSpacing(Float.intBitsToFloat(arg3), Float.intBitsToFloat(iA5));
                    arg3 = ((api.android.widget.TextView) arg5).getIncludeFontPadding();
                    arg2 = ((api.android.text.StaticLayout$Builder) arg2).setIncludePad(arg3);
                    arg3 = ((api.android.widget.TextView) arg5).getBreakStrategy();
                    arg2 = ((api.android.text.StaticLayout$Builder) arg2).setBreakStrategy(arg3);
                    arg3 = ((api.android.widget.TextView) arg5).getHyphenationFrequency();
                    arg2 = ((api.android.text.StaticLayout$Builder) arg2).setHyphenationFrequency(arg3);
                    arg3 = -1;
                    if (arg4 != arg3) { block = 2; continue; }
                case 1:
                    arg4 = 0x7fffffff;
                case 2:
                    ((api.android.text.StaticLayout$Builder) arg2).setMaxLines(arg4);
                case 3:
                    try {
                        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl) arg7).computeAndSetTextDirection(arg1, arg5);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = "ACTVAutoSizeHelper";
                    oA2 = "Failed to obtain TextDirectionHeuristic, auto size may be incorrect";
                    api.io.sentry.android.core.w0.f(arg2, oA2);
                case 6:
                    arg1 = ((api.android.text.StaticLayout$Builder) arg1).build();
                    return arg1;
            }
        }
    }
}
