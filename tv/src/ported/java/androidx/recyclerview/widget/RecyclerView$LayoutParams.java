package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$LayoutParams extends android.view.ViewGroup.MarginLayoutParams {
    final android.graphics.Rect mDecorInsets;
    boolean mInsetsDirty;
    boolean mPendingInvalidate;
    androidx.recyclerview.widget.RecyclerView$ViewHolder mViewHolder;

    public RecyclerView$LayoutParams(int value, int value2) {
        super(value, value2);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDecorInsets = rect;
        this.mInsetsDirty = true;
        this.mPendingInvalidate = false;
    }

    public RecyclerView$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDecorInsets = rect;
        this.mInsetsDirty = true;
        this.mPendingInvalidate = false;
    }

    public RecyclerView$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDecorInsets = rect;
        this.mInsetsDirty = true;
        this.mPendingInvalidate = false;
    }

    public RecyclerView$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDecorInsets = rect;
        this.mInsetsDirty = true;
        this.mPendingInvalidate = false;
    }

    public RecyclerView$LayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams) {
        super((android.view.ViewGroup.LayoutParams) layoutParams);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDecorInsets = rect;
        this.mInsetsDirty = true;
        this.mPendingInvalidate = false;
    }

    public int getViewAdapterPosition() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.getAdapterPosition();
    }

    public int getViewLayoutPosition() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.getLayoutPosition();
    }

    public int getViewPosition() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.getPosition();
    }

    public boolean isItemChanged() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.isUpdated();
    }

    public boolean isItemRemoved() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.isRemoved();
    }

    public boolean isViewInvalid() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.isInvalid();
    }

    public boolean viewNeedsUpdate() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        return viewHolder.needsUpdate();
    }
}
