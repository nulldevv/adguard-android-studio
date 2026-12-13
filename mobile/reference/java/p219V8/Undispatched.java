package p219V8;

import p159P8.C1779v0;
import p159P8.CompletionState3;
import p209U8.Scopes;
import p209U8.ThreadContext;
import p323e7.Result2;
import p323e7.Result3;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: V8.b, reason: use source file name */
/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aT\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aV\u0010\u000f\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\n\u001a\u00028\u00012\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m34209d2 = {"T", "Lkotlin/Function1;", "Lj7/d;", "", "completion", "Le7/E;", "a", "(Lkotlin/jvm/functions/Function1;Lj7/d;)V", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;)V", "LU8/B;", "block", "c", "(LU8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Undispatched {
    /* JADX INFO: renamed from: a */
    public static final <T> void m12773a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        Continuation continuationM34394a = DebugProbes2.m34394a(continuation);
        try {
            CoroutineContext4 coroutineContext4 = continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
            Object objM11914c = ThreadContext.m11914c(coroutineContext4, null);
            try {
                Object objInvoke = ((Function1) TypeIntrinsics.m34234f(function1, 1)).invoke(continuationM34394a);
                ThreadContext.m11912a(coroutineContext4, objM11914c);
                if (objInvoke != Intrinsics2.m33856d()) {
                    continuationM34394a.resumeWith(Result2.m27668a(objInvoke));
                }
            } catch (Throwable th) {
                ThreadContext.m11912a(coroutineContext4, objM11914c);
                throw th;
            }
        } catch (Throwable th2) {
            Result2.Companion companion = Result2.INSTANCE;
            continuationM34394a.resumeWith(Result2.m27668a(Result3.m27672a(th2)));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <R, T> void m12774b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, Continuation<? super T> continuation) {
        Continuation continuationM34394a = DebugProbes2.m34394a(continuation);
        try {
            CoroutineContext4 coroutineContext4 = continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
            Object objM11914c = ThreadContext.m11914c(coroutineContext4, null);
            try {
                Object objMo40893invoke = ((Function2) TypeIntrinsics.m34234f(function2, 2)).mo40893invoke(r10, continuationM34394a);
                ThreadContext.m11912a(coroutineContext4, objM11914c);
                if (objMo40893invoke != Intrinsics2.m33856d()) {
                    continuationM34394a.resumeWith(Result2.m27668a(objMo40893invoke));
                }
            } catch (Throwable th) {
                ThreadContext.m11912a(coroutineContext4, objM11914c);
                throw th;
            }
        } catch (Throwable th2) {
            Result2.Companion companion = Result2.INSTANCE;
            continuationM34394a.resumeWith(Result2.m27668a(Result3.m27672a(th2)));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <T, R> Object m12775c(Scopes<? super T> scopes, R r10, Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        Object completionState3;
        Object objM10055d0;
        try {
            completionState3 = ((Function2) TypeIntrinsics.m34234f(function2, 2)).mo40893invoke(r10, scopes);
        } catch (Throwable th) {
            completionState3 = new CompletionState3(th, false, 2, null);
        }
        if (completionState3 != Intrinsics2.m33856d() && (objM10055d0 = scopes.m10055d0(completionState3)) != C1779v0.f8548b) {
            if (objM10055d0 instanceof CompletionState3) {
                throw ((CompletionState3) objM10055d0).cause;
            }
            return C1779v0.m10100h(objM10055d0);
        }
        return Intrinsics2.m33856d();
    }
}
