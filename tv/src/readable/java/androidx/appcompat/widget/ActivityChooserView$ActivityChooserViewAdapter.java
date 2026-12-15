package androidx.appcompat.widget;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R.id;
import androidx.appcompat.R.layout;
import androidx.appcompat.R.string;

/** ActivityChooserView.java */
class ActivityChooserView$ActivityChooserViewAdapter extends BaseAdapter {
    private static final int ITEM_VIEW_TYPE_ACTIVITY = 0;
    private static final int ITEM_VIEW_TYPE_COUNT = 3;
    private static final int ITEM_VIEW_TYPE_FOOTER = 1;
    public static final int MAX_ACTIVITY_COUNT_DEFAULT = 4;
    public static final int MAX_ACTIVITY_COUNT_UNLIMITED = Integer.MAX_VALUE;
    private ActivityChooserModel mDataModel;
    private boolean mHighlightDefaultActivity;
    private int mMaxActivityCount;
    private boolean mShowDefaultActivity;
    private boolean mShowFooterView;
    final ActivityChooserView this$0;

    public ActivityChooserView$ActivityChooserViewAdapter(ActivityChooserView this$0) {
        this.this$0 = this$0;
        this.mMaxActivityCount = 4;
    }

    public int getActivityCount() {
        return this.mDataModel.getActivityCount();
    }

    public int getCount() {
        int activityCount = this.mDataModel.getActivityCount();
        int number = activityCount;
        if (!this.mShowDefaultActivity) {
            number = activityCount;
            if (this.mDataModel.getDefaultActivity() != null) {
                number = activityCount - 1;
            }
        }

        activityCount = Math.min(number, this.mMaxActivityCount);
        number = activityCount;
        if (this.mShowFooterView) {
            number = activityCount + 1;
        }

        return number;
    }

    public ActivityChooserModel getDataModel() {
        return this.mDataModel;
    }

    public ResolveInfo getDefaultActivity() {
        return this.mDataModel.getDefaultActivity();
    }

    public int getHistorySize() {
        return this.mDataModel.getHistorySize();
    }

    public Object getItem(int number) {
        int itemViewType = this.getItemViewType(number);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                return null;
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            itemViewType = number;
            if (!this.mShowDefaultActivity) {
                itemViewType = number;
                if (this.mDataModel.getDefaultActivity() != null) {
                    itemViewType = number + 1;
                }
            }

            return this.mDataModel.getActivity(itemViewType);
        }
    }

    public long getItemId(int number) {
        return number;
    }

    public int getItemViewType(int number) {
        return this.mShowFooterView && number == this.getCount() - 1 ? 1 : 0;
    }

    public boolean getShowDefaultActivity() {
        return this.mShowDefaultActivity;
    }

    public View getView(int number, View view, ViewGroup viewGroup) {
        int itemViewType = this.getItemViewType(number);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                throw new IllegalArgumentException();
            } else if (view != null && view.getId() == 1) {
                return view;
            } else {
                View view2 = LayoutInflater.from(this.this$0.getContext()).inflate(layout.abc_activity_chooser_view_list_item, viewGroup, false);
                view2.setId(1);
                ((TextView)view2.findViewById(id.title)).setText(this.this$0.getContext().getString(string.abc_activity_chooser_view_see_all));
                return view2;
            }
        } else {
            View view3;
            label37: {
                if (view != null) {
                    view3 = view;
                    if (view.getId() == id.list_item) {
                        break label37;
                    }
                }

                view3 = LayoutInflater.from(this.this$0.getContext()).inflate(layout.abc_activity_chooser_view_list_item, viewGroup, false);
            }

            PackageManager context = this.this$0.getContext().getPackageManager();
            ImageView imageView = (ImageView)view3.findViewById(id.icon);
            ResolveInfo resolveInfo = (ResolveInfo)this.getItem(number);
            imageView.setImageDrawable(resolveInfo.loadIcon(context));
            ((TextView)view3.findViewById(id.title)).setText(resolveInfo.loadLabel(context));
            if (this.mShowDefaultActivity && number == 0 && this.mHighlightDefaultActivity) {
                view3.setActivated(true);
            } else {
                view3.setActivated(false);
            }

            return view3;
        }
    }

    public int getViewTypeCount() {
        return 3;
    }

    public int measureContentWidth() {
        int mMaxActivityCount = this.mMaxActivityCount;
        this.mMaxActivityCount = Integer.MAX_VALUE;
        int number = 0;
        int number2 = MeasureSpec.makeMeasureSpec(0, 0);
        int number3 = MeasureSpec.makeMeasureSpec(0, 0);
        int count = this.getCount();
        int number4 = 0;

        for (View view = null; number < count; number++) {
            view = this.getView(number, view, null);
            view.measure(number2, number3);
            number4 = Math.max(number4, view.getMeasuredWidth());
        }

        this.mMaxActivityCount = mMaxActivityCount;
        return number4;
    }

    public void setDataModel(ActivityChooserModel mDataModel) {
        ActivityChooserModel dataModel = this.this$0.mAdapter.getDataModel();
        if (dataModel != null && this.this$0.isShown()) {
            dataModel.unregisterObserver(this.this$0.mModelDataSetObserver);
        }

        this.mDataModel = mDataModel;
        if (mDataModel != null && this.this$0.isShown()) {
            mDataModel.registerObserver(this.this$0.mModelDataSetObserver);
        }

        this.notifyDataSetChanged();
    }

    public void setMaxActivityCount(int mMaxActivityCount) {
        if (this.mMaxActivityCount != mMaxActivityCount) {
            this.mMaxActivityCount = mMaxActivityCount;
            this.notifyDataSetChanged();
        }
    }

    public void setShowDefaultActivity(boolean mShowDefaultActivity, boolean mHighlightDefaultActivity) {
        if (this.mShowDefaultActivity != mShowDefaultActivity || this.mHighlightDefaultActivity != mHighlightDefaultActivity) {
            this.mShowDefaultActivity = mShowDefaultActivity;
            this.mHighlightDefaultActivity = mHighlightDefaultActivity;
            this.notifyDataSetChanged();
        }
    }

    public void setShowFooterView(boolean mShowFooterView) {
        if (this.mShowFooterView != mShowFooterView) {
            this.mShowFooterView = mShowFooterView;
            this.notifyDataSetChanged();
        }
    }
}
