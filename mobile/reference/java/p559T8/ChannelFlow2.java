package p559T8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p189S8.FlowCollector;
import p209U8.ThreadContext;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: T8.e, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a]\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m34209d2 = {"T", "LS8/f;", "Lj7/g;", "emitContext", DateTokenConverter.CONVERTER_KEY, "(LS8/f;Lj7/g;)LS8/f;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "Lj7/d;", "block", "b", "(Lj7/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ChannelFlow2 {
    /* JADX INFO: renamed from: b */
    public static final <T, V> Object m11681b(CoroutineContext4 coroutineContext4, V v10, Object obj, Function2<? super V, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        Object objM11914c = ThreadContext.m11914c(coroutineContext4, obj);
        try {
            Object objMo40893invoke = ((Function2) TypeIntrinsics.m34234f(function2, 2)).mo40893invoke(v10, new ChannelFlow6(continuation, coroutineContext4));
            ThreadContext.m11912a(coroutineContext4, objM11914c);
            if (objMo40893invoke == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            return objMo40893invoke;
        } catch (Throwable th) {
            ThreadContext.m11912a(coroutineContext4, objM11914c);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m11682c(CoroutineContext4 coroutineContext4, Object obj, Object obj2, Function2 function2, Continuation continuation, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = ThreadContext.m11913b(coroutineContext4);
        }
        return m11681b(coroutineContext4, obj, obj2, function2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final <T> FlowCollector<T> m11683d(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        return flowCollector instanceof SendingCollector ? flowCollector : new ChannelFlow7(flowCollector, coroutineContext4);
    }
}
