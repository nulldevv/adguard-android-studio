package p528x3;

import java.io.Closeable;
import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.f, reason: use source file name */
/* JADX INFO: compiled from: CloseableExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ljava/io/Closeable;", "Le7/E;", "a", "(Ljava/io/Closeable;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CloseableExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m39813a(Closeable closeable) {
        Intrinsics3.m34267g(closeable, "<this>");
        try {
            closeable.close();
        } catch (IOException e10) {
            Commons4.m39816a().debug("Suppressing an error while closing a Closeable\n", e10);
        }
    }
}
