package com.adguard.android.ui.fragment.private_browser_onboarding;

/** FragmentViewModelLazy.kt */
public final class PrivateBrowserOnboardingCreateWidgetFragment$b extends kotlin.jvm.internal.r implements t7.a {
    public final androidx.fragment.app.Fragment e;

    public PrivateBrowserOnboardingCreateWidgetFragment$b(androidx.fragment.app.Fragment fragment) {
        super(0);
        this.e = fragment;
    }

    public final androidx.lifecycle.ViewModelStore invokeTyped() {
        androidx.fragment.app.Fragment fragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
        androidx.lifecycle.ViewModelStore viewModelStore = ((androidx.activity.ComponentActivity) fragmentActivity).getViewModelStore();
        kotlin.jvm.internal.p.f((Object) viewModelStore, "requireActivity().viewModelStore");
        return viewModelStore;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStore viewModelStore = this.invokeTyped();
        return viewModelStore;
    }
}
