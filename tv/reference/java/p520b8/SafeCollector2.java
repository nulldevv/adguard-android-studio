package p520b8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: b8.n, reason: use source file name */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m19802d2 = {"Lb8/n;", "Lr6/d;", "", "<init>", "()V", "Lm6/o;", "result", "Lm6/E;", "resumeWith", "(Ljava/lang/Object;)V", "Lr6/g;", IntegerTokenConverter.CONVERTER_KEY, "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SafeCollector2 implements Continuation<Object> {

    /* JADX INFO: renamed from: e */
    public static final SafeCollector2 f8387e = new SafeCollector2();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final CoroutineContext4 context = CoroutineContextImpl4.f20125e;

    @Override // p426r6.Continuation
    public CoroutineContext4 getContext() {
        return context;
    }

    @Override // p426r6.Continuation
    public void resumeWith(Object result) {
    }
}
