package p288d8;

import p215X7.C1854v0;
import p215X7.CompletionState3;
import p267c8.Scopes;
import p267c8.ThreadContext;
import p376m6.Result2;
import p376m6.Result3;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: d8.b, reason: use source file name */
/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aT\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aV\u0010\u000f\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\n\u001a\u00028\u00012\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m19802d2 = {"T", "Lkotlin/Function1;", "Lr6/d;", "", "completion", "Lm6/E;", "a", "(Lkotlin/jvm/functions/Function1;Lr6/d;)V", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)V", "Lc8/B;", "block", "c", "(Lc8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Undispatched {
    /* JADX INFO: renamed from: a */
    public static final <T> void m14433a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        Continuation continuationM24793a = DebugProbes2.m24793a(continuation);
        try {
            CoroutineContext4 coroutineContext4 = continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
            Object objM10336c = ThreadContext.m10336c(coroutineContext4, null);
            try {
                Object objInvoke = ((Function1) TypeIntrinsics.m19827f(function1, 1)).invoke(continuationM24793a);
                ThreadContext.m10334a(coroutineContext4, objM10336c);
                if (objInvoke != Intrinsics3.m23916d()) {
                    continuationM24793a.resumeWith(Result2.m21612a(objInvoke));
                }
            } catch (Throwable th) {
                ThreadContext.m10334a(coroutineContext4, objM10336c);
                throw th;
            }
        } catch (Throwable th2) {
            Result2.Companion companion = Result2.INSTANCE;
            continuationM24793a.resumeWith(Result2.m21612a(Result3.m21616a(th2)));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <R, T> void m14434b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r9, Continuation<? super T> continuation) {
        Continuation continuationM24793a = DebugProbes2.m24793a(continuation);
        try {
            CoroutineContext4 coroutineContext4 = continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
            Object objM10336c = ThreadContext.m10336c(coroutineContext4, null);
            try {
                Object objMo26418invoke = ((Function2) TypeIntrinsics.m19827f(function2, 2)).mo26418invoke(r9, continuationM24793a);
                ThreadContext.m10334a(coroutineContext4, objM10336c);
                if (objMo26418invoke != Intrinsics3.m23916d()) {
                    continuationM24793a.resumeWith(Result2.m21612a(objMo26418invoke));
                }
            } catch (Throwable th) {
                ThreadContext.m10334a(coroutineContext4, objM10336c);
                throw th;
            }
        } catch (Throwable th2) {
            Result2.Companion companion = Result2.INSTANCE;
            continuationM24793a.resumeWith(Result2.m21612a(Result3.m21616a(th2)));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <T, R> Object m14435c(Scopes<? super T> scopes, R r9, Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        Object completionState3;
        Object objM8044e0;
        try {
            completionState3 = ((Function2) TypeIntrinsics.m19827f(function2, 2)).mo26418invoke(r9, scopes);
        } catch (Throwable th) {
            completionState3 = new CompletionState3(th, false, 2, null);
        }
        if (completionState3 != Intrinsics3.m23916d() && (objM8044e0 = scopes.m8044e0(completionState3)) != C1854v0.f6495b) {
            if (objM8044e0 instanceof CompletionState3) {
                throw ((CompletionState3) objM8044e0).cause;
            }
            return C1854v0.m8089h(objM8044e0);
        }
        return Intrinsics3.m23916d();
    }
}
