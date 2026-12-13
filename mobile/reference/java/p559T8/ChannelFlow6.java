package p559T8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p400l7.CoroutineStackFrame;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: T8.t, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m34209d2 = {"LT8/t;", "T", "Lj7/d;", "Ll7/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lj7/d;Lj7/g;)V", "Le7/o;", "result", "Le7/E;", "resumeWith", "(Ljava/lang/Object;)V", "e", "Lj7/d;", IntegerTokenConverter.CONVERTER_KEY, "Lj7/g;", "getContext", "()Lj7/g;", "getCallerFrame", "()Ll7/e;", "callerFrame", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ChannelFlow6<T> implements Continuation<T>, CoroutineStackFrame {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Continuation<T> uCont;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlow6(Continuation<? super T> continuation, CoroutineContext4 coroutineContext4) {
        this.uCont = continuation;
        this.context = coroutineContext4;
    }

    @Override // p400l7.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.uCont;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p378j7.Continuation
    public CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p378j7.Continuation
    public void resumeWith(Object result) {
        this.uCont.resumeWith(result);
    }
}
