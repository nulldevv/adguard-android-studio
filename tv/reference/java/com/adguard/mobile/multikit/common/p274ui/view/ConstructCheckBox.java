package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.AttrRes;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.checkbox.MaterialCheckBox;
import p016B6.InterfaceC0107a;
import p344j4.Toggleable;
import p362l2.C6502b;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstructCheckBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Lj4/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "Lm6/E;", "listener", "setOnToggleListener", "(LB6/a;)V", "toggle", "()V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "e", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class ConstructCheckBox extends MaterialCheckBox implements Toggleable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> listener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        if (container != null) {
            container.remove(getId());
        }
        super.dispatchRestoreInstanceState(container);
    }

    @Override // p344j4.Toggleable
    public void setOnToggleListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        this.listener = listener;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        Unit unit;
        InterfaceC0107a<Unit> interfaceC0107a = this.listener;
        if (interfaceC0107a != null) {
            interfaceC0107a.invoke();
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.toggle();
        }
    }

    public /* synthetic */ ConstructCheckBox(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? C6502b.f16955f : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructCheckBox(Context context, AttributeSet attributeSet, @AttrRes int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        ViewCompat.setStateDescription(getRootView(), "");
    }
}
