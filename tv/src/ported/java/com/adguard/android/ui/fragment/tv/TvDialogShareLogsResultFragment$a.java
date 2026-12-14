package com.adguard.android.ui.fragment.tv;

/** TvDialogShareLogsResultFragment.kt */
public final class TvDialogShareLogsResultFragment$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public TvDialogShareLogsResultFragment$a(Object object) {
        super(1, object, com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment.class, "onMessageSentResult", "onMessageSentResult(Lcom/adguard/android/management/SupportManager$MessageSentState;)V", 0);
    }

    public Object invoke(Object object) {
        com.adguard.android.management.SupportManager$b item = (com.adguard.android.management.SupportManager$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(com.adguard.android.management.SupportManager$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment tvDialogShareLogsResultFragment = (com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) object;
        com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment.r(tvDialogShareLogsResultFragment, p0);
    }
}
