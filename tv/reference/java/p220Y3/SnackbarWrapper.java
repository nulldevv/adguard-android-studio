package p220Y3;

import com.google.android.material.snackbar.Snackbar;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y3.b, reason: use source file name */
/* JADX INFO: compiled from: SnackbarWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LY3/b;", "", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "<init>", "(Lcom/google/android/material/snackbar/Snackbar;)V", "Lm6/E;", "b", "()V", "a", "Lcom/google/android/material/snackbar/Snackbar;", "getSnackbar", "()Lcom/google/android/material/snackbar/Snackbar;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class SnackbarWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Snackbar snackbar;

    public SnackbarWrapper(Snackbar snackbar) {
        Intrinsics.m19859f(snackbar, "snackbar");
        this.snackbar = snackbar;
    }

    /* JADX INFO: renamed from: a */
    public final void m8105a() {
        this.snackbar.dismiss();
    }

    /* JADX INFO: renamed from: b */
    public final void m8106b() {
        this.snackbar.show();
    }
}
