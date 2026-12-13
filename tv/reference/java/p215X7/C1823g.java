package p215X7;

import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"X7/h", "X7/i"}, m19802d2 = {}, m19803k = 4, m19804mv = {1, 8, 0})
public final class C1823g {
    /* JADX INFO: renamed from: a */
    public static final Job3 m7940a(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return C1827i.m7947a(coroutineScope, coroutineContext4, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> T m7942c(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        return (T) Builders2.m7945a(coroutineContext4, function2);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Object m7944e(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return C1827i.m7949c(coroutineContext4, function2, continuation);
    }
}
