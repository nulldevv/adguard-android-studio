package lowered.androidx.core.widget;

/** androidx.core.widget.ContentLoadingProgressBar */
public final class ContentLoadingProgressBar {
    public static final int MIN_DELAY_MS = 500;
    public static final int MIN_SHOW_TIME_MS = 500;
    /** Ljava/lang/Runnable; */
    public Object mDelayedHide;
    /** Ljava/lang/Runnable; */
    public Object mDelayedShow;
    public boolean mDismissed;
    public boolean mPostedHide;
    public boolean mPostedShow;
    public long mStartTime;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        i0 = 0;
        o0 = null;
        ((api.android.widget.ProgressBar) self).$init(arg1, arg2, i0);
        lA1 = -1L;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mStartTime = lA1;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedHide = i0;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedShow = i0;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDismissed = i0;
        arg1 = api.androidx.core.widget.a.$allocate();
        ((api.androidx.core.widget.a) arg1).$init(self);
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedHide = arg1;
        arg1 = api.androidx.core.widget.b.$allocate();
        ((api.androidx.core.widget.b) arg1).$init(self);
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedShow = arg1;
        return;
    }

    /** a(Landroidx/core/widget/ContentLoadingProgressBar;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.androidx.core.widget.ContentLoadingProgressBar) arg1).showOnUiThread();
        return;
    }

    /** b(Landroidx/core/widget/ContentLoadingProgressBar;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.androidx.core.widget.ContentLoadingProgressBar) arg1).hideOnUiThread();
        return;
    }

    /** c(Landroidx/core/widget/ContentLoadingProgressBar;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.androidx.core.widget.ContentLoadingProgressBar) arg1).lambda$new$1();
        return;
    }

    /** d(Landroidx/core/widget/ContentLoadingProgressBar;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.androidx.core.widget.ContentLoadingProgressBar) arg1).lambda$new$0();
        return;
    }

    /** hideOnUiThread()V */
    public static void hideOnUiThread(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDismissed = i0;
                    o1 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedShow;
                    ((api.android.view.View) self).removeCallbacks(o1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedShow = i1;
                    l1 = api.java.lang.System.currentTimeMillis();
                    l3 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mStartTime;
                    l1 = l1 - l3;
                    l5 = 500L;
                    i7 = Long.compare(l1, l5);
                    if (i7 >= 0) { block = 5; continue; }
                case 1:
                    l7 = -1L;
                    i3 = Long.compare(l3, l7);
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i3 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedHide;
                    if (i3 != 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedHide;
                    l5 = l5 - l1;
                    ((api.android.view.View) self).postDelayed(o3, l5);
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedHide = i0;
                    block = 6; continue;
                case 5:
                    i0 = 8;
                    ((api.android.view.View) self).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** lambda$new$0()V */
    public static void lambda$new$0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedHide = i0;
        l0 = -1L;
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).mStartTime = l0;
        i0 = 8;
        ((api.android.view.View) self).setVisibility(i0);
        return;
    }

    /** lambda$new$1()V */
    public static void lambda$new$1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedShow = i0;
                    i1 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDismissed;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mStartTime = l1;
                    ((api.android.view.View) self).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** removeCallbacks()V */
    public static void removeCallbacks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedHide;
        ((api.android.view.View) self).removeCallbacks(o0);
        o0 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedShow;
        ((api.android.view.View) self).removeCallbacks(o0);
        return;
    }

    /** showOnUiThread()V */
    public static void showOnUiThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -1L;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mStartTime = l0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDismissed = i0;
                    o1 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedHide;
                    ((api.android.view.View) self).removeCallbacks(o1);
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedHide = i0;
                    i0 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedShow;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.widget.ContentLoadingProgressBar) self).mDelayedShow;
                    l1 = 500L;
                    ((api.android.view.View) self).postDelayed(o0, l1);
                    i0 = 1;
                    ((api.androidx.core.widget.ContentLoadingProgressBar) self).mPostedShow = i0;
                case 2:
                    return;
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.widget.d.$allocate();
        ((api.androidx.core.widget.d) o0).$init(self);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.widget.ProgressBar) self).$parent$onAttachedToWindow();
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).removeCallbacks();
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.android.widget.ProgressBar) self).$parent$onDetachedFromWindow();
        ((api.androidx.core.widget.ContentLoadingProgressBar) self).removeCallbacks();
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.widget.c.$allocate();
        ((api.androidx.core.widget.c) o0).$init(self);
        ((api.android.view.View) self).post(o0);
        return;
    }
}
