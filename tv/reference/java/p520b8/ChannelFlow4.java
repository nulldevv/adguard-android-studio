package p520b8;

import ch.qos.logback.core.CoreConstants;
import p233Z7.BufferOverflow;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: b8.g, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m19802d2 = {"Lb8/g;", "T", "Lb8/f;", "La8/e;", "flow", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "<init>", "(La8/e;Lr6/g;ILZ7/a;)V", "Lb8/d;", "f", "(Lr6/g;ILZ7/a;)Lb8/d;", "La8/f;", "collector", "Lm6/E;", "m", "(La8/f;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ChannelFlow4<T> extends ChannelFlow3<T, T> {
    public /* synthetic */ ChannelFlow4(Flow3 flow3, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(flow3, (i10 & 2) != 0 ? CoroutineContextImpl4.f20125e : coroutineContext4, (i10 & 4) != 0 ? -3 : i9, (i10 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // p520b8.ChannelFlow
    /* JADX INFO: renamed from: f */
    public ChannelFlow<T> mo8905f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return new ChannelFlow4(this.flow, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p520b8.ChannelFlow3
    /* JADX INFO: renamed from: m */
    public Object mo10086m(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect((FlowCollector<? super S>) flowCollector, continuation);
        return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
    }

    public ChannelFlow4(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        super(flow3, coroutineContext4, i9, bufferOverflow);
    }
}
