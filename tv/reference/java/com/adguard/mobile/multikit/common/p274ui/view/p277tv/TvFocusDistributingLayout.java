package com.adguard.mobile.multikit.common.p274ui.view.p277tv;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import p434s4.TvTabFocusHandler;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvFocusDistributingLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "", "requestFocus", "(ILandroid/graphics/Rect;)Z", "Ls4/j;", "e", "Ls4/j;", "getTabFocusHandler", "()Ls4/j;", "setTabFocusHandler", "(Ls4/j;)V", "tabFocusHandler", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvFocusDistributingLayout extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TvTabFocusHandler tabFocusHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvFocusDistributingLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    public final TvTabFocusHandler getTabFocusHandler() {
        return this.tabFocusHandler;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        View viewM23883d;
        TvTabFocusHandler tvTabFocusHandler = this.tabFocusHandler;
        if (tvTabFocusHandler == null || tvTabFocusHandler.getHasFocus()) {
            return false;
        }
        TvTabFocusHandler tvTabFocusHandler2 = this.tabFocusHandler;
        if (tvTabFocusHandler2 != null) {
            tvTabFocusHandler2.m23889k(true);
        }
        TvTabFocusHandler tvTabFocusHandler3 = this.tabFocusHandler;
        if (tvTabFocusHandler3 != null && (viewM23883d = tvTabFocusHandler3.getSelectedDestination()) != null) {
            viewM23883d.requestFocus();
        }
        return true;
    }

    public final void setTabFocusHandler(TvTabFocusHandler tvTabFocusHandler) {
        this.tabFocusHandler = tvTabFocusHandler;
    }

    public /* synthetic */ TvFocusDistributingLayout(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvFocusDistributingLayout(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) {
        super(context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
    }
}
