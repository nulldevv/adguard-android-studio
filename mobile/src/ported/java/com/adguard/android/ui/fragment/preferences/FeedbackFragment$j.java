package com.adguard.android.ui.fragment.preferences;

/** DI.kt */
public final class FeedbackFragment$j extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public FeedbackFragment$j(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = com.adguard.android.management.SupportManager.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
