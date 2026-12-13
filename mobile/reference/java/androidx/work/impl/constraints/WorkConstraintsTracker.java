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
import p189S8.C2018g;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p559T8.Combine;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Landroidx/work/impl/constraints/WorkConstraintsTracker;", "", "", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "controllers", "<init>", "(Ljava/util/List;)V", "Landroidx/work/impl/constraints/trackers/Trackers;", "trackers", "(Landroidx/work/impl/constraints/trackers/Trackers;)V", "Landroidx/work/impl/model/WorkSpec;", "spec", "LS8/e;", "Landroidx/work/impl/constraints/ConstraintsState;", "track", "(Landroidx/work/impl/model/WorkSpec;)LS8/e;", "workSpec", "", "areAllConstraintsMet", "(Landroidx/work/impl/model/WorkSpec;)Z", "Ljava/util/List;", "work-runtime_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class WorkConstraintsTracker {
    private final List<ContraintControllers3<?>> controllers;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1 */
    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "it", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class C39951 extends Lambda implements Function1<ContraintControllers3<?>, CharSequence> {
        public static final C39951 INSTANCE = new C39951();

        public C39951() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final CharSequence invoke(ContraintControllers3<?> it) {
            Intrinsics3.m34267g(it, "it");
            String simpleName = it.getClass().getSimpleName();
            Intrinsics3.m34266f(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkConstraintsTracker(List<? extends ContraintControllers3<?>> controllers) {
        Intrinsics3.m34267g(controllers, "controllers");
        this.controllers = controllers;
    }

    public final boolean areAllConstraintsMet(WorkSpec workSpec) {
        Intrinsics3.m34267g(workSpec, "workSpec");
        List<ContraintControllers3<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ContraintControllers3) obj).isConstrained(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Logger.get().debug(WorkConstraintsTracker4.TAG, "Work " + workSpec.id + " constrained by " + _Collections.m28223u0(arrayList, null, null, null, 0, null, C39951.INSTANCE, 31, null));
        }
        return arrayList.isEmpty();
    }

    public final Flow3<WorkConstraintsTracker2> track(WorkSpec spec) {
        Intrinsics3.m34267g(spec, "spec");
        List<ContraintControllers3<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ContraintControllers3) obj).hasConstraint(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ContraintControllers3) it.next()).track());
        }
        final Flow3[] flow3Arr = (Flow3[]) _Collections.m28194Z0(arrayList2).toArray(new Flow3[0]);
        return C2018g.m11039d(new Flow3<WorkConstraintsTracker2>() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1

            /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2 */
            /* JADX INFO: compiled from: Zip.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "R", "", "invoke", "()[Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
            public static final class C39962 extends Lambda implements InterfaceC10177a<WorkConstraintsTracker2[]> {
                final /* synthetic */ Flow3[] $flowArray;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C39962(Flow3[] flow3Arr) {
                    super(0);
                    this.$flowArray = flow3Arr;
                }

                @Override // p488t7.InterfaceC10177a
                public final WorkConstraintsTracker2[] invoke() {
                    return new WorkConstraintsTracker2[this.$flowArray.length];
                }
            }

            /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3 */
            /* JADX INFO: compiled from: Zip.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"T", "R", "LS8/f;", "", "it", "Le7/E;", "<anonymous>", "(LS8/f;Lkotlin/Array;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
            @DebugMetadata(m34385c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", m34386f = "WorkConstraintsTracker.kt", m34387l = {292}, m34388m = "invokeSuspend")
            public static final class C39973 extends ContinuationImpl6 implements InterfaceC10191o<FlowCollector<? super WorkConstraintsTracker2>, WorkConstraintsTracker2[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public C39973(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // p488t7.InterfaceC10191o
                public final Object invoke(FlowCollector<? super WorkConstraintsTracker2> flowCollector, WorkConstraintsTracker2[] workConstraintsTracker2Arr, Continuation<? super Unit> continuation) {
                    C39973 c39973 = new C39973(continuation);
                    c39973.L$0 = flowCollector;
                    c39973.L$1 = workConstraintsTracker2Arr;
                    return c39973.invokeSuspend(Unit.f31232a);
                }

                @Override // p400l7.ContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    WorkConstraintsTracker2 workConstraintsTracker2;
                    Object objM33856d = Intrinsics2.m33856d();
                    int i10 = this.label;
                    if (i10 == 0) {
                        Result3.m27673b(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        WorkConstraintsTracker2[] workConstraintsTracker2Arr = (WorkConstraintsTracker2[]) ((Object[]) this.L$1);
                        int length = workConstraintsTracker2Arr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                workConstraintsTracker2 = null;
                                break;
                            }
                            workConstraintsTracker2 = workConstraintsTracker2Arr[i11];
                            if (!Intrinsics3.m34262b(workConstraintsTracker2, WorkConstraintsTracker2.ConstraintsMet.INSTANCE)) {
                                break;
                            }
                            i11++;
                        }
                        if (workConstraintsTracker2 == null) {
                            workConstraintsTracker2 = WorkConstraintsTracker2.ConstraintsMet.INSTANCE;
                        }
                        this.label = 1;
                        if (flowCollector.emit(workConstraintsTracker2, this) == objM33856d) {
                            return objM33856d;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m27673b(obj);
                    }
                    return Unit.f31232a;
                }
            }

            @Override // p189S8.Flow3
            public Object collect(FlowCollector<? super WorkConstraintsTracker2> flowCollector, Continuation continuation) {
                Flow3[] flow3Arr2 = flow3Arr;
                Object objM11688a = Combine.m11688a(flowCollector, flow3Arr2, new C39962(flow3Arr2), new C39973(null), continuation);
                return objM11688a == Intrinsics2.m33856d() ? objM11688a : Unit.f31232a;
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkConstraintsTracker(Trackers trackers) {
        this((List<? extends ContraintControllers3<?>>) Collections4.m28627p(new ContraintControllers(trackers.getBatteryChargingTracker()), new ContraintControllers2(trackers.getBatteryNotLowTracker()), new ContraintControllers9(trackers.getStorageNotLowTracker()), new ContraintControllers5(trackers.getNetworkStateTracker()), new ContraintControllers8(trackers.getNetworkStateTracker()), new ContraintControllers7(trackers.getNetworkStateTracker()), new ContraintControllers6(trackers.getNetworkStateTracker())));
        Intrinsics3.m34267g(trackers, "trackers");
    }
}
