package p436s6;

import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p446t6.ContinuationImpl;
import p446t6.ContinuationImpl3;
import p446t6.ContinuationImpl4;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: s6.c, reason: use source file name */
/* JADX INFO: compiled from: IntrinsicsJvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aW\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"T", "Lkotlin/Function1;", "Lr6/d;", "", "completion", "Lm6/E;", "a", "(Lkotlin/jvm/functions/Function1;Lr6/d;)Lr6/d;", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)Lr6/d;", "c", "(Lr6/d;)Lr6/d;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/coroutines/intrinsics/IntrinsicsKt")
public class IntrinsicsJvm {

    /* JADX INFO: renamed from: s6.c$a */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"s6/c$a", "Lt6/j;", "Lm6/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends ContinuationImpl4 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1 f20239i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, Function1 function1) {
            super(continuation);
            this.f20239i = function1;
            Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p446t6.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i9 = this.label;
            if (i9 == 0) {
                this.label = 1;
                Result3.m21617b(result);
                Intrinsics.m19857d(this.f20239i, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                return ((Function1) TypeIntrinsics.m19827f(this.f20239i, 1)).invoke(this);
            }
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m21617b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: s6.c$b */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"s6/c$b", "Lt6/d;", "Lm6/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1 f20241i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, CoroutineContext4 coroutineContext4, Function1 function1) {
            super(continuation, coroutineContext4);
            this.f20241i = function1;
            Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p446t6.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i9 = this.label;
            if (i9 == 0) {
                this.label = 1;
                Result3.m21617b(result);
                Intrinsics.m19857d(this.f20241i, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                return ((Function1) TypeIntrinsics.m19827f(this.f20241i, 1)).invoke(this);
            }
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m21617b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: s6.c$c */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"s6/c$c", "Lt6/j;", "Lm6/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends ContinuationImpl4 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2 f20243i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f20244j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, Function2 function2, Object obj) {
            super(continuation);
            this.f20243i = function2;
            this.f20244j = obj;
            Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p446t6.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i9 = this.label;
            if (i9 == 0) {
                this.label = 1;
                Result3.m21617b(result);
                Intrinsics.m19857d(this.f20243i, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) TypeIntrinsics.m19827f(this.f20243i, 2)).mo26418invoke(this.f20244j, this);
            }
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m21617b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: s6.c$d */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"s6/c$d", "Lt6/d;", "Lm6/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2 f20246i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f20247j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Continuation continuation, CoroutineContext4 coroutineContext4, Function2 function2, Object obj) {
            super(continuation, coroutineContext4);
            this.f20246i = function2;
            this.f20247j = obj;
            Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p446t6.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i9 = this.label;
            if (i9 == 0) {
                this.label = 1;
                Result3.m21617b(result);
                Intrinsics.m19857d(this.f20246i, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) TypeIntrinsics.m19827f(this.f20246i, 2)).mo26418invoke(this.f20247j, this);
            }
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m21617b(result);
            return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <T> Continuation<Unit> m23913a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics.m19859f(function1, "<this>");
        Intrinsics.m19859f(completion, "completion");
        Continuation<?> continuationM24793a = DebugProbes2.m24793a(completion);
        if (function1 instanceof ContinuationImpl) {
            return ((ContinuationImpl) function1).create(continuationM24793a);
        }
        CoroutineContext4 context = continuationM24793a.getContext();
        return context == CoroutineContextImpl4.f20125e ? new a(continuationM24793a, function1) : new b(continuationM24793a, context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static <R, T> Continuation<Unit> m23914b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r9, Continuation<? super T> completion) {
        Intrinsics.m19859f(function2, "<this>");
        Intrinsics.m19859f(completion, "completion");
        Continuation<?> continuationM24793a = DebugProbes2.m24793a(completion);
        if (function2 instanceof ContinuationImpl) {
            return ((ContinuationImpl) function2).create(r9, continuationM24793a);
        }
        CoroutineContext4 context = continuationM24793a.getContext();
        return context == CoroutineContextImpl4.f20125e ? new c(continuationM24793a, function2, r9) : new d(continuationM24793a, context, function2, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <T> Continuation<T> m23915c(Continuation<? super T> continuation) {
        Continuation<T> continuation2;
        Intrinsics.m19859f(continuation, "<this>");
        ContinuationImpl3 continuationImpl3 = continuation instanceof ContinuationImpl3 ? (ContinuationImpl3) continuation : null;
        return (continuationImpl3 == null || (continuation2 = (Continuation<T>) continuationImpl3.intercepted()) == null) ? continuation : continuation2;
    }
}
