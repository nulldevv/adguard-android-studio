package androidx.p516lifecycle;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import p215X7.CoroutineScope;
import p215X7.Job5;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.CloseableCoroutineScope, reason: use source file name */
/* JADX INFO: compiled from: ViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Landroidx/lifecycle/CloseableCoroutineScope;", "Ljava/io/Closeable;", "LX7/G;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lr6/g;)V", "Lm6/E;", "close", "()V", "coroutineContext", "Lr6/g;", "getCoroutineContext", "()Lr6/g;", "lifecycle-viewmodel-ktx_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ViewModel2 implements Closeable, CoroutineScope {
    private final CoroutineContext4 coroutineContext;

    public ViewModel2(CoroutineContext4 context) {
        Intrinsics.m19859f(context, "context");
        this.coroutineContext = context;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Job5.m8013d(getCoroutineContext(), null, 1, null);
    }

    @Override // p215X7.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.coroutineContext;
    }
}
