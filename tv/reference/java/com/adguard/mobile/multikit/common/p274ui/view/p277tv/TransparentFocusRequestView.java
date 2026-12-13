package com.adguard.mobile.multikit.common.p274ui.view.p277tv;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import p376m6.Unit;
import p434s4.TvTabFocusHandler;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransparentFocusRequestView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u00122\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fRH\u0010%\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u00150!j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u0015`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TransparentFocusRequestView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "", "requestFocus", "(ILandroid/graphics/Rect;)Z", "gainFocus", "Lm6/E;", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lkotlin/Function2;", "listener", "a", "(Lkotlin/jvm/functions/Function2;)V", "Ls4/j;", "e", "Ls4/j;", "getTabFocusHandler", "()Ls4/j;", "setTabFocusHandler", "(Ls4/j;)V", "tabFocusHandler", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "dispatchFocusListeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TransparentFocusRequestView extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TvTabFocusHandler tabFocusHandler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Function2<Boolean, Boolean, Unit>> dispatchFocusListeners;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransparentFocusRequestView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m12379a(Function2<? super Boolean, ? super Boolean, Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        this.dispatchFocusListeners.add(listener);
    }

    public final TvTabFocusHandler getTabFocusHandler() {
        return this.tabFocusHandler;
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        Iterator<T> it = this.dispatchFocusListeners.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).mo26418invoke(Boolean.valueOf(gainFocus), Boolean.valueOf(isEnabled()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        TvTabFocusHandler tvTabFocusHandler = this.tabFocusHandler;
        if (tvTabFocusHandler == null || tvTabFocusHandler.getHasFocus()) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        viewGroup.requestFocus();
        return true;
    }

    public final void setTabFocusHandler(TvTabFocusHandler tvTabFocusHandler) {
        this.tabFocusHandler = tvTabFocusHandler;
    }

    public /* synthetic */ TransparentFocusRequestView(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransparentFocusRequestView(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) {
        super(context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
        this.dispatchFocusListeners = new ArrayList<>();
    }
}
