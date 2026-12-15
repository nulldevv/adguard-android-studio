package lowered.com.google.android.material.navigationrail;

/** NavigationRailItemView.java (com.google.android.material.navigationrail.NavigationRailItemView) */
public final class NavigationRailItemView {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).$init(arg1);
        return;
    }

    /** getItemDefaultMarginResId()I */
    public static int getItemDefaultMarginResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$dimen.mtrl_navigation_rail_icon_margin;
        return i0;
    }

    /** getItemLayoutResId()I */
    public static int getItemLayoutResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$layout.mtrl_navigation_rail_item;
        return i0;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg2);
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    arg1 = api.java.lang.Math.max(arg2, arg1);
                    arg2 = ((api.android.view.View) self).getMeasuredWidthAndState();
                    ((api.android.view.View) self).setMeasuredDimension(arg2, arg1);
                case 2:
                    return;
            }
        }
    }
}
