package p559T8;

import p179R8.Channel8;
import p189S8.FlowCollector;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: T8.s, reason: use source file name */
/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m34209d2 = {"LT8/s;", "T", "LS8/f;", "LR8/u;", "channel", "<init>", "(LR8/u;)V", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "e", "LR8/u;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SendingCollector<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Channel8<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public SendingCollector(Channel8<? super T> channel8) {
        this.channel = channel8;
    }

    @Override // p189S8.FlowCollector
    public Object emit(T t10, Continuation<? super Unit> continuation) {
        Object objMo10424a = this.channel.mo10424a(t10, continuation);
        return objMo10424a == Intrinsics2.m33856d() ? objMo10424a : Unit.f31232a;
    }
}
