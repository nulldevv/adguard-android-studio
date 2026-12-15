package lowered.com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TVConstructLEIT.kt (com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) */
public final class TVConstructLEIT {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT$a; */
    public static Object u;
    /** LF2/a; */
    public static Object v;
    /** Ljava/lang/Integer; */
    public Object savedLength;
    /** Ljava/lang/Integer; */
    public Object savedPos;
    public boolean endCursorByUser;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.u = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).$init(context, attrs, defStyleAttr, defStyleRes);
                    context = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                    if (context == null) { block = 2; continue; }
                case 1:
                    attrs = api.l4.a.$allocate();
                    ((api.l4.a) attrs).$init(self);
                    ((api.android.view.View) context).setOnKeyListener(attrs);
                case 2:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.l2.b.F;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** p(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Landroid/view/View;ILandroid/view/KeyEvent;)Z */
    public static int p(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.q(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** q(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Landroid/view/View;ILandroid/view/KeyEvent;)Z */
    public static int q(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.KeyEvent) arg4).getKeyCode();
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    arg3 = 0;
                    oA2 = null;
                    iA3 = 1;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = 22;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    i0 = 20;
                    if (iA1 != i0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    iA3 = arg3;
                case 12:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) arg1).endCursorByUser = iA3;
                    return arg3;
            }
        }
    }

    /** c(II)V */
    public static void c(Object self, int selStart, int selEnd) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                    if (oA2 == null) { block = 13; continue; }
                case 1:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatEditText) oA2).getText();
                    if (oA2 == null) { block = 13; continue; }
                case 2:
                    selEnd = ((api.java.lang.CharSequence) oA2).length();
                    if (selStart != selEnd) { block = 12; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).savedLength;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != selEnd) { block = 12; continue; }
                case 6:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).endCursorByUser;
                    if (i0 != 0) { block = 12; continue; }
                case 7:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).savedPos;
                        if (o0 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                        if (o1 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        ((api.android.widget.EditText) o1).setSelection(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.v;
                    o2 = "The error occurred while trying to make text selection";
                    ((api.F2.AsyncLoggerDecorator) o1).error(o2, o0);
                case 12:
                    oA2 = api.java.lang.Integer.valueOf(selEnd);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).savedLength = oA2;
                    selEnd = 0;
                    oA2 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).endCursorByUser = selEnd;
                    oA1 = api.java.lang.Integer.valueOf(selStart);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT) self).savedPos = oA1;
                case 13:
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).b(self);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).c(self);
                case 2:
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
                    if (gainFocus == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    api.T3.RequestFocusExtensions.e(o0, l1, i3, i4, o5);
                case 3:
                    return;
            }
        }
    }
}
