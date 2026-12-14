package androidx.activity;

/** R8$$SyntheticClass */
public final class m implements android.view.ViewTreeObserver.OnScrollChangedListener {
    public final R8.r a;
    public final android.view.View b;

    public m(R8.r item, android.view.View view) {
        this.a = item;
        this.b = view;
    }

    public final void onScrollChanged() {
        R8.r item = this.a;
        android.view.View view = this.b;
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.c(item, view);
    }
}
