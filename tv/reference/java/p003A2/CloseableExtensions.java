package p003A2;

import java.io.Closeable;
import java.io.IOException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.f, reason: use source file name */
/* JADX INFO: compiled from: CloseableExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ljava/io/Closeable;", "Lm6/E;", "a", "(Ljava/io/Closeable;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class CloseableExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m84a(Closeable closeable) {
        Intrinsics.m19859f(closeable, "<this>");
        try {
            closeable.close();
        } catch (IOException e9) {
            Commons.m87a().debug("Suppressing an error while closing a Closeable\n", e9);
        }
    }
}
