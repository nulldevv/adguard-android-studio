package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.C4606R;
import p016B6.InterfaceC0107a;
import p362l2.C6502b;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 (2\u00020\u0001:\u0002\u001e)B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ!\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ+\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00162\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010\u0013\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006*"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "checked", "Lm6/E;", "setChecked", "(Z)V", "extraSpace", "", "onCreateDrawableState", "(I)[I", "state", "setIndeterminate", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "block", "setOnStateChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "setState", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V", "setStateQuietly", "newListener", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "Z", "indeterminateState", "j", "Lkotlin/jvm/functions/Function1;", "onStateChangedListener", "getState", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "k", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructHybridCheckBox extends ConstructCheckBox {

    /* JADX INFO: renamed from: l */
    public static final int[] f11026l = {C6502b.f16974o0};

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean indeterminateState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super EnumC4313c, Unit> onStateChangedListener;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$a */
    /* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4311a extends Lambda implements InterfaceC0107a<Unit> {
        public C4311a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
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
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "", "<init>", "(Ljava/lang/String;I)V", "Unchecked", "Indeterminate", "Checked", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC4313c {
        Unchecked,
        Indeterminate,
        Checked;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC4313c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$d */
    /* JADX INFO: compiled from: ConstructHybridCheckBox.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4314d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11030a;

        static {
            int[] iArr = new int[EnumC4313c.values().length];
            try {
                iArr[EnumC4313c.Unchecked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4313c.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4313c.Checked.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11030a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructHybridCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: b */
    public final void m12141b(EnumC4313c state, Function1<? super EnumC4313c, Unit> newListener) {
        Intrinsics.m19859f(state, "state");
        this.onStateChangedListener = null;
        setState(state);
        this.onStateChangedListener = newListener;
    }

    public final EnumC4313c getState() {
        if (this.indeterminateState) {
            return EnumC4313c.Indeterminate;
        }
        return isChecked() ? EnumC4313c.Checked : EnumC4313c.Unchecked;
    }

    @Override // com.google.android.material.checkbox.MaterialCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (this.indeterminateState) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f11026l);
        }
        Intrinsics.m19856c(iArrOnCreateDrawableState);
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
        Function1<? super EnumC4313c, Unit> function1 = this.onStateChangedListener;
        if (function1 != null) {
            function1.invoke(getState());
        }
    }

    public final void setIndeterminate(boolean state) {
        this.indeterminateState = state;
        Function1<? super EnumC4313c, Unit> function1 = this.onStateChangedListener;
        if (function1 != null) {
            function1.invoke(EnumC4313c.Indeterminate);
        }
        refreshDrawableState();
    }

    public final void setOnStateChangedListener(Function1<? super EnumC4313c, Unit> block) {
        Intrinsics.m19859f(block, "block");
        this.onStateChangedListener = block;
    }

    public final void setState(EnumC4313c state) {
        Intrinsics.m19859f(state, "state");
        int i9 = C4314d.f11030a[state.ordinal()];
        if (i9 == 1) {
            setChecked(false);
        } else if (i9 == 2) {
            setIndeterminate(true);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setChecked(true);
        }
    }

    public final void setStateQuietly(EnumC4313c state) {
        Intrinsics.m19859f(state, "state");
        m12141b(state, this.onStateChangedListener);
    }

    public /* synthetic */ ConstructHybridCheckBox(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? C4606R.attr.checkboxStyle : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructHybridCheckBox(Context context, AttributeSet attributeSet, @AttrRes int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        setOnToggleListener(new C4311a());
    }
}
