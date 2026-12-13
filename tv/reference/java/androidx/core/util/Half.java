package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.annotation.RequiresApi;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.util.HalfKt, reason: use source file name */
/* JADX INFO: compiled from: Half.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\n\n\u0002\u0010\u000e\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0087\b¨\u0006\u0006"}, m19802d2 = {"toHalf", "Landroid/util/Half;", "", "", "", "", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
@SuppressLint({"ClassVerificationFailure"})
public final class Half {
    @RequiresApi(26)
    public static final android.util.Half toHalf(short s9) {
        return android.util.Half.valueOf(s9);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(float f9) {
        return android.util.Half.valueOf(f9);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(String str) {
        return android.util.Half.valueOf(str);
    }

    @RequiresApi(26)
    public static final android.util.Half toHalf(double d9) {
        return android.util.Half.valueOf((float) d9);
    }
}
