package p520b8;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.atomic.AtomicInteger;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p215X7.CoroutineScope;
import p215X7.Yield;
import p233Z7.Channel;
import p233Z7.Channel8;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p386n6.IndexedValue;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: b8.i, reason: use source file name */
/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008d\u0001\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000624\u0010\f\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0081@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e*\u001c\b\u0002\u0010\u0010\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m19802d2 = {"R", "T", "La8/f;", "", "La8/e;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Lr6/d;", "Lm6/E;", "", "transform", "a", "(La8/f;[La8/e;LB6/a;LB6/o;Lr6/d;)Ljava/lang/Object;", "Ln6/F;", "Update", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Combine {

    /* JADX INFO: renamed from: b8.i$a */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"R", "T", "LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m24785f = "Combine.kt", m24786l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, 76, 79}, m24787m = "invokeSuspend")
    public static final class a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public Object f8365e;

        /* JADX INFO: renamed from: i */
        public Object f8366i;

        /* JADX INFO: renamed from: j */
        public int f8367j;

        /* JADX INFO: renamed from: k */
        public int f8368k;

        /* JADX INFO: renamed from: l */
        public int f8369l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f8370m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Flow3<T>[] f8371n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC0107a<T[]> f8372o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC0121o<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> f8373p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ FlowCollector<R> f8374q;

        /* JADX INFO: renamed from: b8.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"R", "T", "LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
        @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m24785f = "Combine.kt", m24786l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT}, m24787m = "invokeSuspend")
        public static final class C7770a extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: e */
            public int f8375e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Flow3<T>[] f8376i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f8377j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AtomicInteger f8378k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Channel<IndexedValue<Object>> f8379l;

            /* JADX INFO: renamed from: b8.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"R", "T", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
            public static final class C7771a<T> implements FlowCollector {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Channel<IndexedValue<Object>> f8380e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f8381i;

                /* JADX INFO: renamed from: b8.i$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
                @DebugMetadata(m24784c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m24785f = "Combine.kt", m24786l = {32, 33}, m24787m = "emit")
                public static final class C7772a extends ContinuationImpl3 {

                    /* JADX INFO: renamed from: e */
                    public /* synthetic */ Object f8382e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C7771a<T> f8383i;

                    /* JADX INFO: renamed from: j */
                    public int f8384j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C7772a(C7771a<? super T> c7771a, Continuation<? super C7772a> continuation) {
                        super(continuation);
                        this.f8383i = c7771a;
                    }

                    @Override // p446t6.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f8382e = obj;
                        this.f8384j |= Integer.MIN_VALUE;
                        return this.f8383i.emit(null, this);
                    }
                }

                public C7771a(Channel<IndexedValue<Object>> channel, int i9) {
                    this.f8380e = channel;
                    this.f8381i = i9;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p243a8.FlowCollector
                public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
                    C7772a c7772a;
                    if (continuation instanceof C7772a) {
                        c7772a = (C7772a) continuation;
                        int i9 = c7772a.f8384j;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c7772a.f8384j = i9 - Integer.MIN_VALUE;
                        } else {
                            c7772a = new C7772a(this, continuation);
                        }
                    } else {
                        c7772a = new C7772a(this, continuation);
                    }
                    Object obj = c7772a.f8382e;
                    Object objM23916d = Intrinsics3.m23916d();
                    int i10 = c7772a.f8384j;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            Result3.m21617b(obj);
                        } else {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Result3.m21617b(obj);
                        }
                        return Unit.f18551a;
                    }
                    Result3.m21617b(obj);
                    Channel<IndexedValue<Object>> channel = this.f8380e;
                    IndexedValue<Object> indexedValue = new IndexedValue<>(this.f8381i, t9);
                    c7772a.f8384j = 1;
                    if (channel.mo8541d(indexedValue, c7772a) == objM23916d) {
                        return objM23916d;
                    }
                    c7772a.f8384j = 2;
                    if (Yield.m7863a(c7772a) == objM23916d) {
                        return objM23916d;
                    }
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7770a(Flow3<? extends T>[] flow3Arr, int i9, AtomicInteger atomicInteger, Channel<IndexedValue<Object>> channel, Continuation<? super C7770a> continuation) {
                super(2, continuation);
                this.f8376i = flow3Arr;
                this.f8377j = i9;
                this.f8378k = atomicInteger;
                this.f8379l = channel;
            }

            @Override // p446t6.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C7770a(this.f8376i, this.f8377j, this.f8378k, this.f8379l, continuation);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C7770a) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
            }

            @Override // p446t6.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM23916d = Intrinsics3.m23916d();
                int i9 = this.f8375e;
                try {
                    if (i9 == 0) {
                        Result3.m21617b(obj);
                        Flow3[] flow3Arr = this.f8376i;
                        int i10 = this.f8377j;
                        Flow3 flow3 = flow3Arr[i10];
                        C7771a c7771a = new C7771a(this.f8379l, i10);
                        this.f8375e = 1;
                        if (flow3.collect(c7771a, this) == objM23916d) {
                            return objM23916d;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m21617b(obj);
                    }
                    if (this.f8378k.decrementAndGet() == 0) {
                        Channel8.a.m8657a(this.f8379l, null, 1, null);
                    }
                    return Unit.f18551a;
                } catch (Throwable th) {
                    if (this.f8378k.decrementAndGet() == 0) {
                        Channel8.a.m8657a(this.f8379l, null, 1, null);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Flow3<? extends T>[] flow3Arr, InterfaceC0107a<T[]> interfaceC0107a, InterfaceC0121o<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> interfaceC0121o, FlowCollector<? super R> flowCollector, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8371n = flow3Arr;
            this.f8372o = interfaceC0107a;
            this.f8373p = interfaceC0121o;
            this.f8374q = flowCollector;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8371n, this.f8372o, this.f8373p, this.f8374q, continuation);
            aVar.f8370m = obj;
            return aVar;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00be  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:28:0x00ca->B:48:?, LOOP_START, PHI: r6 r10
  0x00ca: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r10v8 n6.F) = (r10v7 n6.F), (r10v21 n6.F) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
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
        @Override // p446t6.ContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p520b8.Combine.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R, T> Object m10087a(FlowCollector<? super R> flowCollector, Flow3<? extends T>[] flow3Arr, InterfaceC0107a<T[]> interfaceC0107a, InterfaceC0121o<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> interfaceC0121o, Continuation<? super Unit> continuation) {
        Object objM10088a = FlowCoroutine2.m10088a(new a(flow3Arr, interfaceC0107a, interfaceC0121o, flowCollector, null), continuation);
        return objM10088a == Intrinsics3.m23916d() ? objM10088a : Unit.f18551a;
    }
}
