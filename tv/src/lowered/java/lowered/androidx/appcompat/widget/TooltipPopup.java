package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.TooltipPopup */
public final class TooltipPopup {
    public static final String TAG = "TooltipPopup";
    /** Landroid/view/View; */
    public Object mContentView;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/view/WindowManager$LayoutParams; */
    public Object mLayoutParams;
    /** Landroid/widget/TextView; */
    public Object mMessageView;
    /** [I */
    public int[] mTmpAnchorPos;
    /** [I */
    public int[] mTmpAppPos;
    /** Landroid/graphics/Rect; */
    public Object mTmpDisplayFrame;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.view.WindowManager$LayoutParams.$allocate();
        ((api.android.view.WindowManager$LayoutParams) o0).$init();
        ((api.androidx.appcompat.widget.TooltipPopup) self).mLayoutParams = o0;
        o1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o1).$init();
        ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpDisplayFrame = o1;
        i1 = 2;
        o2 = new int[i1];
        ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAnchorPos = o2;
        o1 = new int[i1];
        ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAppPos = o1;
        ((api.androidx.appcompat.widget.TooltipPopup) self).mContext = arg1;
        o1 = api.android.view.LayoutInflater.from(arg1);
        i2 = api.androidx.appcompat.R$layout.abc_tooltip;
        i3 = 0;
        o3 = null;
        o1 = ((api.android.view.LayoutInflater) o1).inflate(i2, o3);
        ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView = o1;
        i2 = api.androidx.appcompat.R$id.message;
        o1 = ((api.android.view.View) o1).findViewById(i2);
        o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
        ((api.androidx.appcompat.widget.TooltipPopup) self).mMessageView = o1;
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.android.view.WindowManager$LayoutParams) o0).setTitle(o1);
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        ((api.android.view.WindowManager$LayoutParams) o0).packageName = arg1;
        iA1 = 1002;
        ((api.android.view.WindowManager$LayoutParams) o0).type = iA1;
        iA1 = -2;
        ((api.android.view.WindowManager$LayoutParams) o0).width = iA1;
        ((api.android.view.WindowManager$LayoutParams) o0).height = iA1;
        iA1 = -3;
        ((api.android.view.WindowManager$LayoutParams) o0).format = iA1;
        iA1 = api.androidx.appcompat.R$style.Animation_AppCompat_Tooltip;
        ((api.android.view.WindowManager$LayoutParams) o0).windowAnimations = iA1;
        iA1 = 24;
        ((api.android.view.WindowManager$LayoutParams) o0).flags = iA1;
        return;
    }

    /** computePosition(Landroid/view/View;IIZLandroid/view/WindowManager$LayoutParams;)V */
    public static void computePosition(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getApplicationWindowToken();
                    ((api.android.view.WindowManager$LayoutParams) arg5).token = o0;
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    i1 = api.androidx.appcompat.R$dimen.tooltip_precise_anchor_threshold;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i1);
                    i1 = ((api.android.view.View) arg1).getWidth();
                    if (i1 < i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.android.view.View) arg1).getWidth();
                    arg2 = arg2 / 2;
                case 3:
                    i1 = ((api.android.view.View) arg1).getHeight();
                    i2 = 0;
                    o2 = null;
                    if (i1 < i0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    i1 = api.androidx.appcompat.R$dimen.tooltip_precise_anchor_extra_offset;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i1);
                    i1 = arg3 + i0;
                    arg3 = arg3 - i0;
                    block = 6; continue;
                case 5:
                    i1 = ((api.android.view.View) arg1).getHeight();
                    arg3 = i2;
                case 6:
                    i0 = 49;
                    ((api.android.view.WindowManager$LayoutParams) arg5).gravity = i0;
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    i3 = api.androidx.appcompat.R$dimen.tooltip_y_offset_touch;
                    block = 9; continue;
                case 8:
                    i3 = api.androidx.appcompat.R$dimen.tooltip_y_offset_non_touch;
                case 9:
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i3);
                    o3 = api.androidx.appcompat.widget.TooltipPopup.getAppRootView(arg1);
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    arg1 = "TooltipPopup";
                    oA2 = "Cannot find app view";
                    api.io.sentry.android.core.w0.d(arg1, oA2);
                    return;
                case 11:
                    o4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpDisplayFrame;
                    ((api.android.view.View) o3).getWindowVisibleDisplayFrame(o4);
                    o4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpDisplayFrame;
                    i5 = ((api.android.graphics.Rect) o4).left;
                    if (i5 >= 0) { block = 17; continue; }
                case 12:
                    i4 = ((api.android.graphics.Rect) o4).top;
                    if (i4 >= 0) { block = 17; continue; }
                case 13:
                    o4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    o4 = ((api.android.content.Context) o4).getResources();
                    o5 = "dimen";
                    o6 = "android";
                    o7 = "status_bar_height";
                    i5 = ((api.android.content.res.Resources) o4).getIdentifier(o7, o5, o6);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    i5 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    block = 16; continue;
                case 15:
                    i5 = i2;
                case 16:
                    o4 = ((api.android.content.res.Resources) o4).getDisplayMetrics();
                    o6 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpDisplayFrame;
                    i7 = ((api.android.util.DisplayMetrics) o4).widthPixels;
                    i4 = ((api.android.util.DisplayMetrics) o4).heightPixels;
                    ((api.android.graphics.Rect) o6).set(i2, i5, i7, i4);
                case 17:
                    o4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAppPos;
                    ((api.android.view.View) o3).getLocationOnScreen(o4);
                    o4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAnchorPos;
                    ((api.android.view.View) arg1).getLocationOnScreen(o4);
                    arg1 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAnchorPos;
                    i4 = ((int[]) arg1)[i2];
                    o5 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAppPos;
                    i6 = ((int[]) o5)[i2];
                    i4 = i4 - i6;
                    ((int[]) arg1)[i2] = i4;
                    i6 = 1;
                    i7 = ((int[]) arg1)[i6];
                    i5 = ((int[]) o5)[i6];
                    i7 = i7 - i5;
                    ((int[]) arg1)[i6] = i7;
                    i4 = i4 + arg2;
                    iA1 = ((api.android.view.View) o3).getWidth();
                    iA1 = iA1 / 2;
                    i4 = i4 - iA1;
                    ((api.android.view.WindowManager$LayoutParams) arg5).x = i4;
                    iA1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i2);
                    oA2 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView;
                    ((api.android.view.View) oA2).measure(iA1, iA1);
                    arg1 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView;
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    oA2 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpAnchorPos;
                    arg2 = ((int[]) oA2)[i6];
                    arg3 = arg3 + arg2;
                    arg3 = arg3 - i0;
                    arg3 = arg3 - iA1;
                    arg2 = arg2 + i1;
                    arg2 = arg2 + i0;
                    if (arg4 == 0) { block = 21; continue; }
                case 18:
                    if (arg3 < 0) { block = 20; continue; }
                case 19:
                    ((api.android.view.WindowManager$LayoutParams) arg5).y = arg3;
                    block = 24; continue;
                case 20:
                    ((api.android.view.WindowManager$LayoutParams) arg5).y = arg2;
                    block = 24; continue;
                case 21:
                    iA1 = iA1 + arg2;
                    oA4 = ((api.androidx.appcompat.widget.TooltipPopup) self).mTmpDisplayFrame;
                    arg4 = ((api.android.graphics.Rect) oA4).height();
                    if (iA1 > arg4) { block = 23; continue; }
                case 22:
                    ((api.android.view.WindowManager$LayoutParams) arg5).y = arg2;
                    block = 24; continue;
                case 23:
                    ((api.android.view.WindowManager$LayoutParams) arg5).y = arg3;
                case 24:
                    return;
            }
        }
    }

    /** getAppRootView(Landroid/view/View;)Landroid/view/View; */
    public static Object getAppRootView(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getRootView();
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    i2 = (o1 instanceof api.android.view.WindowManager$LayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.android.view.WindowManager$LayoutParams.class);
                    i1 = ((api.android.view.WindowManager$LayoutParams) o1).type;
                    i2 = 2;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    arg1 = ((api.android.view.View) arg1).getContext();
                case 4:
                    i1 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    i1 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    return arg1;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 4; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.TooltipPopup) self).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    o1 = "window";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.WindowManager.class);
                    o1 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView;
                    ((api.android.view.ViewManager) o0).removeView(o1);
                    return;
            }
        }
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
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

    /** show(Landroid/view/View;IIZLjava/lang/CharSequence;)V */
    public static void show(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.TooltipPopup) self).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.TooltipPopup) self).hide();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.TooltipPopup) self).mMessageView;
                    ((api.android.widget.TextView) o0).setText(arg5);
                    o6 = ((api.androidx.appcompat.widget.TooltipPopup) self).mLayoutParams;
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    ((api.androidx.appcompat.widget.TooltipPopup) o1).computePosition(o2, i3, i4, i5, o6);
                    arg1 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContext;
                    oA2 = "window";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.WindowManager.class);
                    oA2 = ((api.androidx.appcompat.widget.TooltipPopup) self).mContentView;
                    oA3 = ((api.androidx.appcompat.widget.TooltipPopup) self).mLayoutParams;
                    ((api.android.view.ViewManager) arg1).addView(oA2, oA3);
                    return;
            }
        }
    }
}
