package androidx.recyclerview.widget;

/** ChildHelper.java */
interface ChildHelper$Callback {
    void addView(android.view.View view, int value);

    void attachViewToParent(android.view.View view, int value, android.view.ViewGroup.LayoutParams layoutParams);

    void detachViewFromParent(int value);

    android.view.View getChildAt(int value);

    int getChildCount();

    androidx.recyclerview.widget.RecyclerView$ViewHolder getChildViewHolder(android.view.View view);

    int indexOfChild(android.view.View view);

    void onEnteredHiddenState(android.view.View view);

    void onLeftHiddenState(android.view.View view);

    void removeAllViews();

    void removeViewAt(int value);
}
