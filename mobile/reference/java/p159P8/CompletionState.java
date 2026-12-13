package p159P8;

import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P8.A, reason: use source file name */
/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\u000b\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m34209d2 = {"T", "Le7/o;", "Lkotlin/Function1;", "", "Le7/E;", "onCancellation", "", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "LP8/l;", "caller", "b", "(Ljava/lang/Object;LP8/l;)Ljava/lang/Object;", "state", "Lj7/d;", "uCont", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CompletionState {
    /* JADX INFO: renamed from: a */
    public static final <T> Object m9815a(Object obj, Continuation<? super T> continuation) {
        if (!(obj instanceof CompletionState3)) {
            return Result2.m27668a(obj);
        }
        Result2.Companion companion = Result2.INSTANCE;
        return Result2.m27668a(Result3.m27672a(((CompletionState3) obj).cause));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m9816b(Object obj, CancellableContinuation2<?> cancellableContinuation2) {
        Throwable thM27669b = Result2.m27669b(obj);
        if (thM27669b == null) {
            return obj;
        }
        return new CompletionState3(thM27669b, false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m9817c(Object obj, Function1<? super Throwable, Unit> function1) {
        Throwable thM27669b = Result2.m27669b(obj);
        if (thM27669b == null) {
            return function1 != null ? new CompletedWithCancellation(obj, function1) : obj;
        }
        return new CompletionState3(thM27669b, false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m9818d(Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return m9817c(obj, function1);
    }
}
