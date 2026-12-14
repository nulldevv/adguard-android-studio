package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI e;
    public final String i;

    public ExtensionDetailsFragment$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI, String text) {
        super(0);
        this.e = constructITIDI;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = this.e;
        android.content.Context context = ((android.view.View) constructITIDI).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = this.i;
        item.r(context, text);
    }
}
