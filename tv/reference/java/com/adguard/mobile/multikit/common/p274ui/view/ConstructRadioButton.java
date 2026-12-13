package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.C4606R;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstructRadioButton.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructRadioButton;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "performClick", "", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public class ConstructRadioButton extends ConstructCheckBox {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // android.widget.CompoundButton, android.view.View
    public boolean performClick() {
        if (isChecked()) {
            return true;
        }
        return super.performClick();
    }

    public /* synthetic */ ConstructRadioButton(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? C4606R.attr.checkboxStyle : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructRadioButton(Context context, AttributeSet attributeSet, @AttrRes int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
    }
}
