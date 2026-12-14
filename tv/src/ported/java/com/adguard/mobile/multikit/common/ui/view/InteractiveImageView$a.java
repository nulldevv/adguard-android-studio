package com.adguard.mobile.multikit.common.ui.view;

/** InteractiveImageView.kt */
public final class InteractiveImageView$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.InteractiveImageView e;

    public InteractiveImageView$a(com.adguard.mobile.multikit.common.ui.view.InteractiveImageView interactiveImageView) {
        super(1);
        this.e = interactiveImageView;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.view.InteractiveImageView interactiveImageView = this.e;
        int value = l2.i.X2;
        int value2 = typedArray.getDimensionPixelSize(value, 0);
        com.adguard.mobile.multikit.common.ui.view.InteractiveImageView.b(interactiveImageView, value2);
        com.adguard.mobile.multikit.common.ui.view.InteractiveImageView interactiveImageView2 = this.e;
        int value3 = l2.i.W2;
        int value4 = typedArray.getResourceId(value3, 0);
        com.adguard.mobile.multikit.common.ui.view.InteractiveImageView.a(interactiveImageView2, value4);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
