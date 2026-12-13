package p520b8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0121o;
import p197V7.Indent;
import p215X7.C1846r0;
import p243a8.FlowCollector;
import p376m6.Result2;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.CoroutineStackFrame;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b8.p, reason: use source file name */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066"}, m19802d2 = {"Lb8/p;", "T", "La8/f;", "Lt6/d;", "Lt6/e;", "collector", "Lr6/g;", "collectContext", "<init>", "(La8/f;Lr6/g;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lm6/o;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lm6/E;", "releaseIntercepted", "()V", "value", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "Lr6/d;", "uCont", "e", "(Lr6/d;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", DateTokenConverter.CONVERTER_KEY, "(Lr6/g;Lr6/g;Ljava/lang/Object;)V", "Lb8/j;", "exception", "f", "(Lb8/j;Ljava/lang/Object;)V", "La8/f;", IntegerTokenConverter.CONVERTER_KEY, "Lr6/g;", "", "j", "I", "collectContextSize", "k", "lastEmissionContext", "l", "Lr6/d;", "completion", "getCallerFrame", "()Lt6/e;", "callerFrame", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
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

    /* JADX INFO: renamed from: b8.p$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "", "count", "Lr6/g$b;", "<anonymous parameter 1>", "a", "(ILr6/g$b;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Integer, CoroutineContext4.b, Integer> {

        /* JADX INFO: renamed from: e */
        public static final a f8397e = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final Integer m10093a(int i9, CoroutineContext4.b bVar) {
            return Integer.valueOf(i9 + 1);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Integer mo26418invoke(Integer num, CoroutineContext4.b bVar) {
            return m10093a(num.intValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector3(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        super(SafeCollector2.f8387e, CoroutineContextImpl4.f20125e);
        this.collector = flowCollector;
        this.collectContext = coroutineContext4;
        this.collectContextSize = ((Number) coroutineContext4.fold(0, a.f8397e)).intValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m10090d(CoroutineContext4 currentContext, CoroutineContext4 previousContext, T value) {
        if (previousContext instanceof SafeCollector) {
            m10092f((SafeCollector) previousContext, value);
        }
        C3432r.m10096a(this, currentContext);
    }

    /* JADX INFO: renamed from: e */
    public final Object m10091e(Continuation<? super Unit> uCont, T value) {
        CoroutineContext4 context = uCont.getContext();
        C1846r0.m8009f(context);
        CoroutineContext4 coroutineContext4 = this.lastEmissionContext;
        if (coroutineContext4 != context) {
            m10090d(context, coroutineContext4, value);
            this.lastEmissionContext = context;
        }
        this.completion = uCont;
        InterfaceC0121o interfaceC0121o = Function3.f8398a;
        FlowCollector<T> flowCollector = this.collector;
        Intrinsics.m19857d(flowCollector, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.m19857d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC0121o.invoke(flowCollector, value, this);
        if (!Intrinsics.m19854a(objInvoke, Intrinsics3.m23916d())) {
            this.completion = null;
        }
        return objInvoke;
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        try {
            Object objM10091e = m10091e(continuation, t9);
            if (objM10091e == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            return objM10091e == Intrinsics3.m23916d() ? objM10091e : Unit.f18551a;
        } catch (Throwable th) {
            this.lastEmissionContext = new SafeCollector(th, continuation.getContext());
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10092f(SafeCollector exception, Object value) {
        throw new IllegalStateException(Indent.m7111g("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p446t6.ContinuationImpl, p446t6.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<? super Unit> continuation = this.completion;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p446t6.ContinuationImpl3, p426r6.Continuation
    public CoroutineContext4 getContext() {
        CoroutineContext4 coroutineContext4 = this.lastEmissionContext;
        return coroutineContext4 == null ? CoroutineContextImpl4.f20125e : coroutineContext4;
    }

    @Override // p446t6.ContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p446t6.ContinuationImpl
    public Object invokeSuspend(Object result) {
        Throwable thM21613b = Result2.m21613b(result);
        if (thM21613b != null) {
            this.lastEmissionContext = new SafeCollector(thM21613b, getContext());
        }
        Continuation<? super Unit> continuation = this.completion;
        if (continuation != null) {
            continuation.resumeWith(result);
        }
        return Intrinsics3.m23916d();
    }

    @Override // p446t6.ContinuationImpl3, p446t6.ContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
