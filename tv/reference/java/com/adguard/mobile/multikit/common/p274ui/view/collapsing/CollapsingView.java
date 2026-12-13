package com.adguard.mobile.multikit.common.p274ui.view.collapsing;

import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy, reason: use source file name */
/* JADX INFO: compiled from: CollapsingView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy", "", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "NoFade", "FadeInFadeOut", "FadeInNotTouchableFadeOut", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum CollapsingView implements Countable {
    NoFade(0),
    FadeInFadeOut(1),
    FadeInNotTouchableFadeOut(2);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    CollapsingView(int i9) {
        this.code = i9;
    }

    public static EnumEntries<CollapsingView> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
