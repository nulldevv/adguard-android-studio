package p559T8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p139N8.Indent;
import p159P8.C1771r0;
import p189S8.FlowCollector;
import p323e7.Result2;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.CoroutineStackFrame;
import p400l7.DebugProbes2;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T8.p, reason: use source file name */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019¨\u00067"}, m34209d2 = {"LT8/p;", "T", "LS8/f;", "Ll7/d;", "Ll7/e;", "collector", "Lj7/g;", "collectContext", "<init>", "(LS8/f;Lj7/g;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Le7/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Le7/E;", "releaseIntercepted", "()V", "value", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "Lj7/d;", "uCont", "c", "(Lj7/d;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "b", "(Lj7/g;Lj7/g;Ljava/lang/Object;)V", "LT8/j;", "exception", "f", "(LT8/j;Ljava/lang/Object;)V", "e", "LS8/f;", IntegerTokenConverter.CONVERTER_KEY, "Lj7/g;", "", "j", "I", "collectContextSize", "k", "lastEmissionContext", "l", "Lj7/d;", "completion", "getCallerFrame", "()Ll7/e;", "callerFrame", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SafeCollector3<T> extends ContinuationImpl3 implements FlowCollector<T>, CoroutineStackFrame {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FlowCollector<T> collector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CoroutineContext4 collectContext;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int collectContextSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CoroutineContext4 lastEmissionContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Continuation<? super Unit> completion;

    /* JADX INFO: renamed from: T8.p$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "", "count", "Lj7/g$b;", "<anonymous parameter 1>", "a", "(ILj7/g$b;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Integer, CoroutineContext4.b, Integer> {

        /* JADX INFO: renamed from: e */
        public static final a f10208e = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final Integer m11694a(int i10, CoroutineContext4.b bVar) {
            return Integer.valueOf(i10 + 1);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Integer mo40893invoke(Integer num, CoroutineContext4.b bVar) {
            return m11694a(num.intValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector3(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        super(SafeCollector2.f10198e, CoroutineContextImpl4.f36107e);
        this.collector = flowCollector;
        this.collectContext = coroutineContext4;
        this.collectContextSize = ((Number) coroutineContext4.fold(0, a.f10208e)).intValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m11691b(CoroutineContext4 currentContext, CoroutineContext4 previousContext, T value) {
        if (previousContext instanceof SafeCollector) {
            m11693f((SafeCollector) previousContext, value);
        }
        C2128r.m11697a(this, currentContext);
    }

    /* JADX INFO: renamed from: c */
    public final Object m11692c(Continuation<? super Unit> uCont, T value) {
        CoroutineContext4 context = uCont.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String();
        C1771r0.m10020f(context);
        CoroutineContext4 coroutineContext4 = this.lastEmissionContext;
        if (coroutineContext4 != context) {
            m11691b(context, coroutineContext4, value);
            this.lastEmissionContext = context;
        }
        this.completion = uCont;
        InterfaceC10191o interfaceC10191o = Function3.f10209a;
        FlowCollector<T> flowCollector = this.collector;
        Intrinsics3.m34265e(flowCollector, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC10191o.invoke(flowCollector, value, this);
        if (!Intrinsics3.m34262b(objInvoke, Intrinsics2.m33856d())) {
            this.completion = null;
        }
        return objInvoke;
    }

    @Override // p189S8.FlowCollector
    public Object emit(T t10, Continuation<? super Unit> continuation) {
        try {
            Object objM11692c = m11692c(continuation, t10);
            if (objM11692c == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            return objM11692c == Intrinsics2.m33856d() ? objM11692c : Unit.f31232a;
        } catch (Throwable th) {
            this.lastEmissionContext = new SafeCollector(th, continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11693f(SafeCollector exception, Object value) {
        throw new IllegalStateException(Indent.m8965g("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p400l7.ContinuationImpl, p400l7.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<? super Unit> continuation = this.completion;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p400l7.ContinuationImpl3, p378j7.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext4 getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String() {
        CoroutineContext4 coroutineContext4 = this.lastEmissionContext;
        return coroutineContext4 == null ? CoroutineContextImpl4.f36107e : coroutineContext4;
    }

    @Override // p400l7.ContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p400l7.ContinuationImpl
    public Object invokeSuspend(Object result) {
        Throwable thM27669b = Result2.m27669b(result);
        if (thM27669b != null) {
            this.lastEmissionContext = new SafeCollector(thM27669b, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
        }
        Continuation<? super Unit> continuation = this.completion;
        if (continuation != null) {
            continuation.resumeWith(result);
        }
        return Intrinsics2.m33856d();
    }

    @Override // p400l7.ContinuationImpl3, p400l7.ContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
