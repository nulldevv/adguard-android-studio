package com.skydoves.balloon.vectortext;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import ch.qos.logback.core.CoreConstants;
import p078I5.C0600b;
import p078I5.Definition;
import p087J5.TextViewExtension;
import p105L5.VectorTextViewParams;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorTextView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"Lcom/skydoves/balloon/vectortext/VectorTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lm6/E;", "a", "LL5/a;", "value", "e", "LL5/a;", "getDrawableTextViewParams", "()LL5/a;", "setDrawableTextViewParams", "(LL5/a;)V", "drawableTextViewParams", "balloon_release"}, m19803k = 1, m19804mv = {1, 4, 2})
public final class VectorTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public VectorTextViewParams drawableTextViewParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m19859f(context, "context");
        m13971a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public final void m13971a(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C0600b.f2129P);
            Intrinsics.m19858e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…styleable.VectorTextView)");
            setDrawableTextViewParams(new VectorTextViewParams(Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2135V, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2131R, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2130Q, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2137X, Integer.MIN_VALUE)), null, null, null, null, false, null, null, null, Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2133T, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2136W, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2138Y, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2132S, Integer.MIN_VALUE)), Definition.m2453a(typedArrayObtainStyledAttributes.getResourceId(C0600b.f2134U, Integer.MIN_VALUE)), 4080, null));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final VectorTextViewParams getDrawableTextViewParams() {
        return this.drawableTextViewParams;
    }

    public final void setDrawableTextViewParams(VectorTextViewParams vectorTextViewParams) {
        if (vectorTextViewParams != null) {
            TextViewExtension.m2947a(this, vectorTextViewParams);
            Unit unit = Unit.f18551a;
        } else {
            vectorTextViewParams = null;
        }
        this.drawableTextViewParams = vectorTextViewParams;
    }
}
