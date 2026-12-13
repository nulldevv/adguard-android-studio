package p224Y7;

import ch.qos.logback.core.CoreConstants;
import p215X7.CoroutineExceptionHandler;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Y7.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidExceptionPreHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LY7/b;", "Lr6/a;", "LX7/E;", "<init>", "()V", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Lm6/E;", "J", "(Lr6/g;Ljava/lang/Throwable;)V", "", "_preHandler", "Ljava/lang/Object;", "kotlinx-coroutines-android"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class AndroidExceptionPreHandler extends CoroutineContextImpl implements CoroutineExceptionHandler {
    private volatile Object _preHandler;

    public AndroidExceptionPreHandler() {
        super(CoroutineExceptionHandler.INSTANCE);
        this._preHandler = this;
    }

    @Override // p215X7.CoroutineExceptionHandler
    /* JADX INFO: renamed from: J */
    public void mo7824J(CoroutineContext4 context, Throwable exception) {
    }
}
