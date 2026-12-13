package p281b5;

import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIP;
import com.google.android.material.snackbar.Snackbar;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b5.b, reason: use source file name */
/* JADX INFO: compiled from: ProgressSnackbarWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lb5/b;", "Lb5/c;", "", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "contentView", "<init>", "(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;)V", "", "value", "Le7/E;", "e", "(I)V", "f", "b", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "getContentView", "()Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProgressSnackbarWrapper extends SnackbarWrapper {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConstructITIP contentView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressSnackbarWrapper(Snackbar snackbar, ConstructITIP constructITIP) {
        super(snackbar);
        Intrinsics3.m34267g(snackbar, "snackbar");
        this.contentView = constructITIP;
    }

    /* JADX INFO: renamed from: e */
    public void m15547e(int value) {
        ConstructITIP constructITIP = this.contentView;
        if (constructITIP != null) {
            constructITIP.setProgress(value);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m15548f(int value) {
        getSnackbar().show();
        m15547e(value);
    }
}
