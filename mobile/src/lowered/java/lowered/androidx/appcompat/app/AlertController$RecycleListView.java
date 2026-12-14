package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AlertController$RecycleListView */
public final class AlertController$RecycleListView {
    public int mPaddingBottomNoButtons;
    public int mPaddingTopNoTitle;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertController$RecycleListView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.android.widget.ListView) self).$init(arg1, arg2);
        o0 = api.androidx.appcompat.R$styleable.RecycleListView;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        iA2 = api.androidx.appcompat.R$styleable.RecycleListView_paddingBottomNoButtons;
        i0 = -1;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(iA2, i0);
        ((api.androidx.appcompat.app.AlertController$RecycleListView) self).mPaddingBottomNoButtons = iA2;
        iA2 = api.androidx.appcompat.R$styleable.RecycleListView_paddingTopNoTitle;
        iA1 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(iA2, i0);
        ((api.androidx.appcompat.app.AlertController$RecycleListView) self).mPaddingTopNoTitle = iA1;
        return;
    }

    /** setHasDecor(ZZ)V */
    public static void setHasDecor(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    if (arg1 != 0) { block = 9; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.view.View) self).getPaddingTop();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.appcompat.app.AlertController$RecycleListView) self).mPaddingTopNoTitle;
                case 5:
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.android.view.View) self).getPaddingBottom();
                    block = 8; continue;
                case 7:
                    arg2 = ((api.androidx.appcompat.app.AlertController$RecycleListView) self).mPaddingBottomNoButtons;
                case 8:
                    ((api.android.view.View) self).setPadding(i0, arg1, i1, arg2);
                case 9:
                    return;
            }
        }
    }
}
