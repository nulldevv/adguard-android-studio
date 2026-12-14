package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI e;
    public final String i;
    public final int j;

    public ExtensionDetailsFragment$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI, String text, int value) {
        super(0);
        this.e = constructITIDI;
        this.i = text;
        this.j = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.a item = g5.a.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = this.e;
        android.content.Context context = ((android.view.View) constructITIDI).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI2 = this.e;
        String text = this.i;
        int value = this.j;
        item.a(context, (android.view.View) constructITIDI2, (CharSequence) text, value);
    }
}
