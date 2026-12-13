package p219V8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p209U8.DispatchedContinuation2;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.IntrinsicsJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: V8.a, reason: use source file name */
/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001al\u0010\r\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0010\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m34209d2 = {"T", "Lkotlin/Function1;", "Lj7/d;", "", "completion", "Le7/E;", "c", "(Lkotlin/jvm/functions/Function1;Lj7/d;)V", "R", "Lkotlin/Function2;", "receiver", "", "onCancellation", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;Lkotlin/jvm/functions/Function1;)V", "fatalCompletion", "b", "(Lj7/d;Lj7/d;)V", "e", "a", "(Lj7/d;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Cancellable2 {
    /* JADX INFO: renamed from: a */
    public static final void m12768a(Continuation<?> continuation, Throwable th) throws Throwable {
        Result2.Companion companion = Result2.INSTANCE;
        continuation.resumeWith(Result2.m27668a(Result3.m27672a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final void m12769b(Continuation<? super Unit> continuation, Continuation<?> continuation2) throws Throwable {
        try {
            Continuation continuationM33855c = IntrinsicsJvm.m33855c(continuation);
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m11965c(continuationM33855c, Result2.m27668a(Unit.f31232a), null, 2, null);
        } catch (Throwable th) {
            m12768a(continuation2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <T> void m12770c(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        try {
            Continuation continuationM33855c = IntrinsicsJvm.m33855c(IntrinsicsJvm.m33853a(function1, continuation));
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m11965c(continuationM33855c, Result2.m27668a(Unit.f31232a), null, 2, null);
        } catch (Throwable th) {
            m12768a(continuation, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final <R, T> void m12771d(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, Continuation<? super T> continuation, Function1<? super Throwable, Unit> function1) throws Throwable {
        try {
            Continuation continuationM33855c = IntrinsicsJvm.m33855c(IntrinsicsJvm.m33854b(function2, r10, continuation));
            Result2.Companion companion = Result2.INSTANCE;
            DispatchedContinuation2.m11964b(continuationM33855c, Result2.m27668a(Unit.f31232a), function1);
        } catch (Throwable th) {
            m12768a(continuation, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m12772e(Function2 function2, Object obj, Continuation continuation, Function1 function1, int i10, Object obj2) throws Throwable {
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        m12771d(function2, obj, continuation, function1);
    }
}
