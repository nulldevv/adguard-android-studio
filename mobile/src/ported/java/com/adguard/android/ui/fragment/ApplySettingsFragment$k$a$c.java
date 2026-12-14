package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$k$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public ApplySettingsFragment$k$a$c(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = applySettingsFragment;
        this.i = recyclerView;
    }

    public final String a(com.adguard.android.ui.fragment.ApplySettingsFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        android.content.Context context = ((android.view.View) recyclerView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        return com.adguard.android.ui.fragment.ApplySettingsFragment.E(applySettingsFragment, it, context);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.ApplySettingsFragment$f item = (com.adguard.android.ui.fragment.ApplySettingsFragment$f) object;
        String text = this.a(item);
        return text;
    }
}
