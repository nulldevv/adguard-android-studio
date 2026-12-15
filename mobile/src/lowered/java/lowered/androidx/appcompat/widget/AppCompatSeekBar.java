package lowered.androidx.appcompat.widget;

/** AppCompatSeekBar.java (androidx.appcompat.widget.AppCompatSeekBar) */
public final class AppCompatSeekBar {
    /** Landroidx/appcompat/widget/AppCompatSeekBarHelper; */
    public Object mAppCompatSeekBarHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatSeekBar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.seekBarStyle;
        ((api.androidx.appcompat.widget.AppCompatSeekBar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.SeekBar) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatSeekBarHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatSeekBar) self).mAppCompatSeekBarHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$drawableStateChanged();
        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBar) self).mAppCompatSeekBarHelper;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) o0).drawableStateChanged();
        return;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$jumpDrawablesToCurrentState();
        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBar) self).mAppCompatSeekBarHelper;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) o0).jumpDrawablesToCurrentState();
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.android.view.View) self).$parent$onDraw(arg1);
                        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBar) self).mAppCompatSeekBarHelper;
                        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) o0).drawTickMarks(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
