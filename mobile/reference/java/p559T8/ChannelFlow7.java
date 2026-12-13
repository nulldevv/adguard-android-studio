package p559T8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p189S8.FlowCollector;
import p209U8.ThreadContext;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: T8.v, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R3\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m34209d2 = {"LT8/v;", "T", "LS8/f;", "downstream", "Lj7/g;", "emitContext", "<init>", "(LS8/f;Lj7/g;)V", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "e", "Lj7/g;", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "Lj7/d;", "j", "Lkotlin/jvm/functions/Function2;", "emitRef", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ChannelFlow7<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 emitContext;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object countOrElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function2<T, Continuation<? super Unit>, Object> emitRef;

    /* JADX INFO: renamed from: T8.v$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@"}, m34209d2 = {"T", "it", "Le7/E;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m34386f = "ChannelFlow.kt", m34387l = {212}, m34388m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public int f10218e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10219i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f10220j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FlowCollector<? super T> flowCollector, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10220j = flowCollector;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(T t10, Continuation<? super Unit> continuation) {
            return ((a) create(t10, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f10220j, continuation);
            aVar.f10219i = obj;
            return aVar;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type j7.d to T8.v$a for r3v1 'this'  j7.d
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p400l7.ContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = p389k7.C9271b.m33852d()
                int r1 = r3.f10218e
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p323e7.Result3.m27673b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                p323e7.Result3.m27673b(r4)
                java.lang.Object r4 = r3.f10219i
                S8.f<T> r1 = r3.f10220j
                r3.f10218e = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                e7.E r4 = p323e7.Unit.f31232a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p559T8.ChannelFlow7.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ChannelFlow7(FlowCollector<? super T> flowCollector, CoroutineContext4 coroutineContext4) {
        this.emitContext = coroutineContext4;
        this.countOrElement = ThreadContext.m11913b(coroutineContext4);
        this.emitRef = new a(flowCollector, null);
    }

    @Override // p189S8.FlowCollector
    public Object emit(T t10, Continuation<? super Unit> continuation) {
        Object objM11681b = ChannelFlow2.m11681b(this.emitContext, t10, this.countOrElement, this.emitRef, continuation);
        return objM11681b == Intrinsics2.m33856d() ? objM11681b : Unit.f31232a;
    }
}
