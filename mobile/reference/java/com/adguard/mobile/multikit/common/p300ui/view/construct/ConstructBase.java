package com.adguard.mobile.multikit.common.p300ui.view.construct;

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
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase;
import p139N8.StringsJVM;
import p266a5.Snack;
import p323e7.Unit;
import p363i3.C8499f;
import p488t7.InterfaceC10177a;
import p528x3.StringExtensions3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ConstructBase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u000278B9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0015H$¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Landroid/widget/LinearLayout;", "", "layoutId", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(ILandroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "listener", "Le7/E;", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;", "setOnLayoutChangedListener", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;)V", "", "enabled", "setEnabled", "(Z)V", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "", "e", "Ljava/lang/String;", "disabledMessage", "Lkotlin/Function0;", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "disabledLambda", "j", "Landroid/view/View$OnClickListener;", "a", "SavedState", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ConstructBase extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String disabledMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> disabledLambda;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View.OnClickListener onClickListener;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$a */
    /* JADX INFO: compiled from: ConstructBase.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;", "", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6944a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructBase(@LayoutRes int i10, Context context, AttributeSet attributeSet, int i11, @StyleRes int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics3.m34267g(context, "context");
        LayoutInflater.from(context).inflate(i10, this);
        mo23418p(attributeSet, i11, i12);
        super.setOnClickListener(new View.OnClickListener() { // from class: o5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConstructBase.m24246o(this.f38787e, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final void m24246o(ConstructBase this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (this$0.isAttachedToWindow()) {
            if (this$0.disabledLambda != null && this$0.isEnabled()) {
                InterfaceC10177a<Unit> interfaceC10177a = this$0.disabledLambda;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                    return;
                }
                return;
            }
            String str = this$0.disabledMessage;
            if (str == null || str.length() == 0 || !this$0.isEnabled()) {
                View.OnClickListener onClickListener = this$0.onClickListener;
                Intrinsics3.m34264d(view);
                this$0.mo23419q(onClickListener, view);
            } else {
                Intrinsics3.m34264d(view);
                Snack snack = new Snack(view);
                String str2 = this$0.disabledMessage;
                Intrinsics3.m34264d(str2);
                ((Snack) snack.m14366v(str2)).m14369y();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        super.onLayout(changed, l10, t10, r10, b10);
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
        ConstructEditText constructEditText = (ConstructEditText) findViewById(C8499f.f33229i);
        if (constructEditText == null) {
            return;
        }
        constructEditText.setTextQuietly(savedState.getText());
        Integer selectionEnd = savedState.getSelectionEnd();
        if (selectionEnd != null) {
            constructEditText.setSelection(_Ranges.m40822f(selectionEnd.intValue(), savedState.getText().length()));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = AbsSavedState.EMPTY_STATE;
        }
        ConstructEditText constructEditText = (ConstructEditText) findViewById(C8499f.f33229i);
        if (constructEditText == null) {
            return parcelableOnSaveInstanceState;
        }
        Editable text = constructEditText.getText();
        String strM39840d = StringExtensions3.m39840d(text != null ? text.toString() : null);
        if (strM39840d == null) {
            return parcelableOnSaveInstanceState;
        }
        Intrinsics3.m34264d(parcelableOnSaveInstanceState);
        Integer numValueOf = Integer.valueOf(constructEditText.getSelectionEnd());
        return new SavedState(parcelableOnSaveInstanceState, strM39840d, numValueOf.intValue() >= 0 ? numValueOf : null);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes);

    /* JADX INFO: renamed from: q */
    public abstract void mo23419q(View.OnClickListener onClickListener, View v10);

    @Override // android.view.View
    @CallSuper
    public void setEnabled(boolean enabled) {
        String str;
        if (enabled) {
            this.disabledMessage = null;
            this.disabledLambda = null;
        }
        super.setEnabled(enabled || !(((str = this.disabledMessage) == null || StringsJVM.m8997y(str)) && this.disabledLambda == null));
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener listener) {
        this.onClickListener = listener;
    }

    public final void setOnLayoutChangedListener(InterfaceC6944a listener) {
        Intrinsics3.m34267g(listener, "listener");
    }

    /* JADX INFO: compiled from: ConstructBase.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0014B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "Landroidx/customview/view/AbsSavedState;", "Landroid/os/Parcelable;", "superState", "", "text", "", "selectionEnd", "<init>", "(Landroid/os/Parcelable;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "dest", "flags", "Le7/E;", "writeToParcel", "(Landroid/os/Parcel;I)V", "e", "Ljava/lang/String;", "b", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "j", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class SavedState extends AbsSavedState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String text;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Integer selectionEnd;
        public static final Parcelable.Creator<SavedState> CREATOR = new C6942a();

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$a */
        /* JADX INFO: compiled from: ConstructBase.kt */
        @Metadata(m34208d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState$a", "Landroid/os/Parcelable$Creator;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "", "size", "", "b", "(I)[Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$SavedState;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C6942a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                Intrinsics3.m34267g(source, "source");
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
            Intrinsics3.m34267g(superState, "superState");
            Intrinsics3.m34267g(text, "text");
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
            Intrinsics3.m34267g(dest, "dest");
            super.writeToParcel(dest, flags);
            dest.writeString(this.text);
            Integer num = this.selectionEnd;
            dest.writeInt(num != null ? num.intValue() : -1);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics3.m34267g(source, "source");
            String string = source.readString();
            this.text = string == null ? "" : string;
            Integer numValueOf = Integer.valueOf(source.readInt());
            this.selectionEnd = numValueOf.intValue() < 0 ? null : numValueOf;
        }
    }
}
