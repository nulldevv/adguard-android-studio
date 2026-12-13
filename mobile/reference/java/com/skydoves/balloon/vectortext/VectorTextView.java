package com.skydoves.balloon.vectortext;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import ch.qos.logback.core.CoreConstants;
import p017B6.TextViewExtension;
import p037D6.VectorTextViewParams;
import p323e7.Unit;
import p551z6.C10787t;
import p551z6.Definition;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: VectorTextView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007R.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lcom/skydoves/balloon/vectortext/VectorTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "rtlLayout", "Le7/E;", "b", "(Z)V", "a", "LD6/a;", "value", "e", "LD6/a;", "getDrawableTextViewParams", "()LD6/a;", "setDrawableTextViewParams", "(LD6/a;)V", "drawableTextViewParams", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class VectorTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public VectorTextViewParams drawableTextViewParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics3.m34267g(context, "context");
        m26045a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public final void m26045a(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C10787t.f42433P);
            Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…styleable.VectorTextView)");
            setDrawableTextViewParams(new VectorTextViewParams(Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42439V, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42435R, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42434Q, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42441X, Integer.MIN_VALUE)), null, null, null, null, false, null, null, null, Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42437T, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42440W, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42442Y, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42436S, Integer.MIN_VALUE)), Definition.m40740a(typedArrayObtainStyledAttributes.getResourceId(C10787t.f42438U, Integer.MIN_VALUE)), 4080, null));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26046b(boolean rtlLayout) {
        VectorTextViewParams vectorTextViewParams = this.drawableTextViewParams;
        if (vectorTextViewParams != null) {
            vectorTextViewParams.m1838z(rtlLayout);
            TextViewExtension.m754a(this, vectorTextViewParams);
        }
    }

    public final VectorTextViewParams getDrawableTextViewParams() {
        return this.drawableTextViewParams;
    }

    public final void setDrawableTextViewParams(VectorTextViewParams vectorTextViewParams) {
        if (vectorTextViewParams != null) {
            TextViewExtension.m754a(this, vectorTextViewParams);
            Unit unit = Unit.f31232a;
        } else {
            vectorTextViewParams = null;
        }
        this.drawableTextViewParams = vectorTextViewParams;
    }
}
