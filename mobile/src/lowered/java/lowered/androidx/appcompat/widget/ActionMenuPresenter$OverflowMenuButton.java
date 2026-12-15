package lowered.androidx.appcompat.widget;

/** ActionMenuPresenter.java (androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) */
public final class ActionMenuPresenter$OverflowMenuButton {
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActionMenuPresenter;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) self).this$0 = arg1;
        i0 = 0;
        o0 = null;
        i1 = api.androidx.appcompat.R$attr.actionOverflowButtonStyle;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg2, o0, i1);
        iA2 = 1;
        ((api.android.view.View) self).setClickable(iA2);
        ((api.android.view.View) self).setFocusable(iA2);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) self).setVisibility(i0);
        ((api.android.view.View) self).setEnabled(iA2);
        arg2 = ((api.android.view.View) self).getContentDescription();
        api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, arg2);
        arg2 = api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1.$allocate();
        ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) arg2).$init(self, self, arg1);
        ((api.android.view.View) self).setOnTouchListener(arg2);
        return;
    }

    /** needsDividerAfter()Z */
    public static int needsDividerAfter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** needsDividerBefore()Z */
    public static int needsDividerBefore(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** performClick()Z */
    public static int performClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$performClick();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).playSoundEffect(i0);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) self).this$0;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).showOverflowMenu();
                    return i1;
            }
        }
    }

    /** setFrame(IIII)Z */
    public static int setFrame(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.widget.ImageView) self).$parent$setFrame(arg1, arg2, arg3, arg4);
                    oA2 = ((api.android.widget.ImageView) self).getDrawable();
                    oA3 = ((api.android.view.View) self).getBackground();
                    if (oA2 == null) { block = 3; continue; }
                case 1:
                    if (oA3 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.android.view.View) self).getWidth();
                    arg4 = ((api.android.view.View) self).getHeight();
                    i0 = api.java.lang.Math.max(arg2, arg4);
                    i0 = i0 / 2;
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    arg2 = arg2 + i1;
                    arg2 = arg2 / 2;
                    arg4 = arg4 + i2;
                    arg4 = arg4 / 2;
                    i1 = arg2 - i0;
                    i2 = arg4 - i0;
                    arg2 = arg2 + i0;
                    arg4 = arg4 + i0;
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(oA3, i1, i2, arg2, arg4);
                case 3:
                    return arg1;
            }
        }
    }
}
