package p003A2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.w, reason: use source file name */
/* JADX INFO: compiled from: ThreadExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Ljava/lang/Thread;", "", "millis", "Lm6/E;", "b", "(Ljava/lang/Thread;J)V", "a", "(Ljava/lang/Thread;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ThreadExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m114a(Thread thread) {
        Intrinsics.m19859f(thread, "<this>");
        try {
            thread.interrupt();
        } catch (Exception e9) {
            Commons.m87a().warn("An error occurred while thread interrupting", e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m115b(Thread thread, long j9) {
        Intrinsics.m19859f(thread, "<this>");
        try {
            thread.join(j9);
        } catch (Exception e9) {
            Commons.m87a().warn("An error occurred while thread joining with " + j9 + " ms", e9);
        }
    }
}
