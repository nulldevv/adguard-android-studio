package androidx.core.view;

/** R8$$SyntheticClass */
public final class s implements android.view.View.OnLongClickListener {
    public final androidx.core.view.DragStartHelper e;

    public s(androidx.core.view.DragStartHelper dragStartHelper) {
        this.e = dragStartHelper;
    }

    public final boolean onLongClick(android.view.View view) {
        androidx.core.view.DragStartHelper dragStartHelper = this.e;
        return dragStartHelper.onLongClick(view);
    }
}
