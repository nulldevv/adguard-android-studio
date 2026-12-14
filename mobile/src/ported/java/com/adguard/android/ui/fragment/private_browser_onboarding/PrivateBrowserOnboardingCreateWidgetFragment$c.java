package com.adguard.android.ui.fragment.private_browser_onboarding;

/** FragmentViewModelLazy.kt */
public final class PrivateBrowserOnboardingCreateWidgetFragment$c extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final androidx.fragment.app.Fragment i;

    public PrivateBrowserOnboardingCreateWidgetFragment$c(t7.a item, androidx.fragment.app.Fragment fragment) {
        super(0);
        this.e = item;
        this.i = fragment;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        t7.a item = this.e;
        if (item == null) {
            androidx.fragment.app.Fragment fragment = this.i;
            androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
            androidx.lifecycle.viewmodel.CreationExtras creationExtras = ((androidx.activity.ComponentActivity) fragmentActivity).getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.p.f((Object) creationExtras, "requireActivity().defaultViewModelCreationExtras");
            return creationExtras;
        }
        Object object = item.invoke();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras2 = (androidx.lifecycle.viewmodel.CreationExtras) object;
        if (creationExtras2 != null) {
            return creationExtras2;
        }
        androidx.fragment.app.Fragment fragment2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = fragment2.requireActivity();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras3 = ((androidx.activity.ComponentActivity) fragmentActivity2).getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.p.f((Object) creationExtras3, "requireActivity().defaultViewModelCreationExtras");
        return creationExtras3;
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
