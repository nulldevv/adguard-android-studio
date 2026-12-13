package p528x3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.x, reason: use source file name */
/* JADX INFO: compiled from: ThreadExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ljava/lang/Thread;", "", "millis", "Le7/E;", "b", "(Ljava/lang/Thread;J)V", "a", "(Ljava/lang/Thread;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ThreadExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m39845a(Thread thread) {
        Intrinsics3.m34267g(thread, "<this>");
        try {
            thread.interrupt();
        } catch (Exception e10) {
            Commons4.m39816a().warn("An error occurred while thread interrupting", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m39846b(Thread thread, long j10) {
        Intrinsics3.m34267g(thread, "<this>");
        try {
            thread.join(j10);
        } catch (Exception e10) {
            Commons4.m39816a().warn("An error occurred while thread joining with " + j10 + " ms", e10);
        }
    }
}
