package lowered.androidx.core.text;

/** androidx.core.text.BidiFormatter */
public final class BidiFormatter {
    public static final int DEFAULT_FLAGS = 2;
    /** Landroidx/core/text/BidiFormatter; */
    public static Object DEFAULT_LTR_INSTANCE;
    /** Landroidx/core/text/BidiFormatter; */
    public static Object DEFAULT_RTL_INSTANCE;
    /** Landroidx/core/text/TextDirectionHeuristicCompat; */
    public static Object DEFAULT_TEXT_DIRECTION_HEURISTIC;
    public static final int DIR_LTR = -1;
    public static final int DIR_RTL = 1;
    public static final int DIR_UNKNOWN = 0;
    public static final String EMPTY_STRING = "";
    public static final int FLAG_STEREO_RESET = 2;
    public static final char LRE = 8234;
    public static final char LRM = 8206;
    public static String LRM_STRING;
    public static final char PDF = 8236;
    public static final char RLE = 8235;
    public static final char RLM = 8207;
    public static String RLM_STRING;
    /** Landroidx/core/text/TextDirectionHeuristicCompat; */
    public Object mDefaultTextDirectionHeuristicCompat;
    public int mFlags;
    public boolean mIsRtlContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        api.androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC = o0;
        i1 = 8206;
        o1 = api.java.lang.Character.$toString(i1);
        api.androidx.core.text.BidiFormatter.LRM_STRING = o1;
        i1 = 8207;
        o1 = api.java.lang.Character.$toString(i1);
        api.androidx.core.text.BidiFormatter.RLM_STRING = o1;
        o1 = api.androidx.core.text.BidiFormatter.$allocate();
        i2 = 0;
        o2 = null;
        i3 = 2;
        ((api.androidx.core.text.BidiFormatter) o1).$init(i2, i3, o0);
        api.androidx.core.text.BidiFormatter.DEFAULT_LTR_INSTANCE = o1;
        o1 = api.androidx.core.text.BidiFormatter.$allocate();
        i2 = 1;
        ((api.androidx.core.text.BidiFormatter) o1).$init(i2, i3, o0);
        api.androidx.core.text.BidiFormatter.DEFAULT_RTL_INSTANCE = o1;
        return;
    }

    /** <init>(ZILandroidx/core/text/TextDirectionHeuristicCompat;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext = arg1;
        ((api.androidx.core.text.BidiFormatter) self).mFlags = arg2;
        ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat = arg3;
        return;
    }

    /** getEntryDir(Ljava/lang/CharSequence;)I */
    public static int getEntryDir(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) o0).$init(arg1, i1);
        iA0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) o0).getEntryDir();
        return iA0;
    }

    /** getExitDir(Ljava/lang/CharSequence;)I */
    public static int getExitDir(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) o0).$init(arg1, i1);
        iA0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) o0).getExitDir();
        return iA0;
    }

    /** getInstance()Landroidx/core/text/BidiFormatter; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.text.BidiFormatter$Builder.$allocate();
        ((api.androidx.core.text.BidiFormatter$Builder) o0).$init();
        o0 = ((api.androidx.core.text.BidiFormatter$Builder) o0).build();
        return o0;
    }

    /** getInstance(Ljava/util/Locale;)Landroidx/core/text/BidiFormatter; */
    public static Object getInstance$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.text.BidiFormatter$Builder.$allocate();
        ((api.androidx.core.text.BidiFormatter$Builder) o0).$init(arg1);
        arg1 = ((api.androidx.core.text.BidiFormatter$Builder) o0).build();
        return arg1;
    }

    /** getInstance(Z)Landroidx/core/text/BidiFormatter; */
    public static Object getInstance$3(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.core.text.BidiFormatter$Builder.$allocate();
        ((api.androidx.core.text.BidiFormatter$Builder) o0).$init(arg1);
        oA0 = ((api.androidx.core.text.BidiFormatter$Builder) o0).build();
        return oA0;
    }

    /** isRtlLocale(Ljava/util/Locale;)Z */
    public static int isRtlLocale(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(arg1);
                    i0 = 1;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** markAfter(Ljava/lang/CharSequence;Landroidx/core/text/TextDirectionHeuristicCompat;)Ljava/lang/String; */
    public static Object markAfter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    iA2 = ((api.androidx.core.text.TextDirectionHeuristicCompat) arg2).isRtl(arg1, i1, i0);
                    i0 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    i0 = api.androidx.core.text.BidiFormatter.getExitDir(arg1);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.text.BidiFormatter.LRM_STRING;
                    return arg1;
                case 4:
                    i0 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.androidx.core.text.BidiFormatter.getExitDir(arg1);
                    iA2 = -1;
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.core.text.BidiFormatter.RLM_STRING;
                    return arg1;
                case 8:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** markBefore(Ljava/lang/CharSequence;Landroidx/core/text/TextDirectionHeuristicCompat;)Ljava/lang/String; */
    public static Object markBefore(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    iA2 = ((api.androidx.core.text.TextDirectionHeuristicCompat) arg2).isRtl(arg1, i1, i0);
                    i0 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    i0 = api.androidx.core.text.BidiFormatter.getEntryDir(arg1);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.text.BidiFormatter.LRM_STRING;
                    return arg1;
                case 4:
                    i0 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.androidx.core.text.BidiFormatter.getEntryDir(arg1);
                    iA2 = -1;
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.core.text.BidiFormatter.RLM_STRING;
                    return arg1;
                case 8:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** getStereoReset()Z */
    public static int getStereoReset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter) self).mFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isRtl(Ljava/lang/CharSequence;)Z */
    public static int isRtl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat;
        i1 = ((api.java.lang.CharSequence) arg1).length();
        i2 = 0;
        o2 = null;
        iA1 = ((api.androidx.core.text.TextDirectionHeuristicCompat) o0).isRtl(arg1, i2, i1);
        return iA1;
    }

    /** isRtl(Ljava/lang/String;)Z */
    public static int isRtl$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.core.text.BidiFormatter) self).isRtl(arg1);
        return iA1;
    }

    /** isRtlContext()Z */
    public static int isRtlContext(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
        return i0;
    }

    /** unicodeWrap(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object unicodeWrap(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat;
        i1 = 1;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap(arg1, o0, i1);
        return arg1;
    }

    /** unicodeWrap(Ljava/lang/CharSequence;Landroidx/core/text/TextDirectionHeuristicCompat;)Ljava/lang/CharSequence; */
    public static Object unicodeWrap$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap(arg1, arg2, i0);
        return arg1;
    }

    /** unicodeWrap(Ljava/lang/CharSequence;Landroidx/core/text/TextDirectionHeuristicCompat;Z)Ljava/lang/CharSequence; */
    public static Object unicodeWrap$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    iA2 = ((api.androidx.core.text.TextDirectionHeuristicCompat) arg2).isRtl(arg1, i0, i1);
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    i1 = ((api.androidx.core.text.BidiFormatter) self).getStereoReset();
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    if (arg3 == 0) { block = 8; continue; }
                case 4:
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.core.text.TextDirectionHeuristicsCompat.RTL;
                    block = 7; continue;
                case 6:
                    o1 = api.androidx.core.text.TextDirectionHeuristicsCompat.LTR;
                case 7:
                    o1 = ((api.androidx.core.text.BidiFormatter) self).markBefore(arg1, o1);
                    ((api.android.text.SpannableStringBuilder) o0).append(o1);
                case 8:
                    i1 = ((api.androidx.core.text.BidiFormatter) self).mIsRtlContext;
                    if (iA2 == i1) { block = 13; continue; }
                case 9:
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    i1 = 8235;
                    block = 12; continue;
                case 11:
                    i1 = 8234;
                case 12:
                    ((api.android.text.SpannableStringBuilder) o0).append(i1);
                    ((api.android.text.SpannableStringBuilder) o0).append(arg1);
                    i1 = 8236;
                    ((api.android.text.SpannableStringBuilder) o0).append(i1);
                    block = 14; continue;
                case 13:
                    ((api.android.text.SpannableStringBuilder) o0).append(arg1);
                case 14:
                    if (arg3 == 0) { block = 19; continue; }
                case 15:
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    arg2 = api.androidx.core.text.TextDirectionHeuristicsCompat.RTL;
                    block = 18; continue;
                case 17:
                    arg2 = api.androidx.core.text.TextDirectionHeuristicsCompat.LTR;
                case 18:
                    arg1 = ((api.androidx.core.text.BidiFormatter) self).markAfter(arg1, arg2);
                    ((api.android.text.SpannableStringBuilder) o0).append(arg1);
                case 19:
                    return o0;
            }
        }
    }

    /** unicodeWrap(Ljava/lang/CharSequence;Z)Ljava/lang/CharSequence; */
    public static Object unicodeWrap$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap(arg1, o0, arg2);
        return arg1;
    }

    /** unicodeWrap(Ljava/lang/String;)Ljava/lang/String; */
    public static Object unicodeWrap$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat;
        i1 = 1;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap$2(arg1, o0, i1);
        return arg1;
    }

    /** unicodeWrap(Ljava/lang/String;Landroidx/core/text/TextDirectionHeuristicCompat;)Ljava/lang/String; */
    public static Object unicodeWrap$6(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap$2(arg1, arg2, i0);
        return arg1;
    }

    /** unicodeWrap(Ljava/lang/String;Landroidx/core/text/TextDirectionHeuristicCompat;Z)Ljava/lang/String; */
    public static Object unicodeWrap$7(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap(arg1, arg2, arg3);
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** unicodeWrap(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object unicodeWrap$8(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.BidiFormatter) self).mDefaultTextDirectionHeuristicCompat;
        arg1 = ((api.androidx.core.text.BidiFormatter) self).unicodeWrap$2(arg1, o0, arg2);
        return arg1;
    }
}
