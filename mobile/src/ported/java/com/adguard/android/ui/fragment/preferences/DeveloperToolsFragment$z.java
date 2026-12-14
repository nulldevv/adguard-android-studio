package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$z extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;

    public DeveloperToolsFragment$z(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(0);
        this.e = developerToolsFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) developerToolsFragment).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.activity.MainActivity$b item2 = com.adguard.android.ui.activity.MainActivity$b.Direct;
        bundle.putSerializable("navigate strategy", (java.io.Serializable) item2);
        e7.E item3 = e7.E.a;
        Class type = com.adguard.android.ui.activity.AssistantActivity.class;
        g5.k.x(item, context, type, bundle, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }
}
