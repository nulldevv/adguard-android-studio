package p520b8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p243a8.FlowCollector;
import p267c8.ThreadContext;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: b8.e, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a]\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m19802d2 = {"T", "La8/f;", "Lr6/g;", "emitContext", DateTokenConverter.CONVERTER_KEY, "(La8/f;Lr6/g;)La8/f;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "Lr6/d;", "block", "b", "(Lr6/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ChannelFlow2 {
    /* JADX INFO: renamed from: b */
    public static final <T, V> Object m10080b(CoroutineContext4 coroutineContext4, V v9, Object obj, Function2<? super V, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        Object objM10336c = ThreadContext.m10336c(coroutineContext4, obj);
        try {
            Object objMo26418invoke = ((Function2) TypeIntrinsics.m19827f(function2, 2)).mo26418invoke(v9, new ChannelFlow6(continuation, coroutineContext4));
            ThreadContext.m10334a(coroutineContext4, objM10336c);
            if (objMo26418invoke == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            return objMo26418invoke;
        } catch (Throwable th) {
            ThreadContext.m10334a(coroutineContext4, objM10336c);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m10081c(CoroutineContext4 coroutineContext4, Object obj, Object obj2, Function2 function2, Continuation continuation, int i9, Object obj3) {
        if ((i9 & 4) != 0) {
            obj2 = ThreadContext.m10335b(coroutineContext4);
        }
        return m10080b(coroutineContext4, obj, obj2, function2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final <T> FlowCollector<T> m10082d(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        return flowCollector instanceof SendingCollector ? flowCollector : new ChannelFlow7(flowCollector, coroutineContext4);
    }
}
