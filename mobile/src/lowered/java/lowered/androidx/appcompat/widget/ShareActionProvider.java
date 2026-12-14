package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ShareActionProvider */
public final class ShareActionProvider {
    public static final int DEFAULT_INITIAL_ACTIVITY_COUNT = 4;
    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME = "share_history.xml";
    /** Landroid/content/Context; */
    public Object mContext;
    public int mMaxShownActivityCount;
    /** Landroidx/appcompat/widget/ActivityChooserModel$OnChooseActivityListener; */
    public Object mOnChooseActivityListener;
    /** Landroidx/appcompat/widget/ShareActionProvider$ShareMenuItemOnMenuItemClickListener; */
    public Object mOnMenuItemClickListener;
    /** Landroidx/appcompat/widget/ShareActionProvider$OnShareTargetSelectedListener; */
    public Object mOnShareTargetSelectedListener;
    public String mShareHistoryFileName;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.core.view.ActionProvider) self).$init(arg1);
        i0 = 4;
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mMaxShownActivityCount = i0;
        o0 = api.androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener.$allocate();
        ((api.androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener) o0).$init(self);
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnMenuItemClickListener = o0;
        o0 = "share_history.xml";
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName = o0;
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext = arg1;
        return;
    }

    /** setActivityChooserPolicyIfNeeded()V */
    public static void setActivityChooserPolicyIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnShareTargetSelectedListener;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnChooseActivityListener;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy.$allocate();
                    ((api.androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy) o0).$init(self);
                    ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnChooseActivityListener = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName;
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel.get(o0, o1);
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnChooseActivityListener;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).setOnChooseActivityListener(o1);
                    return;
            }
        }
    }

    /** hasSubMenu()Z */
    public static int hasSubMenu(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onCreateActionView()Landroid/view/View; */
    public static Object onCreateActionView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ActivityChooserView.$allocate();
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).$init(o1);
                    i1 = ((api.android.view.View) o0).isInEditMode();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o2 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName;
                    o1 = api.androidx.appcompat.widget.ActivityChooserModel.get(o1, o2);
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).setActivityChooserModel(o1);
                case 2:
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    o2 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o2 = ((api.android.content.Context) o2).getTheme();
                    i3 = api.androidx.appcompat.R$attr.actionModeShareDrawable;
                    i4 = 1;
                    ((api.android.content.res.Resources$Theme) o2).resolveAttribute(i3, o1, i4);
                    o2 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    i1 = ((api.android.util.TypedValue) o1).resourceId;
                    o1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o2, i1);
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).setExpandActivityOverflowButtonDrawable(o1);
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).setProvider(self);
                    i1 = api.androidx.appcompat.R$string.abc_shareactionprovider_share_with_application;
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).setDefaultActionButtonContentDescription(i1);
                    i1 = api.androidx.appcompat.R$string.abc_shareactionprovider_share_with;
                    ((api.androidx.appcompat.widget.ActivityChooserView) o0).setExpandActivityOverflowButtonContentDescription(i1);
                    return o0;
            }
        }
    }

    /** onPrepareSubMenu(Landroid/view/SubMenu;)V */
    public static void onPrepareSubMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.Menu) arg1).clear();
                    o0 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName;
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel.get(o0, o1);
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    i2 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivityCount();
                    i3 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mMaxShownActivityCount;
                    i3 = api.java.lang.Math.min(i2, i3);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 1:
                    if (i5 >= i3) { block = 3; continue; }
                case 2:
                    o6 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivity(i5);
                    o7 = ((api.android.content.pm.ResolveInfo) o6).loadLabel(o1);
                    o7 = ((api.android.view.Menu) arg1).add(i4, i5, i5, o7);
                    o6 = ((api.android.content.pm.ResolveInfo) o6).loadIcon(o1);
                    o6 = ((api.android.view.MenuItem) o7).setIcon(o6);
                    o7 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnMenuItemClickListener;
                    ((api.android.view.MenuItem) o6).setOnMenuItemClickListener(o7);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    if (i3 >= i2) { block = 7; continue; }
                case 4:
                    o5 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    i6 = api.androidx.appcompat.R$string.abc_activity_chooser_view_see_all;
                    o5 = ((api.android.content.Context) o5).getString(i6);
                    arg1 = ((api.android.view.Menu) arg1).addSubMenu(i4, i3, i3, o5);
                    i3 = i4;
                case 5:
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    o5 = ((api.androidx.appcompat.widget.ActivityChooserModel) o0).getActivity(i3);
                    o6 = ((api.android.content.pm.ResolveInfo) o5).loadLabel(o1);
                    o6 = ((api.android.view.Menu) arg1).add(i4, i3, i3, o6);
                    o5 = ((api.android.content.pm.ResolveInfo) o5).loadIcon(o1);
                    o5 = ((api.android.view.MenuItem) o6).setIcon(o5);
                    o6 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnMenuItemClickListener;
                    ((api.android.view.MenuItem) o5).setOnMenuItemClickListener(o6);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** setOnShareTargetSelectedListener(Landroidx/appcompat/widget/ShareActionProvider$OnShareTargetSelectedListener;)V */
    public static void setOnShareTargetSelectedListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mOnShareTargetSelectedListener = arg1;
        ((api.androidx.appcompat.widget.ShareActionProvider) self).setActivityChooserPolicyIfNeeded();
        return;
    }

    /** setShareHistoryFileName(Ljava/lang/String;)V */
    public static void setShareHistoryFileName(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName = arg1;
        ((api.androidx.appcompat.widget.ShareActionProvider) self).setActivityChooserPolicyIfNeeded();
        return;
    }

    /** setShareIntent(Landroid/content/Intent;)V */
    public static void setShareIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) arg1).getAction();
                    o1 = "android.intent.action.SEND";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = "android.intent.action.SEND_MULTIPLE";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ShareActionProvider) self).updateIntent(arg1);
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mContext;
                    o1 = ((api.androidx.appcompat.widget.ShareActionProvider) self).mShareHistoryFileName;
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel.get(o0, o1);
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).setIntent(arg1);
                    return;
            }
        }
    }

    /** updateIntent(Landroid/content/Intent;)V */
    public static void updateIntent(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x8080000;
        ((api.android.content.Intent) arg1).addFlags(i0);
        return;
    }
}
