package lowered.v5;

/** AbstractTextBlockWrapper.kt (v5.a) */
public final class AbstractTextBlockWrapper {
    public float summarySize;
    public int summaryMarginTop;
    public boolean summaryAllCaps;
    public boolean summarySingleLine;
    public int summaryMaxLines;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize; */
    public Object summaryEllipsize;
    /** Ljava/lang/CharSequence; */
    public Object noteText;
    /** Landroid/content/res/ColorStateList; */
    public Object noteColor;
    /** Landroid/content/res/ColorStateList; */
    public Object noteLinkColor;
    public float noteSize;
    public int noteMarginTop;
    public int noteVisibility;
    public boolean noteAllCaps;
    public int noteMaxLines;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize; */
    public Object noteEllipsize;
    public int textPaddingStart;
    public int textPaddingEnd;
    public int textPaddingTop;
    public int textPaddingBottom;
    public int textMarginTop;
    public int textMarginBottom;
    public int textMarginStart;
    public int textMarginEnd;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity; */
    public Object textBlockGravity;
    /** Lt7/a; */
    public Object getParentEnabled;
    /** Landroid/widget/TextView; */
    public Object titleView;
    /** Landroid/widget/TextView; */
    public Object summaryView;
    /** Landroid/widget/TextView; */
    public Object noteView;
    /** Ljava/lang/Boolean; */
    public Object titleViewCustomEnabled;
    /** Ljava/lang/Boolean; */
    public Object summaryViewCustomEnabled;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/lang/Boolean; */
    public Object noteViewCustomEnabled;
    /** Landroid/view/View; */
    public Object blockView;
    public int textBlockId;
    public int titleId;
    public int summaryId;
    public int noteId;
    /** Ljava/lang/CharSequence; */
    public Object titleText;
    /** Landroid/content/res/ColorStateList; */
    public Object titleColor;
    public int titleFontResId;
    public float titleSize;
    public int titleMarginTop;
    public int titleCompoundDrawablePadding;
    public int noteCompoundDrawablePadding;
    public boolean titleAllCaps;
    public boolean titleSingleLine;
    public int titleMaxLines;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize; */
    public Object titleEllipsize;
    /** Ljava/lang/CharSequence; */
    public Object summaryText;
    /** Landroid/content/res/ColorStateList; */
    public Object summaryColor;
    /** Landroid/content/res/ColorStateList; */
    public Object summaryLinkColor;

    /** <init>(Landroid/content/Context;IIIILjava/lang/CharSequence;Landroid/content/res/ColorStateList;IFIIIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;IIIIIIIILcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object context, int textBlockId, int titleId, int summaryId, int noteId, Object titleText, Object titleColor, int titleFontResId, float titleSize, int titleMarginTop, int titleCompoundDrawablePadding, int noteCompoundDrawablePadding, int titleAllCaps, int titleSingleLine, int titleMaxLines, Object titleEllipsize, Object summaryText, Object summaryColor, Object summaryLinkColor, float summarySize, int summaryMarginTop, int summaryAllCaps, int summarySingleLine, int summaryMaxLines, Object summaryEllipsize, Object noteText, Object noteColor, Object noteLinkColor, float noteSize, int noteMarginTop, int noteVisibility, int noteAllCaps, int noteMaxLines, Object noteEllipsize, int textPaddingStart, int textPaddingEnd, int textPaddingTop, int textPaddingBottom, int textMarginTop, int textMarginBottom, int textMarginStart, int textMarginEnd, Object textBlockGravity, Object findViewById, Object getParentEnabled) throws Throwable {
        int bits9 = Float.floatToRawIntBits(titleSize);
        int bits20 = Float.floatToRawIntBits(summarySize);
        int bits29 = Float.floatToRawIntBits(noteSize);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = self;
        o1 = context;
        o2 = titleEllipsize;
        o3 = summaryEllipsize;
        o4 = noteEllipsize;
        o5 = textBlockGravity;
        o6 = findViewById;
        o7 = getParentEnabled;
        o8 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o8);
        o8 = "titleEllipsize";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o8);
        o8 = "summaryEllipsize";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o8);
        o8 = "noteEllipsize";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o8);
        o8 = "textBlockGravity";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o8);
        o8 = "findViewById";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o8);
        o8 = "getParentEnabled";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o8);
        ((api.java.lang.Object) self).$init();
        ((api.v5.AbstractTextBlockWrapper) o0).context = o1;
        i1 = textBlockId;
        ((api.v5.AbstractTextBlockWrapper) o0).textBlockId = i1;
        i1 = titleId;
        ((api.v5.AbstractTextBlockWrapper) o0).titleId = i1;
        i1 = summaryId;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryId = i1;
        i1 = noteId;
        ((api.v5.AbstractTextBlockWrapper) o0).noteId = i1;
        o1 = titleText;
        ((api.v5.AbstractTextBlockWrapper) o0).titleText = o1;
        o1 = titleColor;
        ((api.v5.AbstractTextBlockWrapper) o0).titleColor = o1;
        i1 = titleFontResId;
        ((api.v5.AbstractTextBlockWrapper) o0).titleFontResId = i1;
        i1 = bits9;
        ((api.v5.AbstractTextBlockWrapper) o0).titleSize = Float.intBitsToFloat(i1);
        i1 = titleMarginTop;
        ((api.v5.AbstractTextBlockWrapper) o0).titleMarginTop = i1;
        i1 = titleCompoundDrawablePadding;
        ((api.v5.AbstractTextBlockWrapper) o0).titleCompoundDrawablePadding = i1;
        i1 = noteCompoundDrawablePadding;
        ((api.v5.AbstractTextBlockWrapper) o0).noteCompoundDrawablePadding = i1;
        i1 = titleAllCaps;
        ((api.v5.AbstractTextBlockWrapper) o0).titleAllCaps = i1;
        i1 = titleSingleLine;
        ((api.v5.AbstractTextBlockWrapper) o0).titleSingleLine = i1;
        i1 = titleMaxLines;
        ((api.v5.AbstractTextBlockWrapper) o0).titleMaxLines = i1;
        ((api.v5.AbstractTextBlockWrapper) o0).titleEllipsize = o2;
        o1 = summaryText;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryText = o1;
        o1 = summaryColor;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryColor = o1;
        o1 = summaryLinkColor;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryLinkColor = o1;
        i1 = bits20;
        ((api.v5.AbstractTextBlockWrapper) o0).summarySize = Float.intBitsToFloat(i1);
        i1 = summaryMarginTop;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryMarginTop = i1;
        i1 = summaryAllCaps;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryAllCaps = i1;
        i1 = summarySingleLine;
        ((api.v5.AbstractTextBlockWrapper) o0).summarySingleLine = i1;
        i1 = summaryMaxLines;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryMaxLines = i1;
        ((api.v5.AbstractTextBlockWrapper) o0).summaryEllipsize = o3;
        o1 = noteText;
        ((api.v5.AbstractTextBlockWrapper) o0).noteText = o1;
        o1 = noteColor;
        ((api.v5.AbstractTextBlockWrapper) o0).noteColor = o1;
        o1 = noteLinkColor;
        ((api.v5.AbstractTextBlockWrapper) o0).noteLinkColor = o1;
        i1 = bits29;
        ((api.v5.AbstractTextBlockWrapper) o0).noteSize = Float.intBitsToFloat(i1);
        i1 = noteMarginTop;
        ((api.v5.AbstractTextBlockWrapper) o0).noteMarginTop = i1;
        i1 = noteVisibility;
        ((api.v5.AbstractTextBlockWrapper) o0).noteVisibility = i1;
        i1 = noteAllCaps;
        ((api.v5.AbstractTextBlockWrapper) o0).noteAllCaps = i1;
        i1 = noteMaxLines;
        ((api.v5.AbstractTextBlockWrapper) o0).noteMaxLines = i1;
        ((api.v5.AbstractTextBlockWrapper) o0).noteEllipsize = o4;
        i1 = textPaddingStart;
        ((api.v5.AbstractTextBlockWrapper) o0).textPaddingStart = i1;
        i1 = textPaddingEnd;
        ((api.v5.AbstractTextBlockWrapper) o0).textPaddingEnd = i1;
        i1 = textPaddingTop;
        ((api.v5.AbstractTextBlockWrapper) o0).textPaddingTop = i1;
        i1 = textPaddingBottom;
        ((api.v5.AbstractTextBlockWrapper) o0).textPaddingBottom = i1;
        i1 = textMarginTop;
        ((api.v5.AbstractTextBlockWrapper) o0).textMarginTop = i1;
        i1 = textMarginBottom;
        ((api.v5.AbstractTextBlockWrapper) o0).textMarginBottom = i1;
        i1 = textMarginStart;
        ((api.v5.AbstractTextBlockWrapper) o0).textMarginStart = i1;
        i1 = textMarginEnd;
        ((api.v5.AbstractTextBlockWrapper) o0).textMarginEnd = i1;
        ((api.v5.AbstractTextBlockWrapper) o0).textBlockGravity = o5;
        ((api.v5.AbstractTextBlockWrapper) o0).getParentEnabled = o7;
        ((api.v5.AbstractTextBlockWrapper) self).h(o6);
        ((api.v5.AbstractTextBlockWrapper) self).g(o6);
        ((api.v5.AbstractTextBlockWrapper) self).f(o6);
        ((api.v5.AbstractTextBlockWrapper) self).e(o6);
        return;
    }

    /** <init>(Landroid/content/Context;IIIILjava/lang/CharSequence;Landroid/content/res/ColorStateList;IFIIIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;IIIIIIIILcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;Lkotlin/jvm/functions/Function1;Lt7/a;IILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8, float arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, Object arg16, Object arg17, Object arg18, Object arg19, float arg20, int arg21, int arg22, int arg23, int arg24, Object arg25, Object arg26, Object arg27, Object arg28, float arg29, int arg30, int arg31, int arg32, int arg33, Object arg34, int arg35, int arg36, int arg37, int arg38, int arg39, int arg40, int arg41, int arg42, Object arg43, Object arg44, Object arg45, int arg46, int arg47, Object arg48) throws Throwable {
        int bits9 = Float.floatToRawIntBits(arg9);
        int bits20 = Float.floatToRawIntBits(arg20);
        int bits29 = Float.floatToRawIntBits(arg29);
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null, o17 = null, o18 = null, o19 = null, o20 = null, o26 = null, o27 = null, o28 = null, o29 = null, o35 = null, o44 = null, o45 = null, o46 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg46;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i9 = i0;
                    block = 3; continue;
                case 2:
                    i9 = arg8;
                case 3:
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    o7 = arg6;
                    o8 = arg7;
                    i10 = bits9;
                    i11 = arg10;
                    i12 = arg11;
                    i13 = arg12;
                    i14 = arg13;
                    i15 = arg14;
                    i16 = arg15;
                    o17 = arg16;
                    o18 = arg17;
                    o19 = arg18;
                    o20 = arg19;
                    i21 = bits20;
                    i22 = arg21;
                    i23 = arg22;
                    i24 = arg23;
                    i25 = arg24;
                    o26 = arg25;
                    o27 = arg26;
                    o28 = arg27;
                    o29 = arg28;
                    i30 = bits29;
                    i31 = arg30;
                    i32 = arg31;
                    i33 = arg32;
                    i34 = arg33;
                    o35 = arg34;
                    i36 = arg35;
                    i37 = arg36;
                    i38 = arg37;
                    i39 = arg38;
                    i40 = arg39;
                    i41 = arg40;
                    i42 = arg41;
                    i43 = arg42;
                    o44 = arg43;
                    o45 = arg44;
                    o46 = arg45;
                    ((api.v5.AbstractTextBlockWrapper) o1).$init(o2, i3, i4, i5, i6, o7, o8, i9, Float.intBitsToFloat(i10), i11, i12, i13, i14, i15, i16, o17, o18, o19, o20, Float.intBitsToFloat(i21), i22, i23, i24, i25, o26, o27, o28, o29, Float.intBitsToFloat(i30), i31, i32, i33, i34, o35, i36, i37, i38, i39, i40, i41, i42, i43, o44, o45, o46);
                    return;
            }
        }
    }

    /** A(Ljava/lang/String;)V */
    public static void A(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(summary);
                case 3:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    if (summary != null) { block = 7; continue; }
                case 6:
                    iA1 = 8;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    summary = null;
                case 8:
                    ((api.android.view.View) o0).setVisibility(iA1);
                case 9:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }

    /** B(Z)V */
    public static void B(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setAllCaps(allCaps);
                case 3:
                    return;
            }
        }
    }

    /** C(I)V */
    public static void C(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(color);
                    ((api.v5.AbstractTextBlockWrapper) self).summaryColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** D(I)V */
    public static void D(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = api.y3.ColorStateListExtensions.a(o0, color);
                    ((api.v5.AbstractTextBlockWrapper) self).summaryColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** E(Ljava/lang/Boolean;)V */
    public static void E(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).summaryViewCustomEnabled = enabled;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.v5.AbstractTextBlockWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** F(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void F(Object self, Object ellipsize) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Companion;
                    ellipsize = ((api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion) o1).toTruncateAt(ellipsize);
                    ((api.android.widget.TextView) o0).setEllipsize(ellipsize);
                case 3:
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(Object self, int color) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    color = api.y3.ColorExtensions.a(o1, color);
                    ((api.android.widget.TextView) o0).setLinkTextColor(color);
                case 2:
                    return;
            }
        }
    }

    /** H(I)V */
    public static void H(Object self, int maxLines) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (maxLines < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setMaxLines(maxLines);
                    block = 7; continue;
                case 4:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0x7fffffff;
                    ((api.android.widget.TextView) oA1).setMaxLines(i0);
                case 7:
                    return;
            }
        }
    }

    /** I(Landroid/text/method/MovementMethod;)V */
    public static void I(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setMovementMethod(method);
                case 3:
                    return;
            }
        }
    }

    /** J(Z)V */
    public static void J(Object self, int state) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).summarySingleLine = state;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.v5.AbstractTextBlockWrapper) self).summaryAllCaps;
                    ((api.v5.AbstractTextBlockWrapper) self).x(o0, state, i1);
                case 2:
                    return;
            }
        }
    }

    /** K(I)V */
    public static void K(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setVisibility(visibility);
                case 3:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }

    /** L(II)V */
    public static void L(Object self, int titleId, int summaryId) throws Throwable {
        ((api.v5.AbstractTextBlockWrapper) self).N(titleId);
        ((api.v5.AbstractTextBlockWrapper) self).y(summaryId);
        return;
    }

    /** M(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V */
    public static void M(Object self, Object title, Object summary) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (title == null) { block = 2; continue; }
                case 1:
                    ((api.v5.AbstractTextBlockWrapper) self).O(title);
                case 2:
                    if (summary == null) { block = 4; continue; }
                case 3:
                    ((api.v5.AbstractTextBlockWrapper) self).z(summary);
                case 4:
                    return;
            }
        }
    }

    /** N(I)V */
    public static void N(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (resId == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getString(resId);
                    ((api.v5.AbstractTextBlockWrapper) self).titleText = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setText(oA1);
                case 4:
                    return;
            }
        }
    }

    /** O(Ljava/lang/CharSequence;)V */
    public static void O(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).titleText = title;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(title);
                case 3:
                    return;
            }
        }
    }

    /** P(Ljava/lang/String;)V */
    public static void P(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).titleText = title;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(title);
                case 3:
                    return;
            }
        }
    }

    /** Q(Z)V */
    public static void Q(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setAllCaps(allCaps);
                case 3:
                    return;
            }
        }
    }

    /** R(I)V */
    public static void R(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(color);
                    ((api.v5.AbstractTextBlockWrapper) self).titleColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** S(I)V */
    public static void S(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = api.y3.ColorStateListExtensions.a(o0, color);
                    ((api.v5.AbstractTextBlockWrapper) self).titleColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** T(I)V */
    public static void T(Object self, int drawableId) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (drawableId != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.TextView) o0).setCompoundDrawablesRelativeWithIntrinsicBounds(i1, i1, drawableId, i1);
                    drawableId = ((api.v5.AbstractTextBlockWrapper) self).titleCompoundDrawablePadding;
                    ((api.android.widget.TextView) o0).setCompoundDrawablePadding(drawableId);
                case 4:
                    return;
            }
        }
    }

    /** U(Ljava/lang/Boolean;)V */
    public static void U(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).titleViewCustomEnabled = enabled;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.v5.AbstractTextBlockWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** V(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void V(Object self, Object ellipsize) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Companion;
                    ellipsize = ((api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion) o1).toTruncateAt(ellipsize);
                    ((api.android.widget.TextView) o0).setEllipsize(ellipsize);
                case 3:
                    return;
            }
        }
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                    ((api.android.view.View) o0).setFocusable(i1);
                case 3:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setFocusableInTouchMode(i1);
                case 6:
                    return;
            }
        }
    }

    /** X(I)V */
    public static void X(Object self, int maxLines) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (maxLines < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setMaxLines(maxLines);
                    block = 7; continue;
                case 4:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0x7fffffff;
                    ((api.android.widget.TextView) oA1).setMaxLines(i0);
                case 7:
                    return;
            }
        }
    }

    /** Y(Landroid/text/method/MovementMethod;)V */
    public static void Y(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setMovementMethod(method);
                case 3:
                    return;
            }
        }
    }

    /** Z(Z)V */
    public static void Z(Object self, int state) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).titleSingleLine = state;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.v5.AbstractTextBlockWrapper) self).titleAllCaps;
                    ((api.v5.AbstractTextBlockWrapper) self).x(o0, state, i1);
                case 2:
                    return;
            }
        }
    }

    /** a(ZZ)V */
    public static void a(Object self, int gainFocus, int isParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleViewCustomEnabled;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = isParentEnabled;
                case 3:
                    o1 = ((api.v5.AbstractTextBlockWrapper) self).summaryViewCustomEnabled;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    block = 6; continue;
                case 5:
                    i1 = isParentEnabled;
                case 6:
                    o2 = ((api.v5.AbstractTextBlockWrapper) self).noteViewCustomEnabled;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    isParentEnabled = ((api.java.lang.Boolean) o2).booleanValue();
                case 8:
                    if (gainFocus == 0) { block = 23; continue; }
                case 9:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    i2 = -16842910;
                    i3 = 0x101009e;
                    i4 = 0x101009c;
                    if (oA1 == null) { block = 14; continue; }
                case 10:
                    o5 = ((api.v5.AbstractTextBlockWrapper) self).titleColor;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = i3;
                    block = 13; continue;
                case 12:
                    i0 = i2;
                case 13:
                    o0 = new int[] {i4, i0};
                    api.W4.ViewExtensionsForState.a(oA1, o5, o0);
                case 14:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (oA1 == null) { block = 19; continue; }
                case 15:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryColor;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    i1 = i3;
                    block = 18; continue;
                case 17:
                    i1 = i2;
                case 18:
                    o1 = new int[] {i4, i1};
                    api.W4.ViewExtensionsForState.a(oA1, o0, o1);
                case 19:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (oA1 == null) { block = 32; continue; }
                case 20:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteColor;
                    if (isParentEnabled == 0) { block = 22; continue; }
                case 21:
                    i2 = i3;
                case 22:
                    oA2 = new int[] {i4, i2};
                    api.W4.ViewExtensionsForState.a(oA1, o0, oA2);
                    block = 32; continue;
                case 23:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).titleColor;
                    if (oA1 == null) { block = 26; continue; }
                case 24:
                    oA2 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (oA2 == null) { block = 26; continue; }
                case 25:
                    ((api.android.widget.TextView) oA2).setTextColor(oA1);
                case 26:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).summaryColor;
                    if (oA1 == null) { block = 29; continue; }
                case 27:
                    oA2 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (oA2 == null) { block = 29; continue; }
                case 28:
                    ((api.android.widget.TextView) oA2).setTextColor(oA1);
                case 29:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).noteColor;
                    if (oA1 == null) { block = 32; continue; }
                case 30:
                    oA2 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (oA2 == null) { block = 32; continue; }
                case 31:
                    ((api.android.widget.TextView) oA2).setTextColor(oA1);
                case 32:
                    return;
            }
        }
    }

    /** a0(I)V */
    public static void a0(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setVisibility(visibility);
                case 3:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;)I */
    public static int b(Object self, Object textBlockGravity) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v5.AbstractTextBlockWrapper$a.a;
                    iA1 = ((api.java.lang.Enum) textBlockGravity).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 24; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 == i2) { block = 21; continue; }
                case 2:
                    i3 = 3;
                    if (iA1 == i3) { block = 23; continue; }
                case 3:
                    i2 = 4;
                    if (iA1 != i2) { block = 22; continue; }
                case 4:
                    textBlockGravity = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    i2 = 0;
                    o2 = null;
                    if (textBlockGravity == null) { block = 6; continue; }
                case 5:
                    textBlockGravity = ((api.android.widget.TextView) textBlockGravity).getText();
                    block = 7; continue;
                case 6:
                    textBlockGravity = o2;
                case 7:
                    if (textBlockGravity == null) { block = 13; continue; }
                case 8:
                    iA1 = ((api.java.lang.CharSequence) textBlockGravity).length();
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    textBlockGravity = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (textBlockGravity == null) { block = 13; continue; }
                case 11:
                    iA1 = ((api.android.view.View) textBlockGravity).getVisibility();
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    textBlockGravity = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (textBlockGravity == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.android.widget.TextView) textBlockGravity).getText();
                case 15:
                    if (o2 == null) { block = 21; continue; }
                case 16:
                    iA1 = ((api.java.lang.CharSequence) o2).length();
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    textBlockGravity = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (textBlockGravity == null) { block = 21; continue; }
                case 19:
                    iA1 = ((api.android.view.View) textBlockGravity).getVisibility();
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    block = 24; continue;
                case 21:
                    i0 = i1;
                    block = 24; continue;
                case 22:
                    textBlockGravity = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) textBlockGravity).$init();
                    throw (Throwable) textBlockGravity;
                case 23:
                    i0 = i2;
                case 24:
                    return i0;
            }
        }
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).blockView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.v5.AbstractTextBlockWrapper) self).textBlockGravity;
                    i1 = ((api.v5.AbstractTextBlockWrapper) self).b(o1);
                    i6 = ((api.v5.AbstractTextBlockWrapper) self).textPaddingStart;
                    i8 = ((api.v5.AbstractTextBlockWrapper) self).textPaddingEnd;
                    i7 = ((api.v5.AbstractTextBlockWrapper) self).textPaddingTop;
                    i9 = ((api.v5.AbstractTextBlockWrapper) self).textPaddingBottom;
                    i4 = ((api.v5.AbstractTextBlockWrapper) self).textMarginTop;
                    i5 = ((api.v5.AbstractTextBlockWrapper) self).textMarginBottom;
                    i2 = ((api.v5.AbstractTextBlockWrapper) self).textMarginStart;
                    i3 = ((api.v5.AbstractTextBlockWrapper) self).textMarginEnd;
                    api.r5.Extensions.a(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9);
                case 2:
                    return;
            }
        }
    }

    /** c()Ljava/lang/CharSequence; */
    public static Object getTitleText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v5.AbstractTextBlockWrapper) self).titleText;
        return o0;
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object findViewById) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.v5.AbstractTextBlockWrapper) self).textBlockId;
        o0 = api.java.lang.Integer.valueOf(i0);
        findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
        findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
        ((api.v5.AbstractTextBlockWrapper) self).blockView = findViewById;
        ((api.v5.AbstractTextBlockWrapper) self).b0();
        return;
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v5.AbstractTextBlockWrapper) self).noteId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    i0 = (findViewById instanceof api.android.widget.TextView ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    findViewById = bridge.Runtime.cast(findViewById, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    findViewById = o1;
                case 3:
                    if (findViewById == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteText;
                    ((api.android.widget.TextView) findViewById).setText(o0);
                    i5 = Float.floatToRawIntBits(((api.v5.AbstractTextBlockWrapper) self).noteSize);
                    o4 = ((api.v5.AbstractTextBlockWrapper) self).noteColor;
                    i6 = ((api.v5.AbstractTextBlockWrapper) self).noteAllCaps;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    o2 = findViewById;
                    api.W4.FontStyleExtensions.b(o2, i3, o4, Float.intBitsToFloat(i5), i6, i7, o8);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteLinkColor;
                    ((api.android.widget.TextView) findViewById).setLinkTextColor(o0);
                    i4 = ((api.v5.AbstractTextBlockWrapper) self).noteMarginTop;
                    i11 = 253;
                    i12 = 0;
                    o12 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    api.W4.ApplyConfigExtensions.e(o2, i3, i4, i5, i6, i7, i8, i9, i10, i11, o12);
                    i0 = ((api.v5.AbstractTextBlockWrapper) self).noteVisibility;
                    ((api.android.view.View) findViewById).setVisibility(i0);
                    o1 = findViewById;
                case 5:
                    ((api.v5.AbstractTextBlockWrapper) self).noteView = o1;
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).noteMaxLines;
                    ((api.v5.AbstractTextBlockWrapper) self).v(iA1);
                    findViewById = ((api.v5.AbstractTextBlockWrapper) self).noteEllipsize;
                    ((api.v5.AbstractTextBlockWrapper) self).s(findViewById);
                    return;
            }
        }
    }

    /** g(Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v5.AbstractTextBlockWrapper) self).summaryId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    i0 = (findViewById instanceof api.android.widget.TextView ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    findViewById = bridge.Runtime.cast(findViewById, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    findViewById = o1;
                case 3:
                    if (findViewById == null) { block = 10; continue; }
                case 4:
                    i5 = Float.floatToRawIntBits(((api.v5.AbstractTextBlockWrapper) self).summarySize);
                    o4 = ((api.v5.AbstractTextBlockWrapper) self).summaryColor;
                    i6 = ((api.v5.AbstractTextBlockWrapper) self).summaryAllCaps;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    o2 = findViewById;
                    api.W4.FontStyleExtensions.b(o2, i3, o4, Float.intBitsToFloat(i5), i6, i7, o8);
                    i4 = ((api.v5.AbstractTextBlockWrapper) self).summaryMarginTop;
                    i11 = 253;
                    i12 = 0;
                    o12 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    api.W4.ApplyConfigExtensions.e(o2, i3, i4, i5, i6, i7, i8, i9, i10, i11, o12);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryText;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryText;
                    ((api.android.widget.TextView) findViewById).setText(o0);
                    block = 9; continue;
                case 8:
                    i0 = 8;
                    ((api.android.view.View) findViewById).setVisibility(i0);
                case 9:
                    o1 = findViewById;
                case 10:
                    ((api.v5.AbstractTextBlockWrapper) self).summaryView = o1;
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).summarySingleLine;
                    ((api.v5.AbstractTextBlockWrapper) self).J(iA1);
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).summaryMaxLines;
                    ((api.v5.AbstractTextBlockWrapper) self).H(iA1);
                    findViewById = ((api.v5.AbstractTextBlockWrapper) self).summaryEllipsize;
                    ((api.v5.AbstractTextBlockWrapper) self).F(findViewById);
                    return;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v5.AbstractTextBlockWrapper) self).titleId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    i0 = (findViewById instanceof api.android.widget.TextView ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    findViewById = bridge.Runtime.cast(findViewById, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    findViewById = o1;
                case 3:
                    if (findViewById == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.v5.AbstractTextBlockWrapper) self).titleFontResId;
                    i1 = Float.floatToRawIntBits(((api.v5.AbstractTextBlockWrapper) self).titleSize);
                    o2 = ((api.v5.AbstractTextBlockWrapper) self).titleColor;
                    i3 = ((api.v5.AbstractTextBlockWrapper) self).titleAllCaps;
                    api.W4.FontStyleExtensions.a(findViewById, i0, o2, Float.intBitsToFloat(i1), i3);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleText;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.widget.TextView) findViewById).setText(o0);
                case 6:
                    i4 = ((api.v5.AbstractTextBlockWrapper) self).titleMarginTop;
                    i11 = 253;
                    i12 = 0;
                    o12 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o2 = findViewById;
                    api.W4.ApplyConfigExtensions.e(o2, i3, i4, i5, i6, i7, i8, i9, i10, i11, o12);
                    o1 = findViewById;
                case 7:
                    ((api.v5.AbstractTextBlockWrapper) self).titleView = o1;
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).titleSingleLine;
                    ((api.v5.AbstractTextBlockWrapper) self).Z(iA1);
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).titleMaxLines;
                    ((api.v5.AbstractTextBlockWrapper) self).X(iA1);
                    iA1 = ((api.v5.AbstractTextBlockWrapper) self).noteMaxLines;
                    ((api.v5.AbstractTextBlockWrapper) self).v(iA1);
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleViewCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).titleView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setEnabled(enabled);
                case 4:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryViewCustomEnabled;
                    if (o0 != null) { block = 8; continue; }
                case 5:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.android.widget.TextView) o0).setEnabled(enabled);
                case 8:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteViewCustomEnabled;
                    if (o0 != null) { block = 12; continue; }
                case 9:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.android.widget.TextView) o0).setEnabled(enabled);
                case 12:
                    return;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (resId == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getString(resId);
                    ((api.v5.AbstractTextBlockWrapper) self).m(oA1);
                case 2:
                    return;
            }
        }
    }

    /** k(Ljava/lang/CharSequence;)V */
    public static void k(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(noteText);
                case 3:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    if (noteText != null) { block = 7; continue; }
                case 6:
                    iA1 = 8;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    noteText = null;
                case 8:
                    ((api.android.view.View) o0).setVisibility(iA1);
                case 9:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(noteText);
                case 3:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    if (noteText != null) { block = 7; continue; }
                case 6:
                    iA1 = 8;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    noteText = null;
                case 8:
                    ((api.android.view.View) o0).setVisibility(iA1);
                case 9:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }

    /** n(Z)V */
    public static void n(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setAllCaps(allCaps);
                case 3:
                    return;
            }
        }
    }

    /** o(I)V */
    public static void o(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(color);
                    ((api.v5.AbstractTextBlockWrapper) self).noteColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = api.y3.ColorStateListExtensions.a(o0, color);
                    ((api.v5.AbstractTextBlockWrapper) self).noteColor = oA1;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** q(I)V */
    public static void q(Object self, int drawableId) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (drawableId != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.TextView) o0).setCompoundDrawablesRelativeWithIntrinsicBounds(drawableId, i1, i1, i1);
                    drawableId = ((api.v5.AbstractTextBlockWrapper) self).noteCompoundDrawablePadding;
                    ((api.android.widget.TextView) o0).setCompoundDrawablePadding(drawableId);
                case 4:
                    return;
            }
        }
    }

    /** r(Ljava/lang/Boolean;)V */
    public static void r(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.AbstractTextBlockWrapper) self).noteViewCustomEnabled = enabled;
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.v5.AbstractTextBlockWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void s(Object self, Object ellipsize) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.g(ellipsize, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Companion;
                    ellipsize = ((api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion) o1).toTruncateAt(ellipsize);
                    ((api.android.widget.TextView) o0).setEllipsize(ellipsize);
                case 3:
                    return;
            }
        }
    }

    /** t(I)V */
    public static void t(Object self, int color) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    color = api.y3.ColorExtensions.b(o1, color);
                    ((api.android.widget.TextView) o0).setLinkTextColor(color);
                case 2:
                    return;
            }
        }
    }

    /** u(I)V */
    public static void u(Object self, int color) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    color = api.y3.ColorExtensions.a(o1, color);
                    ((api.android.widget.TextView) o0).setLinkTextColor(color);
                case 2:
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(Object self, int maxLines) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (maxLines < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setMaxLines(maxLines);
                    block = 7; continue;
                case 4:
                    oA1 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0x7fffffff;
                    ((api.android.widget.TextView) oA1).setMaxLines(i0);
                case 7:
                    return;
            }
        }
    }

    /** w(Landroid/text/method/MovementMethod;)V */
    public static void w(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).noteView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setMovementMethod(method);
                case 3:
                    return;
            }
        }
    }

    /** x(Landroid/widget/TextView;ZZ)V */
    public static void x(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        ((api.android.widget.TextView) arg1).setSingleLine(arg2);
        oA2 = api.android.text.TextUtils$TruncateAt.END;
        ((api.android.widget.TextView) arg1).setEllipsize(oA2);
        ((api.android.widget.TextView) arg1).setAllCaps(arg3);
        return;
    }

    /** y(I)V */
    public static void y(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (resId == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getString(resId);
                    ((api.v5.AbstractTextBlockWrapper) self).A(oA1);
                case 2:
                    return;
            }
        }
    }

    /** z(Ljava/lang/CharSequence;)V */
    public static void z(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(summary);
                case 3:
                    o0 = ((api.v5.AbstractTextBlockWrapper) self).summaryView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    if (summary != null) { block = 7; continue; }
                case 6:
                    iA1 = 8;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    summary = null;
                case 8:
                    ((api.android.view.View) o0).setVisibility(iA1);
                case 9:
                    ((api.v5.AbstractTextBlockWrapper) self).b0();
                    return;
            }
        }
    }
}
