package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter */
public final class ActivityChooserView$ActivityChooserViewAdapter {
    public static final int ITEM_VIEW_TYPE_ACTIVITY = 0;
    public static final int ITEM_VIEW_TYPE_COUNT = 3;
    public static final int ITEM_VIEW_TYPE_FOOTER = 1;
    public static final int MAX_ACTIVITY_COUNT_DEFAULT = 4;
    public static final int MAX_ACTIVITY_COUNT_UNLIMITED = 2147483647;
    /** Landroidx/appcompat/widget/ActivityChooserModel; */
    public Object mDataModel;
    public boolean mHighlightDefaultActivity;
    public int mMaxActivityCount;
    public boolean mShowDefaultActivity;
    public boolean mShowFooterView;
    /** Landroidx/appcompat/widget/ActivityChooserView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0 = arg1;
        ((api.android.widget.BaseAdapter) self).$init();
        iA1 = 4;
        ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount = iA1;
        return;
    }

    /** getActivityCount()I */
    public static int getActivityCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
        i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivityCount();
        return i0;
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivityCount();
                    i1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) o1).getDefaultActivity();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i0 = i0 + -1;
                case 3:
                    i1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount;
                    i0 = api.java.lang.Math.min(i0, i1);
                    i1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowFooterView;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                case 5:
                    return i0;
            }
        }
    }

    /** getDataModel()Landroidx/appcompat/widget/ActivityChooserModel; */
    public static Object getDataModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
        return o0;
    }

    /** getDefaultActivity()Landroid/content/pm/ResolveInfo; */
    public static Object getDefaultActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getDefaultActivity();
        return o0;
    }

    /** getHistorySize()I */
    public static int getHistorySize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
        i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getHistorySize();
        return i0;
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getItemViewType(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = 1;
                    if (i0 != arg1) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getDefaultActivity();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg1 = arg1 + 1;
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel;
                    oA1 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivity(arg1);
                    return oA1;
            }
        }
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg1;
        return l0;
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowFooterView;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getCount();
                    i1 = 1;
                    i0 = i0 - i1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** getShowDefaultActivity()Z */
    public static int getShowDefaultActivity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity;
        return i0;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getItemViewType(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    if (i0 != i2) { block = 6; continue; }
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.view.View) arg2).getId();
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    oA1 = api.android.view.LayoutInflater.from(oA1);
                    iA2 = api.androidx.appcompat.R$layout.abc_activity_chooser_view_list_item;
                    arg2 = ((api.android.view.LayoutInflater) oA1).inflate(iA2, arg3, i1);
                    ((api.android.view.View) arg2).setId(i2);
                    arg1 = api.androidx.appcompat.R$id.title;
                    oA1 = ((api.android.view.View) arg2).findViewById(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.widget.TextView.class);
                    arg3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    arg3 = ((api.android.view.View) arg3).getContext();
                    i0 = api.androidx.appcompat.R$string.abc_activity_chooser_view_see_all;
                    arg3 = ((api.android.content.Context) arg3).getString(i0);
                    ((api.android.widget.TextView) oA1).setText(arg3);
                case 5:
                    return arg2;
                case 6:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.android.view.View) arg2).getId();
                    i3 = api.androidx.appcompat.R$id.list_item;
                    if (i0 == i3) { block = 10; continue; }
                case 9:
                    arg2 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    arg2 = ((api.android.view.View) arg2).getContext();
                    arg2 = api.android.view.LayoutInflater.from(arg2);
                    i0 = api.androidx.appcompat.R$layout.abc_activity_chooser_view_list_item;
                    arg2 = ((api.android.view.LayoutInflater) arg2).inflate(i0, arg3, i1);
                case 10:
                    arg3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    arg3 = ((api.android.view.View) arg3).getContext();
                    arg3 = ((api.android.content.Context) arg3).getPackageManager();
                    i0 = api.androidx.appcompat.R$id.icon;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getItem(arg1);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ResolveInfo.class);
                    o4 = ((api.android.content.pm.ResolveInfo) o3).loadIcon(arg3);
                    ((api.android.widget.ImageView) o0).setImageDrawable(o4);
                    i0 = api.androidx.appcompat.R$id.title;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    arg3 = ((api.android.content.pm.ResolveInfo) o3).loadLabel(arg3);
                    ((api.android.widget.TextView) o0).setText(arg3);
                    iA3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity;
                    if (iA3 == 0) { block = 14; continue; }
                case 11:
                    if (arg1 != 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mHighlightDefaultActivity;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) arg2).setActivated(i2);
                    block = 15; continue;
                case 14:
                    ((api.android.view.View) arg2).setActivated(i1);
                case 15:
                    return arg2;
            }
        }
    }

    /** getViewTypeCount()I */
    public static int getViewTypeCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = 3;
        return i0;
    }

    /** measureContentWidth()I */
    public static int measureContentWidth(Object self) throws Throwable {
        Object o1 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount;
                    i1 = 0x7fffffff;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount = i1;
                    i1 = 0;
                    o1 = null;
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i1, i1);
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i1, i1);
                    i4 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getCount();
                    i5 = 0;
                    o5 = null;
                    i6 = i1;
                    o7 = o5;
                case 1:
                    if (i1 >= i4) { block = 3; continue; }
                case 2:
                    o7 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).getView(i1, o7, o5);
                    ((api.android.view.View) o7).measure(i2, i3);
                    i8 = ((api.android.view.View) o7).getMeasuredWidth();
                    i6 = api.java.lang.Math.max(i6, i8);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount = i0;
                    return i6;
            }
        }
    }

    /** setDataModel(Landroidx/appcompat/widget/ActivityChooserModel;)V */
    public static void setDataModel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) o0).mAdapter;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDataModel();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    i1 = ((api.android.view.View) o1).isShown();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) o1).mModelDataSetObserver;
                    ((api.android.database.Observable) o0).unregisterObserver(o1);
                case 3:
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mDataModel = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    i0 = ((api.android.view.View) o0).isShown();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) o0).mModelDataSetObserver;
                    ((api.android.database.Observable) arg1).registerObserver(o0);
                case 6:
                    ((api.android.widget.BaseAdapter) self).notifyDataSetChanged();
                    return;
            }
        }
    }

    /** setMaxActivityCount(I)V */
    public static void setMaxActivityCount(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mMaxActivityCount = arg1;
                    ((api.android.widget.BaseAdapter) self).notifyDataSetChanged();
                case 2:
                    return;
            }
        }
    }

    /** setShowDefaultActivity(ZZ)V */
    public static void setShowDefaultActivity(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mHighlightDefaultActivity;
                    if (i0 == arg2) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowDefaultActivity = arg1;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mHighlightDefaultActivity = arg2;
                    ((api.android.widget.BaseAdapter) self).notifyDataSetChanged();
                case 3:
                    return;
            }
        }
    }

    /** setShowFooterView(Z)V */
    public static void setShowFooterView(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowFooterView;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) self).mShowFooterView = arg1;
                    ((api.android.widget.BaseAdapter) self).notifyDataSetChanged();
                case 2:
                    return;
            }
        }
    }
}
