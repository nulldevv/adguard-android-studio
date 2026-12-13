package p288d8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.DispatchedContinuation2;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.IntrinsicsJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: d8.a, reason: use source file name */
/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001al\u0010\r\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0010\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m19802d2 = {"T", "Lkotlin/Function1;", "Lr6/d;", "", "completion", "Lm6/E;", "b", "(Lkotlin/jvm/functions/Function1;Lr6/d;)V", "R", "Lkotlin/Function2;", "receiver", "", "onCancellation", "c", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;Lkotlin/jvm/functions/Function1;)V", "fatalCompletion", DateTokenConverter.CONVERTER_KEY, "(Lr6/d;Lr6/d;)V", "e", "a", "(Lr6/d;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Cancellable2 {
    /* JADX INFO: renamed from: a */
    public static final void m14428a(Continuation<?> continuation, Throwable th) throws Throwable {
        Result2.Companion companion = Result2.INSTANCE;
        continuation.resumeWith(Result2.m21612a(Result3.m21616a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> void m14429b(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        try {
            Continuation continuationM23915c = IntrinsicsJvm.m23915c(IntrinsicsJvm.m23913a(function1, continuation));
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m10387c(continuationM23915c, Result2.m21612a(Unit.f18551a), null, 2, null);
        } catch (Throwable th) {
            m14428a(continuation, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <R, T> void m14430c(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r9, Continuation<? super T> continuation, Function1<? super Throwable, Unit> function1) throws Throwable {
        try {
            Continuation continuationM23915c = IntrinsicsJvm.m23915c(IntrinsicsJvm.m23914b(function2, r9, continuation));
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m10386b(continuationM23915c, Result2.m21612a(Unit.f18551a), function1);
        } catch (Throwable th) {
            m14428a(continuation, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14431d(Continuation<? super Unit> continuation, Continuation<?> continuation2) throws Throwable {
        try {
            Continuation continuationM23915c = IntrinsicsJvm.m23915c(continuation);
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m10387c(continuationM23915c, Result2.m21612a(Unit.f18551a), null, 2, null);
        } catch (Throwable th) {
            m14428a(continuation2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m14432e(Function2 function2, Object obj, Continuation continuation, Function1 function1, int i9, Object obj2) throws Throwable {
        if ((i9 & 4) != 0) {
            function1 = null;
        }
        m14430c(function2, obj, continuation, function1);
    }
}
