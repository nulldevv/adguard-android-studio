package p466r7;

import p323e7.C8050b;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: r7.a, reason: use source file name */
/* JADX INFO: compiled from: AutoCloseableJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ljava/lang/AutoCloseable;", "", "cause", "Le7/E;", "a", "(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V", "kotlin-stdlib-jdk7"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class AutoCloseableJVM {
    /* JADX INFO: renamed from: a */
    public static final void m37778a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                C8050b.m27653a(th, th2);
            }
        }
    }
}
