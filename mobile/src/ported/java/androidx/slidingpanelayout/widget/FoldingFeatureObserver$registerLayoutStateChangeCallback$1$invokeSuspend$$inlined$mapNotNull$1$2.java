package androidx.slidingpanelayout.widget;

/** Collect.kt */
public final class FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2 implements S8.f {
    final S8.f $this_unsafeFlow$inlined;
    final androidx.slidingpanelayout.widget.FoldingFeatureObserver this$0;

    public FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2(S8.f item, androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver) {
        this.$this_unsafeFlow$inlined = item;
        this.this$0 = foldingFeatureObserver;
    }

    public Object emit(Object object, j7.d item) {
        boolean flag = item instanceof androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1;
        if (!flag) {
            androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1 item2 = new androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, item);
            Object object2 = item2.result;
            Object object3 = k7.b.d();
            int value = item2.label;
            if (value == 0) {
                e7.p.b(object2);
                S8.f item3 = this.$this_unsafeFlow$inlined;
                androidx.window.layout.WindowLayoutInfo windowLayoutInfo = (androidx.window.layout.WindowLayoutInfo) object;
                androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver = this.this$0;
                androidx.window.layout.FoldingFeature foldingFeature = androidx.slidingpanelayout.widget.FoldingFeatureObserver.access$getFoldingFeature(foldingFeatureObserver, windowLayoutInfo);
                if (foldingFeature != null) {
                    item2.label = 1;
                    Object object4 = item3.emit((Object) foldingFeature, (j7.d) item2);
                    if (object4 != object3) {
                        e7.E item4 = e7.E.a;
                        return item4;
                    }
                    return object3;
                }
                e7.E item5 = e7.E.a;
                return item5;
            }
            if (value != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException;
            }
            e7.p.b(object2);
            e7.E item6 = e7.E.a;
            return item6;
        }
        androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1 item7 = (androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1) item;
        int value2 = item7.label;
        int value3 = (value2 & -2147483648);
        if (value3 == 0) {
            androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1 item8 = new androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1(this, item);
            Object object5 = item8.result;
            Object object6 = k7.b.d();
            int value4 = item8.label;
            if (value4 == 0) {
                e7.p.b(object5);
                S8.f item9 = this.$this_unsafeFlow$inlined;
                androidx.window.layout.WindowLayoutInfo windowLayoutInfo2 = (androidx.window.layout.WindowLayoutInfo) object;
                androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver2 = this.this$0;
                androidx.window.layout.FoldingFeature foldingFeature2 = androidx.slidingpanelayout.widget.FoldingFeatureObserver.access$getFoldingFeature(foldingFeatureObserver2, windowLayoutInfo2);
                if (foldingFeature2 != null) {
                    item8.label = 1;
                    Object object7 = item9.emit((Object) foldingFeature2, (j7.d) item8);
                    if (object7 != object6) {
                        e7.E item10 = e7.E.a;
                        return item10;
                    }
                    return object6;
                }
                e7.E item11 = e7.E.a;
                return item11;
            }
            if (value4 != 1) {
                IllegalStateException illegalStateException2 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException2;
            }
            e7.p.b(object5);
            e7.E item12 = e7.E.a;
            return item12;
        }
        int value5 = (value2 - -2147483648);
        item7.label = value5;
        Object object8 = item7.result;
        Object object9 = k7.b.d();
        int value6 = item7.label;
        if (value6 == 0) {
            e7.p.b(object8);
            S8.f item13 = this.$this_unsafeFlow$inlined;
            androidx.window.layout.WindowLayoutInfo windowLayoutInfo3 = (androidx.window.layout.WindowLayoutInfo) object;
            androidx.slidingpanelayout.widget.FoldingFeatureObserver foldingFeatureObserver3 = this.this$0;
            androidx.window.layout.FoldingFeature foldingFeature3 = androidx.slidingpanelayout.widget.FoldingFeatureObserver.access$getFoldingFeature(foldingFeatureObserver3, windowLayoutInfo3);
            if (foldingFeature3 != null) {
                item7.label = 1;
                Object object10 = item13.emit((Object) foldingFeature3, (j7.d) item7);
                if (object10 != object9) {
                    e7.E item14 = e7.E.a;
                    return item14;
                }
                return object9;
            }
            e7.E item15 = e7.E.a;
            return item15;
        }
        if (value6 != 1) {
            IllegalStateException illegalStateException3 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            throw illegalStateException3;
        }
        e7.p.b(object8);
        e7.E item16 = e7.E.a;
        return item16;
    }
}
