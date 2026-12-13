package p243a8;

import ch.qos.logback.core.CoreConstants;
import p215X7.Job3;
import p233Z7.BufferOverflow;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p520b8.ChannelFlow5;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.q, reason: use source file name */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096Aø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m19802d2 = {"La8/q;", "T", "La8/w;", "", "Lb8/m;", "flow", "LX7/n0;", "job", "<init>", "(La8/w;LX7/n0;)V", "La8/f;", "collector", "", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "La8/e;", "b", "(Lr6/g;ILZ7/a;)La8/e;", "e", "LX7/n0;", "getValue", "()Ljava/lang/Object;", "value", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Share4<T> implements StateFlow2<T>, Flow3, ChannelFlow5<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Job3 job;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ StateFlow2<T> f7150i;

    /* JADX WARN: Multi-variable type inference failed */
    public Share4(StateFlow2<? extends T> stateFlow2, Job3 job3) {
        this.job = job3;
        this.f7150i = stateFlow2;
    }

    @Override // p520b8.ChannelFlow5
    /* JADX INFO: renamed from: b */
    public Flow3<T> mo8929b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return StateFlow4.m8986d(this, context, capacity, onBufferOverflow);
    }

    @Override // p243a8.SharedFlow2, p243a8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<?> continuation) {
        return this.f7150i.collect(flowCollector, continuation);
    }

    @Override // p243a8.StateFlow2
    public T getValue() {
        return this.f7150i.getValue();
    }
}
