package f4;

/** R8$$SyntheticClass */
public final class b implements android.view.ViewTreeObserver.OnGlobalFocusChangeListener {
    public final f4.e e;

    public b(f4.e item) {
        this.e = item;
    }

    public final void onGlobalFocusChanged(android.view.View view, android.view.View view2) {
        f4.e item = this.e;
        f4.e.c(item, view, view2);
    }
}
