package p559T8;

import ch.qos.logback.core.CoreConstants;
import p179R8.BufferOverflow;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: T8.g, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m34209d2 = {"LT8/g;", "T", "LT8/f;", "LS8/e;", "flow", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(LS8/e;Lj7/g;ILR8/a;)V", "LT8/d;", "f", "(Lj7/g;ILR8/a;)LT8/d;", "LS8/f;", "collector", "Le7/E;", "m", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ChannelFlow4<T> extends ChannelFlow3<T, T> {
    public /* synthetic */ ChannelFlow4(Flow3 flow3, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(flow3, (i11 & 2) != 0 ? CoroutineContextImpl4.f36107e : coroutineContext4, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // p559T8.ChannelFlow
    /* JADX INFO: renamed from: f */
    public ChannelFlow<T> mo11034f(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow) {
        return new ChannelFlow4(this.flow, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p559T8.ChannelFlow3
    /* JADX INFO: renamed from: m */
    public Object mo11687m(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect((FlowCollector<? super S>) flowCollector, continuation);
        return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
    }

    public ChannelFlow4(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        super(flow3, coroutineContext4, i10, bufferOverflow);
    }
}
