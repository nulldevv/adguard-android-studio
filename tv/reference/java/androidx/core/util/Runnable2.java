package androidx.core.util;

import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.util.RunnableKt, reason: use source file name */
/* JADX INFO: compiled from: Runnable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lr6/d;", "Lm6/E;", "Ljava/lang/Runnable;", "asRunnable", "(Lr6/d;)Ljava/lang/Runnable;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Runnable2 {
    public static final Runnable asRunnable(Continuation<? super Unit> continuation) {
        return new ContinuationRunnable(continuation);
    }
}
