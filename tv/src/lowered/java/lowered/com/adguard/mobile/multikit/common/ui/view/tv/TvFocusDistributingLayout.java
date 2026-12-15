package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** TvFocusDistributingLayout.kt (com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) */
public final class TvFocusDistributingLayout {
    /** Ls4/j; */
    public Object tabFocusHandler;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.widget.LinearLayout) self).$init(context, attrs, defStyleAttr, defStyleRes);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA6 = 0;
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
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getTabFocusHandler()Ls4/j; */
    public static Object getTabFocusHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).tabFocusHandler;
        return o0;
    }

    /** requestFocus(ILandroid/graphics/Rect;)Z */
    public static int requestFocus(Object self, int direction, Object previouslyFocusedRect) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).tabFocusHandler;
                    if (oA1 == null) { block = 9; continue; }
                case 1:
                    direction = ((api.s4.TvTabFocusHandler) oA1).getHasFocus();
                    if (direction != 0) { block = 9; continue; }
                case 2:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).tabFocusHandler;
                    iA2 = 1;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.s4.TvTabFocusHandler) oA1).setHasFocus(iA2);
                case 5:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).tabFocusHandler;
                    if (oA1 == null) { block = 8; continue; }
                case 6:
                    oA1 = ((api.s4.TvTabFocusHandler) oA1).getSelectedDestination();
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) oA1).requestFocus();
                case 8:
                    return iA2;
                case 9:
                    direction = 0;
                    oA1 = null;
                    return direction;
            }
        }
    }

    /** setTabFocusHandler(Ls4/j;)V */
    public static void setTabFocusHandler(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) self).tabFocusHandler = arg1;
        return;
    }
}
