package lowered.androidx.appcompat.widget;

/** AppCompatRatingBar.java (androidx.appcompat.widget.AppCompatRatingBar) */
public final class AppCompatRatingBar {
    /** Landroidx/appcompat/widget/AppCompatProgressBarHelper; */
    public Object mAppCompatProgressBarHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatRatingBar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.ratingBarStyle;
        ((api.androidx.appcompat.widget.AppCompatRatingBar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.RatingBar) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatProgressBarHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatRatingBar) self).mAppCompatProgressBarHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.android.widget.RatingBar) self).$parent$onMeasure(arg1, arg2);
                        oA2 = ((api.androidx.appcompat.widget.AppCompatRatingBar) self).mAppCompatProgressBarHelper;
                        oA2 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) oA2).getSampleTile();
                        if (oA2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.android.graphics.Bitmap) oA2).getWidth();
                        i0 = ((api.android.widget.RatingBar) self).getNumStars();
                        arg2 = arg2 * i0;
                        i0 = 0;
                        o0 = null;
                        arg1 = api.android.view.View.resolveSizeAndState(arg2, arg1, i0);
                        arg2 = ((api.android.view.View) self).getMeasuredHeight();
                        ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
