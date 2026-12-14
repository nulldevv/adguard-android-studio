package com.adguard.android.ui.fragment.preferences;

/** FeedbackFragment.kt */
public final class FeedbackFragment$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public FeedbackFragment$f(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.FeedbackFragment.class, "onMessageSentResult", "onMessageSentResult(Lcom/adguard/android/management/SupportManager$MessageSentState;)V", 0);
    }

    public final void b(com.adguard.android.management.SupportManager$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.FeedbackFragment feedbackFragment = (com.adguard.android.ui.fragment.preferences.FeedbackFragment) object;
        com.adguard.android.ui.fragment.preferences.FeedbackFragment.G(feedbackFragment, p0);
    }

    public Object invoke(Object object) {
        com.adguard.android.management.SupportManager$b item = (com.adguard.android.management.SupportManager$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
