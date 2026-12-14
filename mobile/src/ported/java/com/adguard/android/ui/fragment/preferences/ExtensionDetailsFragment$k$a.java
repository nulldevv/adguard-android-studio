package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$k$a extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment i;
    public final I2.u$a j;
    public final android.view.View k;

    public ExtensionDetailsFragment$k$a(C5.b item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, I2.u$a item2, android.view.View view) {
        super(0);
        this.e = item;
        this.i = extensionDetailsFragment;
        this.j = item2;
        this.k = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.u$a item2 = (I2.u$a) object;
        if (item2 == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.i;
        I2.u$a item3 = this.j;
        android.view.View view = this.k;
        boolean flag = item2.d();
        if (!flag) {
            g5.k item4 = g5.k.a;
            android.content.Context context = view.getContext();
            Class type = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item4, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            return;
        }
        I2.u item5 = com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.G(extensionDetailsFragment);
        C.a item6 = item3.b();
        item5.l(item6);
    }
}
