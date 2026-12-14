package f4;

/** TvSoftInputModeAssistant.kt */
public final class e$c implements android.view.View.OnAttachStateChangeListener {
    public final f4.e e;
    public final android.view.View i;

    public e$c(f4.e item, android.view.View view) {
        this.e = item;
        this.i = view;
    }

    public void onViewAttachedToWindow(android.view.View v) {
        kotlin.jvm.internal.p.f((Object) v, "v");
    }

    public void onViewDetachedFromWindow(android.view.View v) {
        kotlin.jvm.internal.p.f((Object) v, "v");
        f4.e item = this.e;
        f4.e.e(item);
        android.view.View view = this.i;
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
