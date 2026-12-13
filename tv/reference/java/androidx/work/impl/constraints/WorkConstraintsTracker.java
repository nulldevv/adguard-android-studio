package androidx.work.impl.constraints;

import androidx.work.Logger;
import androidx.work.impl.constraints.controllers.ContraintControllers;
import androidx.work.impl.constraints.controllers.ContraintControllers2;
import androidx.work.impl.constraints.controllers.ContraintControllers3;
import androidx.work.impl.constraints.controllers.ContraintControllers5;
import androidx.work.impl.constraints.controllers.ContraintControllers6;
import androidx.work.impl.constraints.controllers.ContraintControllers7;
import androidx.work.impl.constraints.controllers.ContraintControllers8;
import androidx.work.impl.constraints.controllers.ContraintControllers9;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p243a8.C2057g;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p520b8.Combine;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Landroidx/work/impl/constraints/WorkConstraintsTracker;", "", "", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "controllers", "<init>", "(Ljava/util/List;)V", "Landroidx/work/impl/constraints/trackers/Trackers;", "trackers", "(Landroidx/work/impl/constraints/trackers/Trackers;)V", "Landroidx/work/impl/model/WorkSpec;", "spec", "La8/e;", "Landroidx/work/impl/constraints/ConstraintsState;", "track", "(Landroidx/work/impl/model/WorkSpec;)La8/e;", "workSpec", "", "areAllConstraintsMet", "(Landroidx/work/impl/model/WorkSpec;)Z", "Ljava/util/List;", "work-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class WorkConstraintsTracker {
    private final List<ContraintControllers3<?>> controllers;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1 */
    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "it", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class C32741 extends Lambda implements Function1<ContraintControllers3<?>, CharSequence> {
        public static final C32741 INSTANCE = new C32741();

        public C32741() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final CharSequence invoke(ContraintControllers3<?> it) {
            Intrinsics.m19859f(it, "it");
            String simpleName = it.getClass().getSimpleName();
            Intrinsics.m19858e(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkConstraintsTracker(List<? extends ContraintControllers3<?>> controllers) {
        Intrinsics.m19859f(controllers, "controllers");
        this.controllers = controllers;
    }

    public final boolean areAllConstraintsMet(WorkSpec workSpec) {
        Intrinsics.m19859f(workSpec, "workSpec");
        List<ContraintControllers3<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ContraintControllers3) obj).isConstrained(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Logger.get().debug(WorkConstraintsTracker4.TAG, "Work " + workSpec.id + " constrained by " + _Collections.m21932v0(arrayList, null, null, null, 0, null, C32741.INSTANCE, 31, null));
        }
        return arrayList.isEmpty();
    }

    public final Flow3<WorkConstraintsTracker2> track(WorkSpec spec) {
        Intrinsics.m19859f(spec, "spec");
        List<ContraintControllers3<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ContraintControllers3) obj).hasConstraint(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ContraintControllers3) it.next()).track());
        }
        final Flow3[] flow3Arr = (Flow3[]) _Collections.m21902Z0(arrayList2).toArray(new Flow3[0]);
        return C2057g.m8910d(new Flow3<WorkConstraintsTracker2>() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1

            /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2 */
            /* JADX INFO: compiled from: Zip.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "R", "", "invoke", "()[Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
            public static final class C32752 extends Lambda implements InterfaceC0107a<WorkConstraintsTracker2[]> {
                final /* synthetic */ Flow3[] $flowArray;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C32752(Flow3[] flow3Arr) {
                    super(0);
                    this.$flowArray = flow3Arr;
                }

                @Override // p016B6.InterfaceC0107a
                public final WorkConstraintsTracker2[] invoke() {
                    return new WorkConstraintsTracker2[this.$flowArray.length];
                }
            }

            /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3 */
            /* JADX INFO: compiled from: Zip.kt */
            @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"T", "R", "La8/f;", "", "it", "Lm6/E;", "<anonymous>", "(La8/f;Lkotlin/Array;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
            @DebugMetadata(m24784c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", m24785f = "WorkConstraintsTracker.kt", m24786l = {292}, m24787m = "invokeSuspend")
            public static final class C32763 extends ContinuationImpl6 implements InterfaceC0121o<FlowCollector<? super WorkConstraintsTracker2>, WorkConstraintsTracker2[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public C32763(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // p016B6.InterfaceC0121o
                public final Object invoke(FlowCollector<? super WorkConstraintsTracker2> flowCollector, WorkConstraintsTracker2[] workConstraintsTracker2Arr, Continuation<? super Unit> continuation) {
                    C32763 c32763 = new C32763(continuation);
                    c32763.L$0 = flowCollector;
                    c32763.L$1 = workConstraintsTracker2Arr;
                    return c32763.invokeSuspend(Unit.f18551a);
                }

                @Override // p446t6.ContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    WorkConstraintsTracker2 workConstraintsTracker2;
                    Object objM23916d = Intrinsics3.m23916d();
                    int i9 = this.label;
                    if (i9 == 0) {
                        Result3.m21617b(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        WorkConstraintsTracker2[] workConstraintsTracker2Arr = (WorkConstraintsTracker2[]) ((Object[]) this.L$1);
                        int length = workConstraintsTracker2Arr.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                workConstraintsTracker2 = null;
                                break;
                            }
                            workConstraintsTracker2 = workConstraintsTracker2Arr[i10];
                            if (!Intrinsics.m19854a(workConstraintsTracker2, WorkConstraintsTracker2.ConstraintsMet.INSTANCE)) {
                                break;
                            }
                            i10++;
                        }
                        if (workConstraintsTracker2 == null) {
                            workConstraintsTracker2 = WorkConstraintsTracker2.ConstraintsMet.INSTANCE;
                        }
                        this.label = 1;
                        if (flowCollector.emit(workConstraintsTracker2, this) == objM23916d) {
                            return objM23916d;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m21617b(obj);
                    }
                    return Unit.f18551a;
                }
            }

            @Override // p243a8.Flow3
            public Object collect(FlowCollector<? super WorkConstraintsTracker2> flowCollector, Continuation continuation) {
                Flow3[] flow3Arr2 = flow3Arr;
                Object objM10087a = Combine.m10087a(flowCollector, flow3Arr2, new C32752(flow3Arr2), new C32763(null), continuation);
                return objM10087a == Intrinsics3.m23916d() ? objM10087a : Unit.f18551a;
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkConstraintsTracker(Trackers trackers) {
        this((List<? extends ContraintControllers3<?>>) Collections5.m22328p(new ContraintControllers(trackers.getBatteryChargingTracker()), new ContraintControllers2(trackers.getBatteryNotLowTracker()), new ContraintControllers9(trackers.getStorageNotLowTracker()), new ContraintControllers5(trackers.getNetworkStateTracker()), new ContraintControllers8(trackers.getNetworkStateTracker()), new ContraintControllers7(trackers.getNetworkStateTracker()), new ContraintControllers6(trackers.getNetworkStateTracker())));
        Intrinsics.m19859f(trackers, "trackers");
    }
}
