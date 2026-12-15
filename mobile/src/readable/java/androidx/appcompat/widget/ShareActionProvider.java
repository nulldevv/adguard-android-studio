package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.string;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener;
import androidx.appcompat.widget.ShareActionProvider$OnShareTargetSelectedListener;
import androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy;
import androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener;
import androidx.core.view.ActionProvider;

public class ShareActionProvider extends ActionProvider {
    private static final int DEFAULT_INITIAL_ACTIVITY_COUNT = 4;
    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME = "share_history.xml";
    final Context mContext;
    private int mMaxShownActivityCount = 4;
    private ActivityChooserModel$OnChooseActivityListener mOnChooseActivityListener;
    private final ShareActionProvider$ShareMenuItemOnMenuItemClickListener mOnMenuItemClickListener = new ShareActionProvider$ShareMenuItemOnMenuItemClickListener(this);
    ShareActionProvider$OnShareTargetSelectedListener mOnShareTargetSelectedListener;
    String mShareHistoryFileName = "share_history.xml";

    public ShareActionProvider(Context mContext) {
        super(mContext);
        this.mContext = mContext;
    }

    private void setActivityChooserPolicyIfNeeded() {
        if (this.mOnShareTargetSelectedListener != null) {
            if (this.mOnChooseActivityListener == null) {
                this.mOnChooseActivityListener = new ShareActionProvider$ShareActivityChooserModelPolicy(this);
            }

            ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName).setOnChooseActivityListener(this.mOnChooseActivityListener);
        }
    }

    public boolean hasSubMenu() {
        return true;
    }

    public View onCreateActionView() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.mContext);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName));
        }

        TypedValue typedValue = new TypedValue();
        this.mContext.getTheme().resolveAttribute(attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.getDrawable(this.mContext, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel activityChooserModel = ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName);
        PackageManager packageManager = this.mContext.getPackageManager();
        int activityCount = activityChooserModel.getActivityCount();
        int number = Math.min(activityCount, this.mMaxShownActivityCount);

        for (int index = 0; index < number; index++) {
            ResolveInfo activity = activityChooserModel.getActivity(index);
            subMenu.add(0, index, index, activity.loadLabel(packageManager)).setIcon(activity.loadIcon(packageManager)).setOnMenuItemClickListener(this.mOnMenuItemClickListener);
        }

        if (number < activityCount) {
            SubMenu subMenu2 = subMenu.addSubMenu(0, number, number, this.mContext.getString(string.abc_activity_chooser_view_see_all));

            for (int index2 = 0; index2 < activityCount; index2++) {
                ResolveInfo activity2 = activityChooserModel.getActivity(index2);
                subMenu2.add(0, index2, index2, activity2.loadLabel(packageManager)).setIcon(activity2.loadIcon(packageManager)).setOnMenuItemClickListener(this.mOnMenuItemClickListener);
            }
        }
    }

    public void setOnShareTargetSelectedListener(ShareActionProvider$OnShareTargetSelectedListener mOnShareTargetSelectedListener) {
        this.mOnShareTargetSelectedListener = mOnShareTargetSelectedListener;
        this.setActivityChooserPolicyIfNeeded();
    }

    public void setShareHistoryFileName(String mShareHistoryFileName) {
        this.mShareHistoryFileName = mShareHistoryFileName;
        this.setActivityChooserPolicyIfNeeded();
    }

    public void setShareIntent(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                this.updateIntent(intent);
            }
        }

        ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName).setIntent(intent);
    }

    public void updateIntent(Intent intent) {
        intent.addFlags(134742016);
    }
}
