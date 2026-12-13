package p169Q8;

import ch.qos.logback.core.CoreConstants;
import p159P8.CoroutineExceptionHandler;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Q8.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidExceptionPreHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LQ8/b;", "Lj7/a;", "LP8/E;", "<init>", "()V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Le7/E;", "R", "(Lj7/g;Ljava/lang/Throwable;)V", "", "_preHandler", "Ljava/lang/Object;", "kotlinx-coroutines-android"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class AndroidExceptionPreHandler extends CoroutineContextImpl implements CoroutineExceptionHandler {
    private volatile Object _preHandler;

    public AndroidExceptionPreHandler() {
        super(CoroutineExceptionHandler.INSTANCE);
        this._preHandler = this;
    }

    @Override // p159P8.CoroutineExceptionHandler
    /* JADX INFO: renamed from: R */
    public void mo9835R(CoroutineContext4 context, Throwable exception) {
    }
}
