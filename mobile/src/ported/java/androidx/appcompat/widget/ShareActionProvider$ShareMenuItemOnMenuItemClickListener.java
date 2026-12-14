package androidx.appcompat.widget;

/** ShareActionProvider.java */
class ShareActionProvider$ShareMenuItemOnMenuItemClickListener implements android.view.MenuItem.OnMenuItemClickListener {
    final androidx.appcompat.widget.ShareActionProvider this$0;

    public ShareActionProvider$ShareMenuItemOnMenuItemClickListener(androidx.appcompat.widget.ShareActionProvider shareActionProvider) {
        this.this$0 = shareActionProvider;
    }

    public boolean onMenuItemClick(android.view.MenuItem menuItem) {
        androidx.appcompat.widget.ShareActionProvider shareActionProvider = this.this$0;
        android.content.Context context = shareActionProvider.mContext;
        String text = shareActionProvider.mShareHistoryFileName;
        androidx.appcompat.widget.ActivityChooserModel activityChooserModel = androidx.appcompat.widget.ActivityChooserModel.get(context, text);
        int value = menuItem.getItemId();
        android.content.Intent intent = activityChooserModel.chooseActivity(value);
        if (intent == null) {
            return true;
        }
        String text2 = intent.getAction();
        boolean flag = "android.intent.action.SEND".equals((Object) text2);
        if (flag) {
            androidx.appcompat.widget.ShareActionProvider shareActionProvider2 = this.this$0;
            shareActionProvider2.updateIntent(intent);
            androidx.appcompat.widget.ShareActionProvider shareActionProvider3 = this.this$0;
            android.content.Context context2 = shareActionProvider3.mContext;
            context2.startActivity(intent);
            return true;
        }
        boolean flag2 = "android.intent.action.SEND_MULTIPLE".equals((Object) text2);
        if (!flag2) {
            androidx.appcompat.widget.ShareActionProvider shareActionProvider4 = this.this$0;
            android.content.Context context3 = shareActionProvider4.mContext;
            context3.startActivity(intent);
            return true;
        }
        androidx.appcompat.widget.ShareActionProvider shareActionProvider5 = this.this$0;
        shareActionProvider5.updateIntent(intent);
        androidx.appcompat.widget.ShareActionProvider shareActionProvider6 = this.this$0;
        android.content.Context context4 = shareActionProvider6.mContext;
        context4.startActivity(intent);
        return true;
    }
}
