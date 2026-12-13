package p159P8;

import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"P8/h", "P8/i"}, m34209d2 = {}, m34210k = 4, m34211mv = {1, 8, 0})
public final class C1748g {
    /* JADX INFO: renamed from: a */
    public static final Job3 m9951a(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return C1752i.m9958a(coroutineScope, coroutineContext4, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> T m9953c(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        return (T) Builders2.m9956a(coroutineContext4, function2);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Object m9955e(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return C1752i.m9960c(coroutineContext4, function2, continuation);
    }
}
