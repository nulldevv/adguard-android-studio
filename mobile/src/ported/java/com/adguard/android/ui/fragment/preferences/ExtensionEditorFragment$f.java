package com.adguard.android.ui.fragment.preferences;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;
    public final androidx.core.graphics.Insets i;
    public final androidx.core.graphics.Insets j;

    public ExtensionEditorFragment$f(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        super(1);
        this.e = extensionEditorFragment;
        this.i = insets;
        this.j = insets2;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.ConstructEditText it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        androidx.core.graphics.Insets insets = this.i;
        int value = insets.bottom;
        androidx.core.graphics.Insets insets2 = this.j;
        int value2 = insets2.bottom;
        int value3 = (value - value2);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.D(extensionEditorFragment, (android.widget.EditText) it, value3);
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) object;
        this.a(constructEditText);
        e7.E item = e7.E.a;
        return item;
    }
}
