package p496y6;

import java.io.IOException;
import p376m6.C6618b;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: y6.c, reason: use source file name */
/* JADX INFO: compiled from: Closeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Ljava/io/Closeable;", "", "cause", "Lm6/E;", "a", "(Ljava/io/Closeable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Closeable {
    /* JADX INFO: renamed from: a */
    public static final void m26207a(java.io.Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C6618b.m21597a(th, th2);
            }
        }
    }
}
