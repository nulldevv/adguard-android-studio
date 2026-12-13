package com.adguard.mobile.multikit.common.p300ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.C7204R;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p363i3.C8495b;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 (2\u00020\u0001:\u0002\u001e)B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ!\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ+\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00162\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010\u0013\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006*"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "checked", "Le7/E;", "setChecked", "(Z)V", "extraSpace", "", "onCreateDrawableState", "(I)[I", "state", "setIndeterminate", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "block", "setOnStateChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "setState", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V", "setStateQuietly", "newListener", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "Z", "indeterminateState", "j", "Lkotlin/jvm/functions/Function1;", "onStateChangedListener", "getState", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "k", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructHybridCheckBox extends ConstructCheckBox {

    /* JADX INFO: renamed from: l */
    public static final int[] f25462l = {C8495b.f33103X0};

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean indeterminateState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super EnumC6925c, Unit> onStateChangedListener;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$a */
    /* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6923a extends Lambda implements InterfaceC10177a<Unit> {
        public C6923a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (ConstructHybridCheckBox.this.indeterminateState) {
                ConstructHybridCheckBox.this.setChecked(false);
            } else if (ConstructHybridCheckBox.this.isChecked()) {
                ConstructHybridCheckBox.this.setIndeterminate(true);
            } else {
                ConstructHybridCheckBox.this.setChecked(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c */
    /* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "", "<init>", "(Ljava/lang/String;I)V", "Unchecked", "Indeterminate", "Checked", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6925c {
        Unchecked,
        Indeterminate,
        Checked;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6925c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$d */
    /* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6926d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25466a;

        static {
            int[] iArr = new int[EnumC6925c.values().length];
            try {
                iArr[EnumC6925c.Unchecked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6925c.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6925c.Checked.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25466a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructHybridCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: b */
    public final void m24182b(EnumC6925c state, Function1<? super EnumC6925c, Unit> newListener) {
        Intrinsics3.m34267g(state, "state");
        this.onStateChangedListener = null;
        setState(state);
        this.onStateChangedListener = newListener;
    }

    public final EnumC6925c getState() {
        if (this.indeterminateState) {
            return EnumC6925c.Indeterminate;
        }
        return isChecked() ? EnumC6925c.Checked : EnumC6925c.Unchecked;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (this.indeterminateState) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f25462l);
        }
        Intrinsics3.m34264d(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        this.indeterminateState = false;
        if (checked == isChecked()) {
            refreshDrawableState();
        } else {
            super.setChecked(checked);
        }
        Function1<? super EnumC6925c, Unit> function1 = this.onStateChangedListener;
        if (function1 != null) {
            function1.invoke(getState());
        }
    }

    public final void setIndeterminate(boolean state) {
        this.indeterminateState = state;
        Function1<? super EnumC6925c, Unit> function1 = this.onStateChangedListener;
        if (function1 != null) {
            function1.invoke(EnumC6925c.Indeterminate);
        }
        refreshDrawableState();
    }

    public final void setOnStateChangedListener(Function1<? super EnumC6925c, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.onStateChangedListener = block;
    }

    public final void setState(EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        int i10 = C6926d.f25466a[state.ordinal()];
        if (i10 == 1) {
            setChecked(false);
        } else if (i10 == 2) {
            setIndeterminate(true);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setChecked(true);
        }
    }

    public final void setStateQuietly(EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        m24182b(state, this.onStateChangedListener);
    }

    public /* synthetic */ ConstructHybridCheckBox(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C7204R.attr.checkboxStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructHybridCheckBox(Context context, AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        setOnToggleListener(new C6923a());
    }
}
