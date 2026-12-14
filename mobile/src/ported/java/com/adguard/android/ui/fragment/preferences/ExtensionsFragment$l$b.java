package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final android.widget.ImageView i;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment j;

    public ExtensionsFragment$l$b(t7.a item, android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = imageView;
        this.j = extensionsFragment;
    }

    public final void a(boolean flag) {
        t7.a item = this.e;
        item.invoke();
        android.widget.ImageView imageView = this.i;
        if (imageView == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment.S(extensionsFragment, imageView, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
