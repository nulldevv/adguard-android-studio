package p520b8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p243a8.FlowCollector;
import p267c8.ThreadContext;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: b8.v, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R3\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m19802d2 = {"Lb8/v;", "T", "La8/f;", "downstream", "Lr6/g;", "emitContext", "<init>", "(La8/f;Lr6/g;)V", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "e", "Lr6/g;", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "Lr6/d;", "j", "Lkotlin/jvm/functions/Function2;", "emitRef", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ChannelFlow7<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 emitContext;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object countOrElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function2<T, Continuation<? super Unit>, Object> emitRef;

    /* JADX INFO: renamed from: b8.v$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@"}, m19802d2 = {"T", "it", "Lm6/E;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m24785f = "ChannelFlow.kt", m24786l = {212}, m24787m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f8407e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f8408i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f8409j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FlowCollector<? super T> flowCollector, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8409j = flowCollector;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8409j, continuation);
            aVar.f8408i = obj;
            return aVar;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(T t9, Continuation<? super Unit> continuation) {
            return ((a) create(t9, continuation)).invokeSuspend(Unit.f18551a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type r6.d to b8.v$a for r3v1 'this'  r6.d
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p446t6.ContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = p436s6.C7078b.m23912d()
                int r1 = r3.f8407e
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p376m6.Result3.m21617b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                p376m6.Result3.m21617b(r4)
                java.lang.Object r4 = r3.f8408i
                a8.f<T> r1 = r3.f8409j
                r3.f8407e = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                m6.E r4 = p376m6.Unit.f18551a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p520b8.ChannelFlow7.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ChannelFlow7(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        this.emitContext = coroutineContext4;
        this.countOrElement = ThreadContext.m10335b(coroutineContext4);
        this.emitRef = new a(flowCollector, null);
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objM10080b = ChannelFlow2.m10080b(this.emitContext, t9, this.countOrElement, this.emitRef, continuation);
        return objM10080b == Intrinsics3.m23916d() ? objM10080b : Unit.f18551a;
    }
}
