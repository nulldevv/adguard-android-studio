package androidx.appcompat.widget;

/** ActivityChooserView.java */
class ActivityChooserView$Callbacks implements android.widget.AdapterView.OnItemClickListener, android.view.View.OnClickListener, android.view.View.OnLongClickListener, android.widget.PopupWindow.OnDismissListener {
    final androidx.appcompat.widget.ActivityChooserView this$0;

    public ActivityChooserView$Callbacks(androidx.appcompat.widget.ActivityChooserView activityChooserView) {
        this.this$0 = activityChooserView;
    }

    private void notifyOnDismissListener() {
        androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
        android.widget.PopupWindow.OnDismissListener onDismissListener = activityChooserView.mOnDismissListener;
        if (onDismissListener == null) {
            return;
        }
        onDismissListener.onDismiss();
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
        android.widget.FrameLayout frameLayout = activityChooserView.mDefaultActivityButton;
        if (view != frameLayout) {
            android.widget.FrameLayout frameLayout2 = activityChooserView.mExpandActivityOverflowButton;
            if (view != frameLayout2) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
                throw illegalArgumentException;
            }
            activityChooserView.mIsSelectingDefaultActivity = false;
            int value = activityChooserView.mInitialActivityCount;
            activityChooserView.showPopupUnchecked(value);
            return;
        }
        activityChooserView.dismissPopup();
        androidx.appcompat.widget.ActivityChooserView activityChooserView2 = this.this$0;
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter = activityChooserView2.mAdapter;
        android.content.pm.ResolveInfo resolveInfo = activityChooserViewAdapter.getDefaultActivity();
        androidx.appcompat.widget.ActivityChooserView activityChooserView3 = this.this$0;
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter2 = activityChooserView3.mAdapter;
        androidx.appcompat.widget.ActivityChooserModel activityChooserModel = activityChooserViewAdapter2.getDataModel();
        int value2 = activityChooserModel.getActivityIndex(resolveInfo);
        androidx.appcompat.widget.ActivityChooserView activityChooserView4 = this.this$0;
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter3 = activityChooserView4.mAdapter;
        androidx.appcompat.widget.ActivityChooserModel activityChooserModel2 = activityChooserViewAdapter3.getDataModel();
        android.content.Intent intent = activityChooserModel2.chooseActivity(value2);
        if (intent == null) {
            return;
        }
        intent.addFlags(0x80000);
        androidx.appcompat.widget.ActivityChooserView activityChooserView5 = this.this$0;
        android.content.Context context = ((android.view.View) activityChooserView5).getContext();
        context.startActivity(intent);
    }

    public void onDismiss() {
        this.notifyOnDismissListener();
        androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
        androidx.core.view.ActionProvider actionProvider = activityChooserView.mProvider;
        if (actionProvider == null) {
            return;
        }
        actionProvider.subUiVisibilityChanged(false);
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        android.widget.Adapter adapter = adapterView.getAdapter();
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter = (androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) adapter;
        int value3 = activityChooserViewAdapter.getItemViewType(value);
        if (value3 == 0) {
            androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
            activityChooserView.dismissPopup();
            androidx.appcompat.widget.ActivityChooserView activityChooserView2 = this.this$0;
            boolean flag = activityChooserView2.mIsSelectingDefaultActivity;
            if (!flag) {
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter2 = activityChooserView2.mAdapter;
                boolean flag2 = activityChooserViewAdapter2.getShowDefaultActivity();
                if (!flag2) {
                    int value4 = (value + 1);
                    androidx.appcompat.widget.ActivityChooserView activityChooserView3 = this.this$0;
                    androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter3 = activityChooserView3.mAdapter;
                    androidx.appcompat.widget.ActivityChooserModel activityChooserModel = activityChooserViewAdapter3.getDataModel();
                    android.content.Intent intent = activityChooserModel.chooseActivity(value4);
                    if (intent == null) {
                        return;
                    }
                    intent.addFlags(0x80000);
                    androidx.appcompat.widget.ActivityChooserView activityChooserView4 = this.this$0;
                    android.content.Context context = ((android.view.View) activityChooserView4).getContext();
                    context.startActivity(intent);
                    return;
                }
                androidx.appcompat.widget.ActivityChooserView activityChooserView5 = this.this$0;
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter4 = activityChooserView5.mAdapter;
                androidx.appcompat.widget.ActivityChooserModel activityChooserModel2 = activityChooserViewAdapter4.getDataModel();
                android.content.Intent intent2 = activityChooserModel2.chooseActivity(value);
                if (intent2 == null) {
                    return;
                }
                intent2.addFlags(0x80000);
                androidx.appcompat.widget.ActivityChooserView activityChooserView6 = this.this$0;
                android.content.Context context2 = ((android.view.View) activityChooserView6).getContext();
                context2.startActivity(intent2);
                return;
            }
            if (value <= 0) {
                return;
            }
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter5 = activityChooserView2.mAdapter;
            androidx.appcompat.widget.ActivityChooserModel activityChooserModel3 = activityChooserViewAdapter5.getDataModel();
            activityChooserModel3.setDefaultActivity(value);
            return;
        }
        if (value3 != 1) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        androidx.appcompat.widget.ActivityChooserView activityChooserView7 = this.this$0;
        activityChooserView7.showPopupUnchecked(0x7fffffff);
    }

    public boolean onLongClick(android.view.View view) {
        androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
        android.widget.FrameLayout frameLayout = activityChooserView.mDefaultActivityButton;
        if (view != frameLayout) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter activityChooserViewAdapter = activityChooserView.mAdapter;
        int value = activityChooserViewAdapter.getCount();
        if (value <= 0) {
            return true;
        }
        androidx.appcompat.widget.ActivityChooserView activityChooserView2 = this.this$0;
        activityChooserView2.mIsSelectingDefaultActivity = true;
        int value2 = activityChooserView2.mInitialActivityCount;
        activityChooserView2.showPopupUnchecked(value2);
        return true;
    }
}
