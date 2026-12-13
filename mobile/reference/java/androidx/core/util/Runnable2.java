package androidx.core.util;

import p323e7.Unit;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.util.RunnableKt, reason: use source file name */
/* JADX INFO: compiled from: Runnable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lj7/d;", "Le7/E;", "Ljava/lang/Runnable;", "asRunnable", "(Lj7/d;)Ljava/lang/Runnable;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Runnable2 {
    public static final Runnable asRunnable(Continuation<? super Unit> continuation) {
        return new ContinuationRunnable(continuation);
    }
}
