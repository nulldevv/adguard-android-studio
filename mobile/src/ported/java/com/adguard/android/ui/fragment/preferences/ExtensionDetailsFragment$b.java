package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment e;
    public final androidx.lifecycle.SavedStateHandle i;

    public ExtensionDetailsFragment$b(com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super(1);
        this.e = extensionDetailsFragment;
        this.i = savedStateHandle;
    }

    public final void a(String text) {
        if (text == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.e;
        android.os.Bundle bundle = ((androidx.fragment.app.Fragment) extensionDetailsFragment).getArguments();
        if (bundle == null) {
            androidx.lifecycle.SavedStateHandle savedStateHandle = this.i;
            savedStateHandle.remove("extension_result_name");
            return;
        }
        ((android.os.BaseBundle) bundle).putString("extension_key", text);
        androidx.lifecycle.SavedStateHandle savedStateHandle2 = this.i;
        savedStateHandle2.remove("extension_result_name");
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
