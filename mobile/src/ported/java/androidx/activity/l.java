package androidx.activity;

/** R8$$SyntheticClass */
public final class l implements android.view.View.OnLayoutChangeListener {
    public final R8.r a;

    public l(R8.r item) {
        this.a = item;
    }

    public final void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        R8.r item = this.a;
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.b(item, view, value, value2, value3, value4, value5, value6, value7, value8);
    }
}
