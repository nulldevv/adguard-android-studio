package com.adguard.mobile.multikit.common.p300ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.core.widget.NestedScrollView;
import ch.qos.logback.core.CoreConstants;
import p363i3.C8495b;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: VerticalScrollBarNestedScrollView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0017J\b\u0010\n\u001a\u00020\u0007H\u0017J\b\u0010\u000b\u001a\u00020\u0007H\u0017¨\u0006\f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/VerticalScrollBarNestedScrollView;", "Landroidx/core/widget/NestedScrollView;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "computeVerticalScrollExtent", "computeVerticalScrollOffset", "computeVerticalScrollRange", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class VerticalScrollBarNestedScrollView extends NestedScrollView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalScrollBarNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.ScrollingView
    @SuppressLint({"RestrictedApi"})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollRange() / 3;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.ScrollingView
    @SuppressLint({"RestrictedApi"})
    public int computeVerticalScrollOffset() {
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset();
        int iComputeVerticalScrollRange = computeVerticalScrollRange() - getHeight();
        int iComputeVerticalScrollRange2 = computeVerticalScrollRange() - computeVerticalScrollExtent();
        if (iComputeVerticalScrollRange2 == 0) {
            return 0;
        }
        float f10 = iComputeVerticalScrollRange / iComputeVerticalScrollRange2;
        if (f10 == 0.0f) {
            return 0;
        }
        return (int) (iComputeVerticalScrollOffset / f10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.ScrollingView
    @SuppressLint({"RestrictedApi"})
    public int computeVerticalScrollRange() {
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange();
        if (iComputeVerticalScrollRange <= getHeight()) {
            return 0;
        }
        return iComputeVerticalScrollRange;
    }

    public /* synthetic */ VerticalScrollBarNestedScrollView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C8495b.f33139k0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalScrollBarNestedScrollView(Context context, AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
    }
}
