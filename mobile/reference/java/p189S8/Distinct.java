package p189S8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p559T8.NullSurrogate;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: S8.d, reason: use source file name */
/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BI\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m34209d2 = {"LS8/d;", "T", "LS8/e;", "upstream", "Lkotlin/Function1;", "", "keySelector", "Lkotlin/Function2;", "", "areEquivalent", "<init>", "(LS8/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "LS8/f;", "collector", "Le7/E;", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "e", "LS8/e;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "j", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Distinct<T> implements Flow3<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Flow3<T> upstream;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function1<T, Object> keySelector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function2<Object, Object, Boolean> areEquivalent;

    /* JADX INFO: renamed from: S8.d$a */
    /* JADX INFO: compiled from: Distinct.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a<T> implements FlowCollector {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Distinct<T> f9567e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<Object> f9568i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FlowCollector<T> f9569j;

        /* JADX INFO: renamed from: S8.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Distinct.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
        @DebugMetadata(m34385c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m34386f = "Distinct.kt", m34387l = {77}, m34388m = "emit")
        public static final class C10978a extends ContinuationImpl3 {

            /* JADX INFO: renamed from: e */
            public /* synthetic */ Object f9570e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a<T> f9571i;

            /* JADX INFO: renamed from: j */
            public int f9572j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C10978a(a<? super T> aVar, Continuation<? super C10978a> continuation) {
                super(continuation);
                this.f9571i = aVar;
            }

            @Override // p400l7.ContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f9570e = obj;
                this.f9572j |= Integer.MIN_VALUE;
                return this.f9571i.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Distinct<T> distinct, Ref4<Object> ref4, FlowCollector<? super T> flowCollector) {
            this.f9567e = distinct;
            this.f9568i = ref4;
            this.f9569j = flowCollector;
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
        @Override // p189S8.FlowCollector
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            C10978a c10978a;
            if (continuation instanceof C10978a) {
                c10978a = (C10978a) continuation;
                int i10 = c10978a.f9572j;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c10978a.f9572j = i10 - Integer.MIN_VALUE;
                } else {
                    c10978a = new C10978a(this, continuation);
                }
            } else {
                c10978a = new C10978a(this, continuation);
            }
            Object obj = c10978a.f9570e;
            Object objM33856d = Intrinsics2.m33856d();
            int i11 = c10978a.f9572j;
            if (i11 == 0) {
                Result3.m27673b(obj);
                T t11 = (T) this.f9567e.keySelector.invoke(t10);
                Object obj2 = this.f9568i.f36707e;
                if (obj2 != NullSurrogate.f10200a && this.f9567e.areEquivalent.mo40893invoke(obj2, t11).booleanValue()) {
                    return Unit.f31232a;
                }
                this.f9568i.f36707e = t11;
                FlowCollector<T> flowCollector = this.f9569j;
                c10978a.f9572j = 1;
                if (flowCollector.emit(t10, c10978a) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(obj);
            }
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Distinct(Flow3<? extends T> flow3, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        this.upstream = flow3;
        this.keySelector = function1;
        this.areEquivalent = function2;
    }

    @Override // p189S8.Flow3
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Ref4 ref4 = new Ref4();
        ref4.f36707e = (T) NullSurrogate.f10200a;
        Object objCollect = this.upstream.collect(new a(this, ref4, flowCollector), continuation);
        return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
    }
}
