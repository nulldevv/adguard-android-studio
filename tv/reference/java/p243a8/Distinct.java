package p243a8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p520b8.NullSurrogate;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: a8.d, reason: use source file name */
/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BI\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m19802d2 = {"La8/d;", "T", "La8/e;", "upstream", "Lkotlin/Function1;", "", "keySelector", "Lkotlin/Function2;", "", "areEquivalent", "<init>", "(La8/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "La8/f;", "collector", "Lm6/E;", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "e", "La8/e;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "j", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Distinct<T> implements Flow3<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Flow3<T> upstream;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function1<T, Object> keySelector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function2<Object, Object, Boolean> areEquivalent;

    /* JADX INFO: renamed from: a8.d$a */
    /* JADX INFO: compiled from: Distinct.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a<T> implements FlowCollector {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Distinct<T> f7131e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3<Object> f7132i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f7133j;

        /* JADX INFO: renamed from: a8.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Distinct.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
        @DebugMetadata(m24784c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m24785f = "Distinct.kt", m24786l = {77}, m24787m = "emit")
        public static final class C7739a extends ContinuationImpl3 {

            /* JADX INFO: renamed from: e */
            public /* synthetic */ Object f7134e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a<T> f7135i;

            /* JADX INFO: renamed from: j */
            public int f7136j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7739a(a<? super T> aVar, Continuation<? super C7739a> continuation) {
                super(continuation);
                this.f7135i = aVar;
            }

            @Override // p446t6.ContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f7134e = obj;
                this.f7136j |= Integer.MIN_VALUE;
                return this.f7135i.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Distinct<T> distinct, Ref3<Object> ref3, FlowCollector<? super T> flowCollector) {
            this.f7131e = distinct;
            this.f7132i = ref3;
            this.f7133j = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p243a8.FlowCollector
        public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
            C7739a c7739a;
            if (continuation instanceof C7739a) {
                c7739a = (C7739a) continuation;
                int i9 = c7739a.f7136j;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c7739a.f7136j = i9 - Integer.MIN_VALUE;
                } else {
                    c7739a = new C7739a(this, continuation);
                }
            } else {
                c7739a = new C7739a(this, continuation);
            }
            Object obj = c7739a.f7134e;
            Object objM23916d = Intrinsics3.m23916d();
            int i10 = c7739a.f7136j;
            if (i10 == 0) {
                Result3.m21617b(obj);
                T t10 = (T) this.f7131e.keySelector.invoke(t9);
                Object obj2 = this.f7132i.f16745e;
                if (obj2 != NullSurrogate.f8389a && this.f7131e.areEquivalent.mo26418invoke(obj2, t10).booleanValue()) {
                    return Unit.f18551a;
                }
                this.f7132i.f16745e = t10;
                FlowCollector<T> flowCollector = this.f7133j;
                c7739a.f7136j = 1;
                if (flowCollector.emit(t9, c7739a) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Distinct(Flow3<? extends T> flow3, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        this.upstream = flow3;
        this.keySelector = function1;
        this.areEquivalent = function2;
    }

    @Override // p243a8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Ref3 ref3 = new Ref3();
        ref3.f16745e = (T) NullSurrogate.f8389a;
        Object objCollect = this.upstream.collect(new a(this, ref3, flowCollector), continuation);
        return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
    }
}
