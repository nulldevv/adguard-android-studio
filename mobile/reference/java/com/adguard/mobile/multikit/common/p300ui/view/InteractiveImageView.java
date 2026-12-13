package com.adguard.mobile.multikit.common.p300ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Unit;
import p363i3.C8498e;
import p363i3.C8503j;
import p387k5.ExpandedDrawable;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: InteractiveImageView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006$"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/InteractiveImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "oldw", "oldh", "Le7/E;", "onSizeChanged", "(IIII)V", "", "x", "y", "drawableHotspotChanged", "(FF)V", "onAttachedToWindow", "()V", "c", DateTokenConverter.CONVERTER_KEY, "(II)V", "Lk5/f;", "e", "Lk5/f;", "expandedDrawable", IntegerTokenConverter.CONVERTER_KEY, "I", "rippleDiameterPx", "j", "rippleColorRes", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InteractiveImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ExpandedDrawable expandedDrawable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int rippleDiameterPx;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int rippleColorRes;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.InteractiveImageView$a */
    /* JADX INFO: compiled from: InteractiveImageView.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6929a extends Lambda implements Function1<TypedArray, Unit> {
        public C6929a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24187a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            InteractiveImageView.this.rippleDiameterPx = useStyledAttributes.getDimensionPixelSize(C8503j.f33585k3, 0);
            InteractiveImageView.this.rippleColorRes = useStyledAttributes.getResourceId(C8503j.f33577j3, 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m24187a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractiveImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: c */
    public final void m24185c() {
        Drawable drawable = ContextCompat.getDrawable(getContext(), C8498e.f33189h);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        RippleDrawable rippleDrawable = drawableMutate instanceof RippleDrawable ? (RippleDrawable) drawableMutate : null;
        if (rippleDrawable == null) {
            return;
        }
        if (this.rippleColorRes != 0) {
            rippleDrawable.setColor(ColorStateList.valueOf(ContextCompat.getColor(getContext(), this.rippleColorRes)));
        }
        ExpandedDrawable expandedDrawable = new ExpandedDrawable(rippleDrawable);
        this.expandedDrawable = expandedDrawable;
        setBackground(expandedDrawable);
    }

    /* JADX INFO: renamed from: d */
    public final void m24186d(int w10, int h10) {
        ExpandedDrawable expandedDrawable = this.expandedDrawable;
        if (expandedDrawable != null && this.rippleDiameterPx > 0) {
            int paddingLeft = getPaddingLeft() + (((w10 - getPaddingLeft()) - getPaddingRight()) / 2);
            int paddingTop = getPaddingTop() + (((h10 - getPaddingTop()) - getPaddingBottom()) / 2);
            int i10 = this.rippleDiameterPx / 2;
            expandedDrawable.m33760a(paddingLeft - i10, paddingTop - i10, paddingLeft + i10, paddingTop + i10);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableHotspotChanged(float x9, float y9) {
        super.drawableHotspotChanged(getPaddingLeft() + (((getWidth() - getPaddingLeft()) - getPaddingRight()) / 2.0f), getPaddingTop() + (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.expandedDrawable != null) {
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setClipChildren(false);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        m24186d(w10, h10);
    }

    public /* synthetic */ InteractiveImageView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveImageView(Context context, AttributeSet attributeSet, int i10) throws Throwable {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        int[] InteractiveImageView = C8503j.f33569i3;
        Intrinsics3.m34266f(InteractiveImageView, "InteractiveImageView");
        ResourceExtensions.m40385d(context, attributeSet, InteractiveImageView, (12 & 4) != 0 ? 0 : 0, (12 & 8) != 0 ? 0 : 0, new C6929a());
        if (getBackground() == null) {
            m24185c();
        }
    }
}
