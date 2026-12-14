package w3;

/** DismissOnHideCallback.kt */
public final class b extends com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback {
    public final B6.a a;

    public b(B6.a dismissImmediately) {
        super();
        kotlin.jvm.internal.p.f((Object) dismissImmediately, "dismissImmediately");
        this.a = dismissImmediately;
    }

    public void onSlide(android.view.View bottomSheet, float value) {
        kotlin.jvm.internal.p.f((Object) bottomSheet, "bottomSheet");
    }

    public void onStateChanged(android.view.View bottomSheet, int value) {
        kotlin.jvm.internal.p.f((Object) bottomSheet, "bottomSheet");
        if (value == 5) {
            B6.a item = this.a;
            item.invoke();
            return;
        }
        if (value == 6) {
            B6.a item2 = this.a;
            item2.invoke();
            return;
        }
    }
}
