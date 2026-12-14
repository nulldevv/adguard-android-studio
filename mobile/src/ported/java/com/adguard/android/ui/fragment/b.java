package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class b {
    private b() {}

    public static final z.d a(com.adguard.android.model.Card card, boolean flag) {
        kotlin.jvm.internal.p.g((Object) card, "<this>");
        com.adguard.android.model.Card card2 = com.adguard.android.model.Card.MorePrivacyTools;
        if (card == card2) {
            if (!flag) {
                return z.d.CrossPromoStoryClick;
            }
            z.d item = z.d.HideCrossPromoStoryClick;
            return item;
        }
        return null;
    }

    public static final t7.a b(kotlin.jvm.functions.Function2 sendPageView) {
        kotlin.jvm.internal.p.g((Object) sendPageView, "sendPageView");
        kotlin.jvm.internal.D item = new kotlin.jvm.internal.D();
        com.adguard.android.ui.fragment.b$a item2 = new com.adguard.android.ui.fragment.b$a(item, sendPageView);
        return item2;
    }
}
