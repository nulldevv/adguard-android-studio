package p569l3;

import android.os.Looper;
import p407m3.C9570G;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l3.g */
/* JADX INFO: compiled from: KitUncaughtErrorHandler.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"", "failure", "Le7/E;", "a", "(Ljava/lang/Throwable;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C9491g {
    /* JADX INFO: renamed from: a */
    public static final void m34363a(Throwable failure) {
        Intrinsics3.m34267g(failure, "failure");
        if (!C9570G.m34941c(failure) || Intrinsics3.m34262b(Looper.myLooper(), Looper.getMainLooper())) {
            C9487c.m34354d(failure);
        }
    }
}
