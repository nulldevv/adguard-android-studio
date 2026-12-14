package androidx.activity;

/** R8$$SyntheticClass */
public final class m implements android.view.ViewTreeObserver.OnScrollChangedListener {
    public final Z7.r a;
    public final android.view.View b;

    public m(Z7.r item, android.view.View view) {
        this.a = item;
        this.b = view;
    }

    public final void onScrollChanged() {
        Z7.r item = this.a;
        android.view.View view = this.b;
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.e(item, view);
    }
}
