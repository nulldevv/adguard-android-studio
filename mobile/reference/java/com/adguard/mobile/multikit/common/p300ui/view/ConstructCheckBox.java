package com.adguard.mobile.multikit.common.p300ui.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.AttrRes;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.checkbox.MaterialCheckBox;
import p323e7.Unit;
import p363i3.C8495b;
import p442p5.Toggleable;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ConstructCheckBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Lp5/o;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "Le7/E;", "listener", "setOnToggleListener", "(Lt7/a;)V", "toggle", "()V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "e", "Lt7/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ConstructCheckBox extends MaterialCheckBox implements Toggleable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> listener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        if (container != null) {
            container.remove(getId());
        }
        super.dispatchRestoreInstanceState(container);
    }

    @Override // p442p5.Toggleable
    public void setOnToggleListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.listener = listener;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        Unit unit;
        InterfaceC10177a<Unit> interfaceC10177a = this.listener;
        if (interfaceC10177a != null) {
            interfaceC10177a.invoke();
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.toggle();
        }
    }

    public /* synthetic */ ConstructCheckBox(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C8495b.f33138k : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructCheckBox(Context context, AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        ViewCompat.setStateDescription(getRootView(), "");
    }
}
