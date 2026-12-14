package com.adguard.android.ui.fragment.assistant;

/** FragmentViewModelLazy.kt */
public final class AssistantWebsiteActionsFragment$i extends kotlin.jvm.internal.r implements t7.a {
    public final androidx.fragment.app.Fragment e;

    public AssistantWebsiteActionsFragment$i(androidx.fragment.app.Fragment fragment) {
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
