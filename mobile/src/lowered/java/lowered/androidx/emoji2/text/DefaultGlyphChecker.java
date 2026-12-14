package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.DefaultGlyphChecker */
public final class DefaultGlyphChecker {
    public static final int PAINT_TEXT_SIZE = 10;
    /** Ljava/lang/ThreadLocal; */
    public static Object sStringBuilder;
    /** Landroid/text/TextPaint; */
    public Object mTextPaint;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.emoji2.text.DefaultGlyphChecker.sStringBuilder = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.text.TextPaint.$allocate();
        ((api.android.text.TextPaint) o0).$init();
        ((api.androidx.emoji2.text.DefaultGlyphChecker) self).mTextPaint = o0;
        i1 = 0x41200000;
        ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(i1));
        return;
    }

    /** getStringBuilder()Ljava/lang/StringBuilder; */
    public static Object getStringBuilder() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.DefaultGlyphChecker.sStringBuilder;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.StringBuilder.class);
                    return o0;
            }
        }
    }

    /** hasGlyph(Ljava/lang/CharSequence;III)Z */
    public static int hasGlyph(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = api.androidx.emoji2.text.DefaultGlyphChecker.getStringBuilder();
                    i0 = 0;
                    o0 = null;
                    ((api.java.lang.StringBuilder) oA4).setLength(i0);
                case 1:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    ((api.java.lang.StringBuilder) oA4).append$3(i0);
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.emoji2.text.DefaultGlyphChecker) self).mTextPaint;
                    oA2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    iA1 = api.androidx.core.graphics.PaintCompat.hasGlyph(arg1, oA2);
                    return iA1;
            }
        }
    }
}
