package com.adguard.android.ui.fragment.preferences;
import h5.a;
import e7.E;
import e.f;
import I2.v$b;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;
    public final android.view.View i;

    public ExtensionEditorFragment$c(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, android.view.View view) {
        super(1);
        this.e = extensionEditorFragment;
        this.i = view;
    }

    public final void a(v$b conf) {
        kotlin.jvm.internal.p.g((Object) conf, "conf");
        a item = a.a;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.F(extensionEditorFragment);
        android.view.View[] array = new android.view.View[1];
        array[0] = animationView;
        android.view.View view = this.i;
        int value = f.u2;
        android.view.View view2 = view.findViewById(value);
        android.view.View view3 = this.i;
        int value2 = f.v8;
        android.view.View view4 = view3.findViewById(value2);
        android.view.View[] array2 = new android.view.View[] {view2, view4};
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c$a item2 = new com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c$a(extensionEditorFragment2);
        item.o(array, true, array2, true, (t7.a) item2);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.J(extensionEditorFragment3, conf);
    }

    public Object invoke(Object object) {
        v$b item = (v$b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
