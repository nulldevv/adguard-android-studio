package p189S8;

import p179R8.Channel7;
import p179R8.Produce3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: S8.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"S8/h", "S8/i", "S8/j", "S8/k", "S8/l", "S8/m"}, m34209d2 = {}, m34210k = 4, m34211mv = {1, 8, 0})
public final class C2018g {
    /* JADX INFO: renamed from: a */
    public static final <T> SharedFlow2<T> m11036a(SharedFlow<T> sharedFlow) {
        return Share2.m11055a(sharedFlow);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> StateFlow2<T> m11037b(StateFlow<T> stateFlow) {
        return Share2.m11056b(stateFlow);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Flow3<T> m11038c(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders5.m11044a(function2);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> Flow3<T> m11039d(Flow3<? extends T> flow3) {
        return Distinct2.m11051a(flow3);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Object m11040e(FlowCollector<? super T> flowCollector, Channel7<? extends T> channel7, Continuation<? super Unit> continuation) {
        return Channels.m11047b(flowCollector, channel7, continuation);
    }

    /* JADX INFO: renamed from: f */
    public static final void m11041f(FlowCollector<?> flowCollector) {
        Emitters2.m11054a(flowCollector);
    }

    /* JADX INFO: renamed from: g */
    public static final <T> Flow3<T> m11042g(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders5.m11045b(function2);
    }

    /* JADX INFO: renamed from: h */
    public static final <T> Flow3<T> m11043h(Flow3<? extends T> flow3, CoroutineContext4 coroutineContext4) {
        return Context2.m11050b(flow3, coroutineContext4);
    }
}
