package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$m$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final I2.i$c i;
    public final kotlin.jvm.internal.G j;

    public AppDetailsFragment$m$a$a(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, I2.i$c item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = appDetailsFragment;
        this.i = item;
        this.j = item2;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        I2.i$c item = this.i;
        String text = com.adguard.android.ui.fragment.preferences.AppDetailsFragment.G(appDetailsFragment, context, item);
        kotlin.jvm.internal.G item2 = this.j;
        item2.e = text;
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
