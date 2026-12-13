package androidx.work.impl.model;

import androidx.work.WorkInfo;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p215X7.CoroutineDispatcher;
import p243a8.C2057g;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6._Collections;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt, reason: use source file name */
/* JADX INFO: compiled from: WorkSpecDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\r\u001a3\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, m19802d2 = {"Landroidx/work/impl/model/WorkSpecDao;", "Ljava/util/UUID;", "id", "La8/e;", "Landroidx/work/WorkInfo;", "getWorkStatusPojoFlowDataForIds", "(Landroidx/work/impl/model/WorkSpecDao;Ljava/util/UUID;)La8/e;", "LX7/D;", "dispatcher", "", Action.NAME_ATTRIBUTE, "", "getWorkStatusPojoFlowForName", "(Landroidx/work/impl/model/WorkSpecDao;LX7/D;Ljava/lang/String;)La8/e;", "tag", "getWorkStatusPojoFlowForTag", "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;", "dedup", "(La8/e;LX7/D;)La8/e;", "WORK_INFO_COLUMNS", "Ljava/lang/String;", "WORK_INFO_BY_IDS", "WORK_INFO_BY_TAG", "WORK_INFO_BY_NAME", "work-runtime_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class WorkSpecDao2 {
    private static final String WORK_INFO_BY_IDS = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (:ids)";
    private static final String WORK_INFO_BY_NAME = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)";
    private static final String WORK_INFO_BY_TAG = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=:tag)";
    private static final String WORK_INFO_COLUMNS = "id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason";

    public static final Flow3<List<WorkInfo>> dedup(final Flow3<? extends List<WorkSpec.WorkInfoPojo>> flow3, CoroutineDispatcher dispatcher) {
        Intrinsics.m19859f(flow3, "<this>");
        Intrinsics.m19859f(dispatcher, "dispatcher");
        return C2057g.m8914h(C2057g.m8910d(new Flow3<List<? extends WorkInfo>>() { // from class: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1

            /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2 */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "R", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
            public static final class C33032<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
                @DebugMetadata(m24784c = "androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2", m24785f = "WorkSpecDao.kt", m24786l = {223}, m24787m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl3 {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p446t6.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C33032.this.emit(null, this);
                    }
                }

                public C33032(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p243a8.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i9 = anonymousClass1.label;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i9 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM23916d = Intrinsics3.m23916d();
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        Result3.m21617b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((WorkSpec.WorkInfoPojo) it.next()).toWorkInfo());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objM23916d) {
                            return objM23916d;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m21617b(obj2);
                    }
                    return Unit.f18551a;
                }
            }

            @Override // p243a8.Flow3
            public Object collect(FlowCollector<? super List<? extends WorkInfo>> flowCollector, Continuation continuation) {
                Object objCollect = flow3.collect(new C33032(flowCollector), continuation);
                return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
            }
        }), dispatcher);
    }

    public static final Flow3<WorkInfo> getWorkStatusPojoFlowDataForIds(WorkSpecDao workSpecDao, UUID id) {
        Intrinsics.m19859f(workSpecDao, "<this>");
        Intrinsics.m19859f(id, "id");
        final Flow3<List<WorkSpec.WorkInfoPojo>> workStatusPojoFlowDataForIds = workSpecDao.getWorkStatusPojoFlowDataForIds(CollectionsJVM.m22317e(String.valueOf(id)));
        return C2057g.m8910d(new Flow3<WorkInfo>() { // from class: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1

            /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2 */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "R", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
            public static final class C33042<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
                @DebugMetadata(m24784c = "androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2", m24785f = "WorkSpecDao.kt", m24786l = {223}, m24787m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl3 {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p446t6.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C33042.this.emit(null, this);
                    }
                }

                public C33042(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p243a8.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i9 = anonymousClass1.label;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i9 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM23916d = Intrinsics3.m23916d();
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        Result3.m21617b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        WorkSpec.WorkInfoPojo workInfoPojo = (WorkSpec.WorkInfoPojo) _Collections.m21925o0((List) obj);
                        WorkInfo workInfo = workInfoPojo != null ? workInfoPojo.toWorkInfo() : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(workInfo, anonymousClass1) == objM23916d) {
                            return objM23916d;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m21617b(obj2);
                    }
                    return Unit.f18551a;
                }
            }

            @Override // p243a8.Flow3
            public Object collect(FlowCollector<? super WorkInfo> flowCollector, Continuation continuation) {
                Object objCollect = workStatusPojoFlowDataForIds.collect(new C33042(flowCollector), continuation);
                return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
            }
        });
    }

    public static final Flow3<List<WorkInfo>> getWorkStatusPojoFlowForName(WorkSpecDao workSpecDao, CoroutineDispatcher dispatcher, String name) {
        Intrinsics.m19859f(workSpecDao, "<this>");
        Intrinsics.m19859f(dispatcher, "dispatcher");
        Intrinsics.m19859f(name, "name");
        return dedup(workSpecDao.getWorkStatusPojoFlowForName(name), dispatcher);
    }

    public static final Flow3<List<WorkInfo>> getWorkStatusPojoFlowForTag(WorkSpecDao workSpecDao, CoroutineDispatcher dispatcher, String tag) {
        Intrinsics.m19859f(workSpecDao, "<this>");
        Intrinsics.m19859f(dispatcher, "dispatcher");
        Intrinsics.m19859f(tag, "tag");
        return dedup(workSpecDao.getWorkStatusPojoFlowForTag(tag), dispatcher);
    }
}
