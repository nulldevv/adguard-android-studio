package androidx.appcompat.widget;

/** ShareActionProvider.java */
class ShareActionProvider$ShareActivityChooserModelPolicy implements androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener {
    final androidx.appcompat.widget.ShareActionProvider this$0;

    public ShareActionProvider$ShareActivityChooserModelPolicy(androidx.appcompat.widget.ShareActionProvider shareActionProvider) {
        this.this$0 = shareActionProvider;
    }

    public boolean onChooseActivity(androidx.appcompat.widget.ActivityChooserModel activityChooserModel, android.content.Intent intent) {
        androidx.appcompat.widget.ShareActionProvider shareActionProvider = this.this$0;
        androidx.appcompat.widget.ShareActionProvider$OnShareTargetSelectedListener onShareTargetSelectedListener = shareActionProvider.mOnShareTargetSelectedListener;
        if (onShareTargetSelectedListener == null) {
            return false;
        }
        onShareTargetSelectedListener.onShareTargetSelected(shareActionProvider, intent);
        return false;
    }
}
