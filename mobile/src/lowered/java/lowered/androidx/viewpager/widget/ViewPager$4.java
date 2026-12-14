package lowered.androidx.viewpager.widget;

/** androidx.viewpager.widget.ViewPager$4 */
public final class ViewPager$4 {
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    /** Landroidx/viewpager/widget/ViewPager; */
    public Object this$0;

    /** <init>(Landroidx/viewpager/widget/ViewPager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.ViewPager$4) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager$4) self).mTempRect = arg1;
        return;
    }

    /** onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onApplyWindowInsets(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.ViewCompat.onApplyWindowInsets(arg1, arg2);
                    iA2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).isConsumed();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg2 = ((api.androidx.viewpager.widget.ViewPager$4) self).mTempRect;
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetLeft();
                    ((api.android.graphics.Rect) arg2).left = i0;
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    ((api.android.graphics.Rect) arg2).top = i0;
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetRight();
                    ((api.android.graphics.Rect) arg2).right = i0;
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetBottom();
                    ((api.android.graphics.Rect) arg2).bottom = i0;
                    o0 = ((api.androidx.viewpager.widget.ViewPager$4) self).this$0;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.viewpager.widget.ViewPager$4) self).this$0;
                    o2 = ((api.android.view.ViewGroup) o2).getChildAt(i1);
                    o2 = api.androidx.core.view.ViewCompat.dispatchApplyWindowInsets(o2, arg1);
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetLeft();
                    i4 = ((api.android.graphics.Rect) arg2).left;
                    i3 = api.java.lang.Math.min(i3, i4);
                    ((api.android.graphics.Rect) arg2).left = i3;
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetTop();
                    i4 = ((api.android.graphics.Rect) arg2).top;
                    i3 = api.java.lang.Math.min(i3, i4);
                    ((api.android.graphics.Rect) arg2).top = i3;
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetRight();
                    i4 = ((api.android.graphics.Rect) arg2).right;
                    i3 = api.java.lang.Math.min(i3, i4);
                    ((api.android.graphics.Rect) arg2).right = i3;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetBottom();
                    i3 = ((api.android.graphics.Rect) arg2).bottom;
                    i2 = api.java.lang.Math.min(i2, i3);
                    ((api.android.graphics.Rect) arg2).bottom = i2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    i1 = ((api.android.graphics.Rect) arg2).top;
                    i2 = ((api.android.graphics.Rect) arg2).right;
                    iA2 = ((api.android.graphics.Rect) arg2).bottom;
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).replaceSystemWindowInsets(i0, i1, i2, iA2);
                    return arg1;
            }
        }
    }
}
