package p243a8;

import p233Z7.Channel7;
import p233Z7.Produce3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: a8.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"a8/h", "a8/i", "a8/j", "a8/k", "a8/l", "a8/m"}, m19802d2 = {}, m19803k = 4, m19804mv = {1, 8, 0})
public final class C2057g {
    /* JADX INFO: renamed from: a */
    public static final <T> SharedFlow2<T> m8907a(SharedFlow<T> sharedFlow) {
        return Share2.m8926a(sharedFlow);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> StateFlow2<T> m8908b(StateFlow<T> stateFlow) {
        return Share2.m8927b(stateFlow);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Flow3<T> m8909c(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders5.m8915a(function2);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> Flow3<T> m8910d(Flow3<? extends T> flow3) {
        return Distinct2.m8922a(flow3);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Object m8911e(FlowCollector<? super T> flowCollector, Channel7<? extends T> channel7, Continuation<? super Unit> continuation) {
        return Channels.m8918b(flowCollector, channel7, continuation);
    }

    /* JADX INFO: renamed from: f */
    public static final void m8912f(FlowCollector<?> flowCollector) {
        Emitters2.m8925a(flowCollector);
    }

    /* JADX INFO: renamed from: g */
    public static final <T> Flow3<T> m8913g(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders5.m8916b(function2);
    }

    /* JADX INFO: renamed from: h */
    public static final <T> Flow3<T> m8914h(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4) {
        return Context2.m8921b(flow3, coroutineContext4);
    }
}
