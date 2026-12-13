package p189S8;

import ch.qos.logback.core.CoreConstants;
import p159P8.Job3;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p559T8.ChannelFlow4;
import p559T8.ChannelFlow5;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S8.j, reason: use source file name */
/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"T", "LS8/e;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "b", "(LS8/e;Lj7/g;)LS8/e;", "Le7/E;", "a", "(Lj7/g;)V", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Context2 {
    /* JADX INFO: renamed from: a */
    public static final void m11049a(CoroutineContext4 coroutineContext4) {
        if (coroutineContext4.get(Job3.INSTANCE) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext4).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <T> Flow3<T> m11050b(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4) {
        m11049a(coroutineContext4);
        if (Intrinsics3.m34262b(coroutineContext4, CoroutineContextImpl4.f36107e)) {
            return flow3;
        }
        return flow3 instanceof ChannelFlow5 ? ChannelFlow5.a.m11690a((ChannelFlow5) flow3, coroutineContext4, 0, null, 6, null) : new ChannelFlow4(flow3, coroutineContext4, 0, null, 12, null);
    }
}
