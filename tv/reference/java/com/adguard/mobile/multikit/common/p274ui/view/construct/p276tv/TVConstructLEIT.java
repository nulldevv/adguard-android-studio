package com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import p175T3.RequestFocusExtensions;
import p362l2.C6502b;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TVConstructLEIT.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "Lm6/E;", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "selStart", "selEnd", "c", "(II)V", "r", "Ljava/lang/Integer;", "savedLength", "s", "savedPos", "t", "Z", "endCursorByUser", "u", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TVConstructLEIT extends ConstructLEIT implements ConstructEditText.InterfaceC4310a {

    /* JADX INFO: renamed from: v */
    public static final AsyncLoggerDecorator f11163v = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TVConstructLEIT.class)));

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Integer savedLength;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Integer savedPos;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean endCursorByUser;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TVConstructLEIT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m12292q(TVConstructLEIT this$0, View view, int i9, KeyEvent keyEvent) {
        Intrinsics.m19859f(this$0, "this$0");
        Integer numValueOf = keyEvent != null ? Integer.valueOf(keyEvent.getKeyCode()) : null;
        boolean z9 = true;
        if ((numValueOf == null || numValueOf.intValue() != 22) && (numValueOf == null || numValueOf.intValue() != 20)) {
            z9 = false;
        }
        this$0.endCursorByUser = z9;
        return false;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText.InterfaceC4310a
    /* JADX INFO: renamed from: c */
    public void mo12139c(int selStart, int selEnd) {
        Editable text;
        Integer num;
        ConstructEditText editTextView = getEditTextView();
        if (editTextView == null || (text = editTextView.getText()) == null) {
            return;
        }
        int length = text.length();
        if (selStart == length && (num = this.savedLength) != null && num.intValue() == length && !this.endCursorByUser) {
            try {
                Integer num2 = this.savedPos;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    ConstructEditText editTextView2 = getEditTextView();
                    if (editTextView2 != null) {
                        editTextView2.setSelection(iIntValue);
                    }
                }
            } catch (Exception e9) {
                f11163v.error("The error occurred while trying to make text selection", e9);
            }
        }
        this.savedLength = Integer.valueOf(length);
        this.endCursorByUser = false;
        this.savedPos = Integer.valueOf(selStart);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ConstructEditText editTextView = getEditTextView();
        if (editTextView != null) {
            editTextView.m12137b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ConstructEditText editTextView = getEditTextView();
        if (editTextView != null) {
            editTextView.m12138c(this);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        ConstructEditText editTextView;
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (!gainFocus || (editTextView = getEditTextView()) == null) {
            return;
        }
        RequestFocusExtensions.m6323e(editTextView, 0L, false, 3, null);
    }

    public /* synthetic */ TVConstructLEIT(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16924F : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TVConstructLEIT(Context context, AttributeSet attributeSet, @AttrRes int i9, @StyleRes int i10) {
        super(context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
        ConstructEditText editTextView = getEditTextView();
        if (editTextView != null) {
            editTextView.setOnKeyListener(new View.OnKeyListener() { // from class: l4.a
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                    return TVConstructLEIT.m12292q(this.f17538e, view, i11, keyEvent);
                }
            });
        }
    }
}
