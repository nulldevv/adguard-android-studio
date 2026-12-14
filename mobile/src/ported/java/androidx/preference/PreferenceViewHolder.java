package androidx.preference;

/** PreferenceViewHolder.java */
public class PreferenceViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.graphics.drawable.Drawable mBackground;
    private final android.util.SparseArray mCachedViews;
    private boolean mDividerAllowedAbove;
    private boolean mDividerAllowedBelow;
    private android.content.res.ColorStateList mTitleTextColors;

    public PreferenceViewHolder(android.view.View view) {
        super(view);
        android.util.SparseArray sparseArray = new android.util.SparseArray(4);
        this.mCachedViews = sparseArray;
        android.view.View view2 = view.findViewById(0x1020016);
        android.widget.TextView textView = (android.widget.TextView) view2;
        sparseArray.put(0x1020016, (Object) textView);
        android.view.View view3 = view.findViewById(0x1020010);
        sparseArray.put(0x1020010, (Object) view3);
        android.view.View view4 = view.findViewById(0x1020006);
        sparseArray.put(0x1020006, (Object) view4);
        int value = androidx.preference.R.id.icon_frame;
        android.view.View view5 = view.findViewById(value);
        sparseArray.put(value, (Object) view5);
        android.view.View view6 = view.findViewById(0x102003e);
        sparseArray.put(0x102003e, (Object) view6);
        android.graphics.drawable.Drawable drawable = view.getBackground();
        this.mBackground = drawable;
        if (textView == null) {
            return;
        }
        android.content.res.ColorStateList colorStateList = textView.getTextColors();
        this.mTitleTextColors = colorStateList;
    }

    public static androidx.preference.PreferenceViewHolder createInstanceForTests(android.view.View view) {
        return new androidx.preference.PreferenceViewHolder(view);
    }

    public android.view.View findViewById(int value) {
        android.util.SparseArray sparseArray = this.mCachedViews;
        Object object = sparseArray.get(value);
        android.view.View view = (android.view.View) object;
        if (view == null) {
            android.view.View view2 = this.itemView;
            android.view.View view3 = view2.findViewById(value);
            if (view3 == null) {
                return view3;
            }
            android.util.SparseArray sparseArray2 = this.mCachedViews;
            sparseArray2.put(value, (Object) view3);
            return view3;
        }
        return view;
    }

    public boolean isDividerAllowedAbove() {
        return this.mDividerAllowedAbove;
    }

    public boolean isDividerAllowedBelow() {
        return this.mDividerAllowedBelow;
    }

    public void resetState() {
        android.view.View view = this.itemView;
        android.graphics.drawable.Drawable drawable = view.getBackground();
        android.graphics.drawable.Drawable drawable2 = this.mBackground;
        if (drawable == drawable2) {
            android.view.View view2 = this.findViewById(0x1020016);
            android.widget.TextView textView = (android.widget.TextView) view2;
            if (textView == null) {
                return;
            }
            android.content.res.ColorStateList colorStateList = this.mTitleTextColors;
            if (colorStateList == null) {
                return;
            }
            android.content.res.ColorStateList colorStateList2 = textView.getTextColors();
            android.content.res.ColorStateList colorStateList3 = this.mTitleTextColors;
            boolean flag = colorStateList2.equals((Object) colorStateList3);
            if (flag) {
                return;
            }
            android.content.res.ColorStateList colorStateList4 = this.mTitleTextColors;
            textView.setTextColor(colorStateList4);
            return;
        }
        android.view.View view3 = this.itemView;
        androidx.core.view.ViewCompat.setBackground(view3, drawable2);
        android.view.View view4 = this.findViewById(0x1020016);
        android.widget.TextView textView2 = (android.widget.TextView) view4;
        if (textView2 == null) {
            return;
        }
        android.content.res.ColorStateList colorStateList5 = this.mTitleTextColors;
        if (colorStateList5 == null) {
            return;
        }
        android.content.res.ColorStateList colorStateList6 = textView2.getTextColors();
        android.content.res.ColorStateList colorStateList7 = this.mTitleTextColors;
        boolean flag2 = colorStateList6.equals((Object) colorStateList7);
        if (flag2) {
            return;
        }
        android.content.res.ColorStateList colorStateList8 = this.mTitleTextColors;
        textView2.setTextColor(colorStateList8);
    }

    public void setDividerAllowedAbove(boolean flag) {
        this.mDividerAllowedAbove = flag;
    }

    public void setDividerAllowedBelow(boolean flag) {
        this.mDividerAllowedBelow = flag;
    }
}
