package androidx.slidingpanelayout.widget;

/** Collect.kt */
public final class FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$collect$1 implements a8.f {
    final androidx.slidingpanelayout.widget.FoldingFeatureObserver this$0;

    public FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$collect$1(androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver) {
        this.this$0 = foldingFeatureObserver;
    }

    public Object emit(Object object, r6.d item) {
        androidx.window.layout.FoldingFeature foldingFeature = (androidx.window.layout.FoldingFeature) object;
        androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver = this.this$0;
        androidx.slidingpanelayout.widget.FoldingFeatureObserver$OnFoldingFeatureChangeListener onFoldingFeatureChangeListener = androidx.slidingpanelayout.widget.FoldingFeatureObserver.access$getOnFoldingFeatureChangeListener$p(foldingFeatureObserver);
        if (onFoldingFeatureChangeListener != null) {
            onFoldingFeatureChangeListener.onFoldingFeatureChange(foldingFeature);
            m6.E item2 = m6.E.a;
            Object object2 = s6.b.d();
            if (item2 != object2) {
                m6.E item3 = m6.E.a;
                return item3;
            }
            return item2;
        }
        Object object3 = s6.b.d();
        if (null != object3) {
            m6.E item4 = m6.E.a;
            return item4;
        }
        return null;
    }
}
