package com.adguard.android.ui.fragment.protection;

import android.text.Editable;
import android.text.TextWatcher;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT;
import e.l;

/** TrackingProtectionFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"},
    d2 = {"com/adguard/android/ui/fragment/protection/TrackingProtectionFragment$J$a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class TrackingProtectionFragment$J$a$a implements TextWatcher {
    public final ConstructLEIT e;

    public TrackingProtectionFragment$J$a$a(ConstructLEIT constructLEIT) {
        this.e = constructLEIT;
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int n2, int n3, int n4) {
    }

    public void onTextChanged(CharSequence charSequence, int n2, int n3, int n4) {
        if ((charSequence = charSequence != null ? ((Object)charSequence).toString() : null) != null && charSequence.length() != 0) {
            this.e.v();
        } else {
            this.e.y(l.VB, 1);
        }
    }
}
