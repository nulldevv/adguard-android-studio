package p520b8;

import p233Z7.Channel8;
import p243a8.FlowCollector;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: b8.s, reason: use source file name */
/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m19802d2 = {"Lb8/s;", "T", "La8/f;", "LZ7/u;", "channel", "<init>", "(LZ7/u;)V", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "e", "LZ7/u;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SendingCollector<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Channel8<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public SendingCollector(Channel8<? super T> channel8) {
        this.channel = channel8;
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objMo8541d = this.channel.mo8541d(t9, continuation);
        return objMo8541d == Intrinsics3.m23916d() ? objMo8541d : Unit.f18551a;
    }
}
