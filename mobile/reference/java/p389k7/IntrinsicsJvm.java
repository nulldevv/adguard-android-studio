package p389k7;

import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p400l7.ContinuationImpl;
import p400l7.ContinuationImpl3;
import p400l7.ContinuationImpl4;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: k7.c, reason: use source file name */
/* JADX INFO: compiled from: IntrinsicsJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aW\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"T", "Lkotlin/Function1;", "Lj7/d;", "", "completion", "Le7/E;", "a", "(Lkotlin/jvm/functions/Function1;Lj7/d;)Lj7/d;", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;)Lj7/d;", "c", "(Lj7/d;)Lj7/d;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/coroutines/intrinsics/IntrinsicsKt")
public class IntrinsicsJvm {

    /* JADX INFO: renamed from: k7.c$a */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"k7/c$a", "Ll7/j;", "Le7/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ContinuationImpl4 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1 f36560i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, Function1 function1) {
            super(continuation);
            this.f36560i = function1;
            Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p400l7.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                Result3.m27673b(result);
                Intrinsics3.m34265e(this.f36560i, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                return ((Function1) TypeIntrinsics.m34234f(this.f36560i, 1)).invoke(this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m27673b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: k7.c$b */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"k7/c$b", "Ll7/d;", "Le7/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1 f36562i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, CoroutineContext4 coroutineContext4, Function1 function1) {
            super(continuation, coroutineContext4);
            this.f36562i = function1;
            Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p400l7.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                Result3.m27673b(result);
                Intrinsics3.m34265e(this.f36562i, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                return ((Function1) TypeIntrinsics.m34234f(this.f36562i, 1)).invoke(this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m27673b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: k7.c$c */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"k7/c$c", "Ll7/j;", "Le7/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends ContinuationImpl4 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2 f36564i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f36565j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, Function2 function2, Object obj) {
            super(continuation);
            this.f36564i = function2;
            this.f36565j = obj;
            Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p400l7.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                Result3.m27673b(result);
                Intrinsics3.m34265e(this.f36564i, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) TypeIntrinsics.m34234f(this.f36564i, 2)).mo40893invoke(this.f36565j, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m27673b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: k7.c$d */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"k7/c$d", "Ll7/d;", "Le7/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "e", "I", "label", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2 f36567i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f36568j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Continuation continuation, CoroutineContext4 coroutineContext4, Function2 function2, Object obj) {
            super(continuation, coroutineContext4);
            this.f36567i = function2;
            this.f36568j = obj;
            Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p400l7.ContinuationImpl
        public Object invokeSuspend(Object result) throws Throwable {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                Result3.m27673b(result);
                Intrinsics3.m34265e(this.f36567i, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) TypeIntrinsics.m34234f(this.f36567i, 2)).mo40893invoke(this.f36568j, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.label = 2;
            Result3.m27673b(result);
            return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <T> Continuation<Unit> m33853a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics3.m34267g(function1, "<this>");
        Intrinsics3.m34267g(completion, "completion");
        Continuation<?> continuationM34394a = DebugProbes2.m34394a(completion);
        if (function1 instanceof ContinuationImpl) {
            return ((ContinuationImpl) function1).create(continuationM34394a);
        }
        CoroutineContext4 context = continuationM34394a.getContext();
        return context == CoroutineContextImpl4.f36107e ? new a(continuationM34394a, function1) : new b(continuationM34394a, context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static <R, T> Continuation<Unit> m33854b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, Continuation<? super T> completion) {
        Intrinsics3.m34267g(function2, "<this>");
        Intrinsics3.m34267g(completion, "completion");
        Continuation<?> continuationM34394a = DebugProbes2.m34394a(completion);
        if (function2 instanceof ContinuationImpl) {
            return ((ContinuationImpl) function2).create(r10, continuationM34394a);
        }
        CoroutineContext4 context = continuationM34394a.getContext();
        return context == CoroutineContextImpl4.f36107e ? new c(continuationM34394a, function2, r10) : new d(continuationM34394a, context, function2, r10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <T> Continuation<T> m33855c(Continuation<? super T> continuation) {
        Continuation<T> continuation2;
        Intrinsics3.m34267g(continuation, "<this>");
        ContinuationImpl3 continuationImpl3 = continuation instanceof ContinuationImpl3 ? (ContinuationImpl3) continuation : null;
        return (continuationImpl3 == null || (continuation2 = (Continuation<T>) continuationImpl3.intercepted()) == null) ? continuation : continuation2;
    }
}
