package p559T8;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.atomic.AtomicInteger;
import p159P8.CoroutineScope;
import p159P8.Yield;
import p179R8.Channel;
import p179R8.Channel8;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p334f7.IndexedValue;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: T8.i, reason: use source file name */
/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008d\u0001\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000624\u0010\f\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0081@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e*\u001c\b\u0002\u0010\u0010\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m34209d2 = {"R", "T", "LS8/f;", "", "LS8/e;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Lj7/d;", "Le7/E;", "", "transform", "a", "(LS8/f;[LS8/e;Lt7/a;Lt7/o;Lj7/d;)Ljava/lang/Object;", "Lf7/F;", "Update", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Combine {

    /* JADX INFO: renamed from: T8.i$a */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"R", "T", "LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m34386f = "Combine.kt", m34387l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, 76, 79}, m34388m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public Object f10176e;

        /* JADX INFO: renamed from: i */
        public Object f10177i;

        /* JADX INFO: renamed from: j */
        public int f10178j;

        /* JADX INFO: renamed from: k */
        public int f10179k;

        /* JADX INFO: renamed from: l */
        public int f10180l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f10181m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Flow3<T>[] f10182n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC10177a<T[]> f10183o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC10191o<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> f10184p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ FlowCollector<R> f10185q;

        /* JADX INFO: renamed from: T8.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"R", "T", "LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
        @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m34386f = "Combine.kt", m34387l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT}, m34388m = "invokeSuspend")
        public static final class C10988a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: e */
            public int f10186e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Flow3<T>[] f10187i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f10188j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AtomicInteger f10189k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Channel<IndexedValue<Object>> f10190l;

            /* JADX INFO: renamed from: T8.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"R", "T", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
            public static final class C10989a<T> implements FlowCollector {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Channel<IndexedValue<Object>> f10191e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f10192i;

                /* JADX INFO: renamed from: T8.i$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
                @DebugMetadata(m34385c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m34386f = "Combine.kt", m34387l = {32, 33}, m34388m = "emit")
                public static final class C10990a extends ContinuationImpl3 {

                    /* JADX INFO: renamed from: e */
                    public /* synthetic */ Object f10193e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C10989a<T> f10194i;

                    /* JADX INFO: renamed from: j */
                    public int f10195j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C10990a(C10989a<? super T> c10989a, Continuation<? super C10990a> continuation) {
                        super(continuation);
                        this.f10194i = c10989a;
                    }

                    @Override // p400l7.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f10193e = obj;
                        this.f10195j |= Integer.MIN_VALUE;
                        return this.f10194i.emit(null, this);
                    }
                }

                public C10989a(Channel<IndexedValue<Object>> channel, int i10) {
                    this.f10191e = channel;
                    this.f10192i = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p189S8.FlowCollector
                public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                    C10990a c10990a;
                    if (continuation instanceof C10990a) {
                        c10990a = (C10990a) continuation;
                        int i10 = c10990a.f10195j;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c10990a.f10195j = i10 - Integer.MIN_VALUE;
                        } else {
                            c10990a = new C10990a(this, continuation);
                        }
                    } else {
                        c10990a = new C10990a(this, continuation);
                    }
                    Object obj = c10990a.f10193e;
                    Object objM33856d = Intrinsics2.m33856d();
                    int i11 = c10990a.f10195j;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            Result3.m27673b(obj);
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Result3.m27673b(obj);
                        }
                        return Unit.f31232a;
                    }
                    Result3.m27673b(obj);
                    Channel<IndexedValue<Object>> channel = this.f10191e;
                    IndexedValue<Object> indexedValue = new IndexedValue<>(this.f10192i, t10);
                    c10990a.f10195j = 1;
                    if (channel.mo10424a(indexedValue, c10990a) == objM33856d) {
                        return objM33856d;
                    }
                    c10990a.f10195j = 2;
                    if (Yield.m9874a(c10990a) == objM33856d) {
                        return objM33856d;
                    }
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C10988a(Flow3<? extends T>[] flow3Arr, int i10, AtomicInteger atomicInteger, Channel<IndexedValue<Object>> channel, Continuation<? super C10988a> continuation) {
                super(2, continuation);
                this.f10187i = flow3Arr;
                this.f10188j = i10;
                this.f10189k = atomicInteger;
                this.f10190l = channel;
            }

            @Override // p400l7.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C10988a(this.f10187i, this.f10188j, this.f10189k, this.f10190l, continuation);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C10988a) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
            }

            @Override // p400l7.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM33856d = Intrinsics2.m33856d();
                int i10 = this.f10186e;
                try {
                    if (i10 == 0) {
                        Result3.m27673b(obj);
                        Flow3[] flow3Arr = this.f10187i;
                        int i11 = this.f10188j;
                        Flow3 flow3 = flow3Arr[i11];
                        C10989a c10989a = new C10989a(this.f10190l, i11);
                        this.f10186e = 1;
                        if (flow3.collect(c10989a, this) == objM33856d) {
                            return objM33856d;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m27673b(obj);
                    }
                    if (this.f10189k.decrementAndGet() == 0) {
                        Channel8.a.m10544a(this.f10190l, null, 1, null);
                    }
                    return Unit.f31232a;
                } catch (Throwable th) {
                    if (this.f10189k.decrementAndGet() == 0) {
                        Channel8.a.m10544a(this.f10190l, null, 1, null);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Flow3<? extends T>[] flow3Arr, InterfaceC10177a<T[]> interfaceC10177a, InterfaceC10191o<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> interfaceC10191o, FlowCollector<? super R> flowCollector, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10182n = flow3Arr;
            this.f10183o = interfaceC10177a;
            this.f10184p = interfaceC10191o;
            this.f10185q = flowCollector;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f10182n, this.f10183o, this.f10184p, this.f10185q, continuation);
            aVar.f10181m = obj;
            return aVar;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00be  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:28:0x00ca->B:48:?, LOOP_START, PHI: r6 r10
  0x00ca: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r10v8 f7.F) = (r10v7 f7.F), (r10v21 f7.F) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00da  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:40:0x0111 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0112  */
        /* JADX WARN: Code duplicated, block: B:43:0x0134 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef A[EDGE_INSN: B:46:0x00ef->B:35:0x00ef BREAK  A[LOOP:0: B:28:0x00ca->B:48:?], SYNTHETIC] */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0135 -> B:45:0x0137). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p400l7.ContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p559T8.Combine.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R, T> Object m11688a(FlowCollector<? super R> flowCollector, Flow3<? extends T>[] flow3Arr, InterfaceC10177a<T[]> interfaceC10177a, InterfaceC10191o<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> interfaceC10191o, Continuation<? super Unit> continuation) {
        Object objM11689a = FlowCoroutine2.m11689a(new a(flow3Arr, interfaceC10177a, interfaceC10191o, flowCollector, null), continuation);
        return objM11689a == Intrinsics2.m33856d() ? objM11689a : Unit.f31232a;
    }
}
