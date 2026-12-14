package com.adguard.android.ui.activity.tv;

/** ActivityViewModelLazy.kt */
public final class TvLicenseOrTrialExpiredActivity$i extends kotlin.jvm.internal.r implements B6.a {
    public final androidx.activity.ComponentActivity e;

    public TvLicenseOrTrialExpiredActivity$i(androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.e = componentActivity;
    }

    public final androidx.lifecycle.ViewModelStore invokeTyped() {
        androidx.activity.ComponentActivity componentActivity = this.e;
        return componentActivity.getViewModelStore();
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStore viewModelStore = this.invokeTyped();
        return viewModelStore;
    }
}
