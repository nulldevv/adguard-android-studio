package androidx.viewpager2.adapter;

/** FragmentViewHolder.java */
public final class FragmentViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private FragmentViewHolder(android.widget.FrameLayout frameLayout) {
        super((android.view.View) frameLayout);
    }

    public static androidx.viewpager2.adapter.FragmentViewHolder create(android.view.ViewGroup viewGroup) {
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
        android.view.ViewGroup.LayoutParams layoutParams = new android.view.ViewGroup.LayoutParams(-1, -1);
        ((android.view.View) frameLayout).setLayoutParams(layoutParams);
        int value = androidx.core.view.ViewCompat.generateViewId();
        ((android.view.View) frameLayout).setId(value);
        ((android.view.View) frameLayout).setSaveEnabled(false);
        return new androidx.viewpager2.adapter.FragmentViewHolder(frameLayout);
    }

    public android.widget.FrameLayout getContainer() {
        android.view.View view = this.itemView;
        return (android.widget.FrameLayout) view;
    }
}
