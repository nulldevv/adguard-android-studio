package com.adguard.android.ui.fragment.protection;

import G5.e;
import G5.f;
import N8.o;
import android.text.Editable;
import android.text.TextWatcher;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT;
import e.l;

/** TextView.kt */
@kotlin.Metadata(
    d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\u0010\u0010\u000e\u00a8\u0006\u0011\u00b8\u0006\u0000"},
    d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class TrackingProtectionFragment$M$a$a implements TextWatcher {
    public final ConstructLEIT e;

    public TrackingProtectionFragment$M$a$a(ConstructLEIT constructLEIT) {
        this.e = constructLEIT;
    }

    public void afterTextChanged(Editable editable) {
        String trimmedText = this.e.getTrimmedText();
        if (trimmedText != null && !o.y(trimmedText) && !f.d(G5.e.n, trimmedText, false, 2, null)) {
            this.e.y(l.QC, 1);
        } else {
            this.e.v();
        }
    }

    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
    }

    public void onTextChanged(CharSequence text, int start, int before, int count) {
    }
}
