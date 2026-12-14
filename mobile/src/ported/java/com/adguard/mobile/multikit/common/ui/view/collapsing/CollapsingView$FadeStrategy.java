package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingView.kt */
public enum CollapsingView$FadeStrategy implements x5.e {
    NoFade(0),
    FadeInFadeOut(1),
    FadeInNotTouchableFadeOut(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion Companion = new com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy$Companion(null);
    private final int code;

    CollapsingView$FadeStrategy(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }
}
