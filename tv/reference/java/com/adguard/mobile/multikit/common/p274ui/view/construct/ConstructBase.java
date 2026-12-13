package com.adguard.mobile.multikit.common.p274ui.view.construct;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import androidx.customview.view.AbsSavedState;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase;
import p003A2.StringExtensions;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p197V7.StringsJVM;
import p211X3.Snack;
import p362l2.C6505e;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstructBase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u000256B9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0015H$¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00102R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00104¨\u00067"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Landroid/widget/LinearLayout;", "", "layoutId", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(ILandroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "listener", "Lm6/E;", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;", "setOnLayoutChangedListener", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;)V", "", "enabled", "setEnabled", "(Z)V", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "", "e", "Ljava/lang/String;", "disabledMessage", "Lkotlin/Function0;", "LB6/a;", "disabledLambda", "Landroid/view/View$OnClickListener;", "a", "SavedState", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ConstructBase extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String disabledMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> disabledLambda;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View.OnClickListener onClickListener;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$a */
    /* JADX INFO: compiled from: ConstructBase.kt */
    @FunctionalInterface
    @Metadata(m19801d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;", "", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface InterfaceC4325a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructBase(@LayoutRes int i9, Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.m19859f(context, "context");
        LayoutInflater.from(context).inflate(i9, this);
        mo12167i(attributeSet, i10, i11);
        super.setOnClickListener(new View.OnClickListener() { // from class: i4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConstructBase.m12166h(this.f13910e, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m12166h(ConstructBase this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        if (this$0.isAttachedToWindow()) {
            if (this$0.disabledLambda != null && this$0.isEnabled()) {
                InterfaceC0107a<Unit> interfaceC0107a = this$0.disabledLambda;
                if (interfaceC0107a != null) {
                    interfaceC0107a.invoke();
                    return;
                }
                return;
            }
            String str = this$0.disabledMessage;
            if (str == null || str.length() == 0 || !this$0.isEnabled()) {
                View.OnClickListener onClickListener = this$0.onClickListener;
                Intrinsics.m19856c(view);
                this$0.mo12168j(onClickListener, view);
            } else {
                Intrinsics.m19856c(view);
                Snack snack = new Snack(view);
                String str2 = this$0.disabledMessage;
                Intrinsics.m19856c(str2);
                ((Snack) snack.m7526r(str2)).m7528t();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo12167i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes);

    /* JADX INFO: renamed from: j */
    public abstract void mo12168j(View.OnClickListener onClickListener, View v9);

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l9, int t9, int r9, int b9) {
        super.onLayout(changed, l9, t9, r9, b9);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        if (savedState == null) {
            if (state != null) {
                super.onRestoreInstanceState(state);
                return;
            }
            return;
        }
        Parcelable superState = savedState.getSuperState();
        if (superState != null) {
            super.onRestoreInstanceState(superState);
        }
        ConstructEditText constructEditText = (ConstructEditText) findViewById(C6505e.f17044j);
        if (constructEditText == null) {
            return;
        }
        constructEditText.setTextQuietly(savedState.getText());
        Integer selectionEnd = savedState.getSelectionEnd();
        if (selectionEnd != null) {
            constructEditText.setSelection(_Ranges.m2281e(selectionEnd.intValue(), savedState.getText().length()));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = AbsSavedState.EMPTY_STATE;
        }
        ConstructEditText constructEditText = (ConstructEditText) findViewById(C6505e.f17044j);
        if (constructEditText == null) {
            return parcelableOnSaveInstanceState;
        }
        Editable text = constructEditText.getText();
        String strM109d = StringExtensions.m109d(text != null ? text.toString() : null);
        if (strM109d == null) {
            return parcelableOnSaveInstanceState;
        }
        Intrinsics.m19856c(parcelableOnSaveInstanceState);
        Integer numValueOf = Integer.valueOf(constructEditText.getSelectionEnd());
        return new SavedState(parcelableOnSaveInstanceState, strM109d, numValueOf.intValue() >= 0 ? numValueOf : null);
    }

    @Override // android.view.View
    @CallSuper
    public void setEnabled(boolean enabled) {
        String str;
        if (enabled) {
            this.disabledMessage = null;
            this.disabledLambda = null;
        }
        super.setEnabled(enabled || !(((str = this.disabledMessage) == null || StringsJVM.m7143y(str)) && this.disabledLambda == null));
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener listener) {
        this.onClickListener = listener;
    }

    public final void setOnLayoutChangedListener(InterfaceC4325a listener) {
        Intrinsics.m19859f(listener, "listener");
    }

    /* JADX INFO: compiled from: ConstructBase.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0014B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "Landroidx/customview/view/AbsSavedState;", "Landroid/os/Parcelable;", "superState", "", "text", "", "selectionEnd", "<init>", "(Landroid/os/Parcelable;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "dest", "flags", "Lm6/E;", "writeToParcel", "(Landroid/os/Parcel;I)V", "e", "Ljava/lang/String;", "b", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class SavedState extends AbsSavedState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String text;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Integer selectionEnd;
        public static final Parcelable.Creator<SavedState> CREATOR = new C4323a();

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$a */
        /* JADX INFO: compiled from: ConstructBase.kt */
        @Metadata(m19801d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState$a", "Landroid/os/Parcelable$Creator;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "", "size", "", "b", "(I)[Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C4323a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                Intrinsics.m19859f(source, "source");
                return new SavedState(source);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, String text, Integer num) {
            super(superState);
            Intrinsics.m19859f(superState, "superState");
            Intrinsics.m19859f(text, "text");
            this.text = text;
            this.selectionEnd = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getSelectionEnd() {
            return this.selectionEnd;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            Intrinsics.m19859f(dest, "dest");
            super.writeToParcel(dest, flags);
            dest.writeString(this.text);
            Integer num = this.selectionEnd;
            dest.writeInt(num != null ? num.intValue() : -1);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics.m19859f(source, "source");
            String string = source.readString();
            this.text = string == null ? "" : string;
            Integer numValueOf = Integer.valueOf(source.readInt());
            this.selectionEnd = numValueOf.intValue() < 0 ? null : numValueOf;
        }
    }
}
