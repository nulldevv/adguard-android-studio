package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** TransparentFocusRequestView.kt (com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) */
public final class TransparentFocusRequestView {
    /** Ls4/j; */
    public Object tabFocusHandler;
    /** Ljava/util/ArrayList; */
    public Object dispatchFocusListeners;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.widget.LinearLayout) self).$init(context, attrs, defStyleAttr, defStyleRes);
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).dispatchFocusListeners = context;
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function2;)V */
    public static void a(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).dispatchFocusListeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** getTabFocusHandler()Ls4/j; */
    public static Object getTabFocusHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).tabFocusHandler;
        return o0;
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).dispatchFocusListeners;
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) oA2).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    previouslyFocusedRect = ((api.java.util.Iterator) oA2).next();
                    previouslyFocusedRect = bridge.Runtime.cast(previouslyFocusedRect, api.kotlin.jvm.functions.Function2.class);
                    o0 = api.java.lang.Boolean.valueOf(gainFocus);
                    i1 = ((api.android.view.View) self).isEnabled();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function2) previouslyFocusedRect).invoke(o0, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** requestFocus(ILandroid/graphics/Rect;)Z */
    public static int requestFocus(Object self, int direction, Object previouslyFocusedRect) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).tabFocusHandler;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.s4.TvTabFocusHandler) o0).getHasFocus();
                    if (i0 != 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o0).requestFocus();
                    direction = 1;
                    block = 8; continue;
                case 7:
                    direction = ((api.android.view.View) self).$parent$requestFocus(direction, previouslyFocusedRect);
                case 8:
                    return direction;
                case 9:
                    direction = ((api.android.view.View) self).$parent$requestFocus(direction, previouslyFocusedRect);
                    return direction;
            }
        }
    }

    /** setTabFocusHandler(Ls4/j;)V */
    public static void setTabFocusHandler(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) self).tabFocusHandler = arg1;
        return;
    }
}
