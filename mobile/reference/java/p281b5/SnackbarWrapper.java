package p281b5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b5.c, reason: use source file name */
/* JADX INFO: compiled from: SnackbarWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lb5/c;", "", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "<init>", "(Lcom/google/android/material/snackbar/Snackbar;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "a", "", "visible", "c", "(Z)V", "Lcom/google/android/material/snackbar/Snackbar;", "b", "()Lcom/google/android/material/snackbar/Snackbar;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SnackbarWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Snackbar snackbar;

    public SnackbarWrapper(Snackbar snackbar) {
        Intrinsics3.m34267g(snackbar, "snackbar");
        this.snackbar = snackbar;
    }

    /* JADX INFO: renamed from: a */
    public final void m15549a() {
        this.snackbar.dismiss();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Snackbar getSnackbar() {
        return this.snackbar;
    }

    /* JADX INFO: renamed from: c */
    public final void m15551c(boolean visible) {
        if (visible) {
            this.snackbar.show();
        } else {
            this.snackbar.dismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m15552d() {
        this.snackbar.show();
    }
}
