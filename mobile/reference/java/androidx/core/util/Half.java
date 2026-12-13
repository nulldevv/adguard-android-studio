package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.annotation.RequiresApi;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.util.HalfKt, reason: use source file name */
/* JADX INFO: compiled from: Half.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\n\n\u0002\u0010\u000e\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0087\b¨\u0006\u0006"}, m34209d2 = {"toHalf", "Landroid/util/Half;", "", "", "", "", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
@SuppressLint({"ClassVerificationFailure"})
public final class Half {
    @RequiresApi(26)
    public static final android.util.Half toHalf(short s10) {
        return android.util.Half.valueOf(s10);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(float f10) {
        return android.util.Half.valueOf(f10);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(String str) {
        return android.util.Half.valueOf(str);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(double d10) {
        return android.util.Half.valueOf((float) d10);
    }
}
