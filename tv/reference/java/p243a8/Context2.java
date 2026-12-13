package p243a8;

import ch.qos.logback.core.CoreConstants;
import p215X7.Job3;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p520b8.ChannelFlow4;
import p520b8.ChannelFlow5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a8.j, reason: use source file name */
/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"T", "La8/e;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "b", "(La8/e;Lr6/g;)La8/e;", "Lm6/E;", "a", "(Lr6/g;)V", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Context2 {
    /* JADX INFO: renamed from: a */
    public static final void m8920a(CoroutineContext4 coroutineContext4) {
        if (coroutineContext4.get(Job3.INSTANCE) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext4).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <T> Flow3<T> m8921b(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4) {
        m8920a(coroutineContext4);
        if (Intrinsics.m19854a(coroutineContext4, CoroutineContextImpl4.f20125e)) {
            return flow3;
        }
        return flow3 instanceof ChannelFlow5 ? ChannelFlow5.a.m10089a((ChannelFlow5) flow3, coroutineContext4, 0, null, 6, null) : new ChannelFlow4(flow3, coroutineContext4, 0, null, 12, null);
    }
}
