package p523o2;

import android.os.Looper;
import p402p2.C6849F;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o2.g */
/* JADX INFO: compiled from: KitUncaughtErrorHandler.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"", "failure", "Lm6/E;", "a", "(Ljava/lang/Throwable;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C6789g {
    /* JADX INFO: renamed from: a */
    public static final void m22542a(Throwable failure) {
        Intrinsics.m19859f(failure, "failure");
        if (!C6849F.m22960c(failure) || Intrinsics.m19854a(Looper.myLooper(), Looper.getMainLooper())) {
            C6785c.m22533d(failure);
        }
    }
}
