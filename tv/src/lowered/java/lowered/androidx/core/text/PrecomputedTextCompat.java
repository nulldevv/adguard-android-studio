package lowered.androidx.core.text;

/** PrecomputedTextCompat.java (androidx.core.text.PrecomputedTextCompat) */
public final class PrecomputedTextCompat {
    public static final char LINE_FEED = 10;
    /** Ljava/util/concurrent/Executor; */
    public static Object sExecutor;
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** [I */
    public int[] mParagraphEnds;
    /** Landroidx/core/text/PrecomputedTextCompat$Params; */
    public Object mParams;
    /** Landroid/text/Spannable; */
    public Object mText;
    /** Landroid/text/PrecomputedText; */
    public Object mWrapped;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.text.PrecomputedTextCompat.sLock = o0;
        return;
    }

    /** <init>(Landroid/text/PrecomputedText;Landroidx/core/text/PrecomputedTextCompat$Params;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.core.text.PrecomputedTextCompat$Api28Impl.castToSpannable(arg1);
                    ((api.androidx.core.text.PrecomputedTextCompat) self).mText = o0;
                    ((api.androidx.core.text.PrecomputedTextCompat) self).mParams = arg2;
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.core.text.PrecomputedTextCompat) self).mParagraphEnds = arg2;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/CharSequence;Landroidx/core/text/PrecomputedTextCompat$Params;[I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.text.SpannableString.$allocate();
        ((api.android.text.SpannableString) o0).$init(arg1);
        ((api.androidx.core.text.PrecomputedTextCompat) self).mText = o0;
        ((api.androidx.core.text.PrecomputedTextCompat) self).mParams = arg2;
        ((api.androidx.core.text.PrecomputedTextCompat) self).mParagraphEnds = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped = arg1;
        return;
    }

    /** create(Ljava/lang/CharSequence;Landroidx/core/text/PrecomputedTextCompat$Params;)Landroidx/core/text/PrecomputedTextCompat; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    api.androidx.core.util.Preconditions.checkNotNull(arg2);
                case 1:
                    try {
                        o0 = "PrecomputedText";
                        api.android.os.Trace.beginSection(o0);
                        i0 = api.android.os.Build$VERSION.SDK_INT;
                        i1 = 29;
                        if (i0 < i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.core.text.PrecomputedTextCompat$Params) arg2).mWrapped;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.core.text.PrecomputedTextCompat.$allocate();
                        arg1 = api.android.text.PrecomputedText.create(arg1, o0);
                        ((api.androidx.core.text.PrecomputedTextCompat) o1).$init(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.android.os.Trace.endSection();
                    return o1;
                case 5:
                    arg1 = caughtError;
                    block = 17; continue;
                case 6:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        i1 = ((api.java.lang.CharSequence) arg1).length();
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (i3 >= i1) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        i4 = 10;
                        i3 = api.android.text.TextUtils.indexOf(arg1, i4, i3, i1);
                        if (i3 >= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        i3 = i1;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i3 = i3 + 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o4 = api.java.lang.Integer.valueOf(i3);
                        ((api.java.util.ArrayList) o0).add(o4);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        i1 = ((api.java.util.ArrayList) o0).size();
                        o1 = new int[i1];
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.java.util.ArrayList) o0).size();
                        if (i3 >= i4) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.java.util.ArrayList) o0).get(i3);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                        i4 = ((api.java.lang.Integer) o4).intValue();
                        ((int[]) o1)[i3] = i4;
                        i3 = i3 + 1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        i0 = ((api.java.lang.CharSequence) arg1).length();
                        o3 = ((api.androidx.core.text.PrecomputedTextCompat$Params) arg2).getTextPaint();
                        i4 = 0x7fffffff;
                        o0 = api.android.text.StaticLayout$Builder.obtain(arg1, i2, i0, o3, i4);
                        i2 = ((api.androidx.core.text.PrecomputedTextCompat$Params) arg2).getBreakStrategy();
                        o0 = ((api.android.text.StaticLayout$Builder) o0).setBreakStrategy(i2);
                        i2 = ((api.androidx.core.text.PrecomputedTextCompat$Params) arg2).getHyphenationFrequency();
                        o0 = ((api.android.text.StaticLayout$Builder) o0).setHyphenationFrequency(i2);
                        o2 = ((api.androidx.core.text.PrecomputedTextCompat$Params) arg2).getTextDirection();
                        o0 = ((api.android.text.StaticLayout$Builder) o0).setTextDirection(o2);
                        ((api.android.text.StaticLayout$Builder) o0).build();
                        o0 = api.androidx.core.text.PrecomputedTextCompat.$allocate();
                        ((api.androidx.core.text.PrecomputedTextCompat) o0).$init(arg1, arg2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    api.android.os.Trace.endSection();
                    return o0;
                case 17:
                    api.android.os.Trace.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTextFuture(Ljava/lang/CharSequence;Landroidx/core/text/PrecomputedTextCompat$Params;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/Future; */
    public static Object getTextFuture(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask.$allocate();
                    ((api.androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask) o0).$init(arg2, arg1);
                    if (arg3 != null) { block = 8; continue; }
                case 1:
                    arg1 = api.androidx.core.text.PrecomputedTextCompat.sLock;
                    bridge.Runtime.lock(arg1);
                case 2:
                    try {
                        arg2 = api.androidx.core.text.PrecomputedTextCompat.sExecutor;
                        if (arg2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        iA1 = 1;
                        arg2 = api.java.util.concurrent.Executors.newFixedThreadPool(iA1);
                        api.androidx.core.text.PrecomputedTextCompat.sExecutor = arg2;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg2 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg3 = api.androidx.core.text.PrecomputedTextCompat.sExecutor;
                        bridge.Runtime.unlock(arg1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg2;
                case 8:
                    ((api.java.util.concurrent.Executor) arg3).execute(o0);
                    return o0;
            }
        }
    }

    /** charAt(I)C */
    public static int charAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        arg1 = ((api.java.lang.CharSequence) o0).charAt(arg1);
        return arg1;
    }

    /** getParagraphCount()I */
    public static int getParagraphCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    i0 = ((api.android.text.PrecomputedText) o0).getParagraphCount();
                    return i0;
                case 2:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mParagraphEnds;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    return i0;
            }
        }
    }

    /** getParagraphEnd(I)I */
    public static int getParagraphEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.PrecomputedTextCompat) self).getParagraphCount();
                    o1 = "paraIndex";
                    i2 = 0;
                    o2 = null;
                    api.androidx.core.util.Preconditions.checkArgumentInRange(arg1, i2, i0, o1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    arg1 = ((api.android.text.PrecomputedText) o0).getParagraphEnd(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mParagraphEnds;
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
            }
        }
    }

    /** getParagraphStart(I)I */
    public static int getParagraphStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.PrecomputedTextCompat) self).getParagraphCount();
                    o1 = "paraIndex";
                    i2 = 0;
                    o2 = null;
                    api.androidx.core.util.Preconditions.checkArgumentInRange(arg1, i2, i0, o1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    arg1 = ((api.android.text.PrecomputedText) o0).getParagraphStart(arg1);
                    return arg1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mParagraphEnds;
                    arg1 = arg1 + -1;
                    i2 = ((int[]) o0)[arg1];
                case 5:
                    return i2;
            }
        }
    }

    /** getParams()Landroidx/core/text/PrecomputedTextCompat$Params; */
    public static Object getParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mParams;
        return o0;
    }

    /** getPrecomputedText()Landroid/text/PrecomputedText; */
    public static Object getPrecomputedText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
                    i1 = (o0 instanceof api.android.text.PrecomputedText ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.text.PrecomputedText.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getSpanEnd(Ljava/lang/Object;)I */
    public static int getSpanEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        iA1 = ((api.android.text.Spanned) o0).getSpanEnd(arg1);
        return iA1;
    }

    /** getSpanFlags(Ljava/lang/Object;)I */
    public static int getSpanFlags(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        iA1 = ((api.android.text.Spanned) o0).getSpanFlags(arg1);
        return iA1;
    }

    /** getSpanStart(Ljava/lang/Object;)I */
    public static int getSpanStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        iA1 = ((api.android.text.Spanned) o0).getSpanStart(arg1);
        return iA1;
    }

    /** getSpans(IILjava/lang/Class;)[Ljava/lang/Object; */
    public static Object getSpans(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    oA1 = ((api.android.text.PrecomputedText) o0).getSpans(arg1, arg2, arg3);
                    return oA1;
                case 2:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
                    oA1 = ((api.android.text.Spanned) o0).getSpans(arg1, arg2, arg3);
                    return oA1;
            }
        }
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        i0 = ((api.java.lang.CharSequence) o0).length();
        return i0;
    }

    /** nextSpanTransition(IILjava/lang/Class;)I */
    public static int nextSpanTransition(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        arg1 = ((api.android.text.Spanned) o0).nextSpanTransition(arg1, arg2, arg3);
        return arg1;
    }

    /** removeSpan(Ljava/lang/Object;)V */
    public static void removeSpan(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.text.style.MetricAffectingSpan ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    ((api.android.text.PrecomputedText) o0).removeSpan(arg1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
                    ((api.android.text.Spannable) o0).removeSpan(arg1);
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "MetricAffectingSpan can not be removed from PrecomputedText.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setSpan(Ljava/lang/Object;III)V */
    public static void setSpan(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.text.style.MetricAffectingSpan ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mWrapped;
                    ((api.android.text.PrecomputedText) o0).setSpan(arg1, arg2, arg3, arg4);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
                    ((api.android.text.Spannable) o0).setSpan(arg1, arg2, arg3, arg4);
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "MetricAffectingSpan can not be set to PrecomputedText.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** subSequence(II)Ljava/lang/CharSequence; */
    public static Object subSequence(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        oA1 = ((api.java.lang.CharSequence) o0).subSequence(arg1, arg2);
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.text.PrecomputedTextCompat) self).mText;
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
