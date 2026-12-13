package androidx.work.impl.model;

import androidx.work.WorkInfo;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p159P8.CoroutineDispatcher;
import p189S8.C2018g;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt, reason: use source file name */
/* JADX INFO: compiled from: WorkSpecDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\r\u001a3\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, m34209d2 = {"Landroidx/work/impl/model/WorkSpecDao;", "Ljava/util/UUID;", "id", "LS8/e;", "Landroidx/work/WorkInfo;", "getWorkStatusPojoFlowDataForIds", "(Landroidx/work/impl/model/WorkSpecDao;Ljava/util/UUID;)LS8/e;", "LP8/D;", "dispatcher", "", Action.NAME_ATTRIBUTE, "", "getWorkStatusPojoFlowForName", "(Landroidx/work/impl/model/WorkSpecDao;LP8/D;Ljava/lang/String;)LS8/e;", "tag", "getWorkStatusPojoFlowForTag", "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;", "dedup", "(LS8/e;LP8/D;)LS8/e;", "WORK_INFO_COLUMNS", "Ljava/lang/String;", "WORK_INFO_BY_IDS", "WORK_INFO_BY_TAG", "WORK_INFO_BY_NAME", "work-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class WorkSpecDao2 {
    private static final String WORK_INFO_BY_IDS = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (:ids)";
    private static final String WORK_INFO_BY_NAME = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)";
    private static final String WORK_INFO_BY_TAG = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=:tag)";
    private static final String WORK_INFO_COLUMNS = "id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason";

    public static final Flow3<List<WorkInfo>> dedup(final Flow3<? extends List<WorkSpec.WorkInfoPojo>> flow3, CoroutineDispatcher dispatcher) {
        Intrinsics3.m34267g(flow3, "<this>");
        Intrinsics3.m34267g(dispatcher, "dispatcher");
        return C2018g.m11043h(C2018g.m11039d(new Flow3<List<? extends WorkInfo>>() { // from class: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1

            /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2 */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "R", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
            public static final class C40242<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
                @DebugMetadata(m34385c = "androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2", m34386f = "WorkSpecDao.kt", m34387l = {223}, m34388m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl3 {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p400l7.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C40242.this.emit(null, this);
                    }
                }

                public C40242(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p189S8.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i10 = anonymousClass1.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM33856d = Intrinsics2.m33856d();
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        Result3.m27673b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((WorkSpec.WorkInfoPojo) it.next()).toWorkInfo());
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objM33856d) {
                            return objM33856d;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m27673b(obj2);
                    }
                    return Unit.f31232a;
                }
            }

            @Override // p189S8.Flow3
            public Object collect(FlowCollector<? super List<? extends WorkInfo>> flowCollector, Continuation continuation) {
                Object objCollect = flow3.collect(new C40242(flowCollector), continuation);
                return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
            }
        }), dispatcher);
    }

    public static final Flow3<WorkInfo> getWorkStatusPojoFlowDataForIds(WorkSpecDao workSpecDao, UUID id) {
        Intrinsics3.m34267g(workSpecDao, "<this>");
        Intrinsics3.m34267g(id, "id");
        final Flow3<List<WorkSpec.WorkInfoPojo>> workStatusPojoFlowDataForIds = workSpecDao.getWorkStatusPojoFlowDataForIds(CollectionsJVM.m28616e(String.valueOf(id)));
        return C2018g.m11039d(new Flow3<WorkInfo>() { // from class: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1

            /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2 */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "R", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
            public static final class C40252<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
                @DebugMetadata(m34385c = "androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2", m34386f = "WorkSpecDao.kt", m34387l = {223}, m34388m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl3 {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p400l7.ContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C40252.this.emit(null, this);
                    }
                }

                public C40252(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p189S8.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i10 = anonymousClass1.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM33856d = Intrinsics2.m33856d();
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        Result3.m27673b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        WorkSpec.WorkInfoPojo workInfoPojo = (WorkSpec.WorkInfoPojo) _Collections.m28216n0((List) obj);
                        WorkInfo workInfo = workInfoPojo != null ? workInfoPojo.toWorkInfo() : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(workInfo, anonymousClass1) == objM33856d) {
                            return objM33856d;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result3.m27673b(obj2);
                    }
                    return Unit.f31232a;
                }
            }

            @Override // p189S8.Flow3
            public Object collect(FlowCollector<? super WorkInfo> flowCollector, Continuation continuation) {
                Object objCollect = workStatusPojoFlowDataForIds.collect(new C40252(flowCollector), continuation);
                return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
            }
        });
    }

    public static final Flow3<List<WorkInfo>> getWorkStatusPojoFlowForName(WorkSpecDao workSpecDao, CoroutineDispatcher dispatcher, String name) {
        Intrinsics3.m34267g(workSpecDao, "<this>");
        Intrinsics3.m34267g(dispatcher, "dispatcher");
        Intrinsics3.m34267g(name, "name");
        return dedup(workSpecDao.getWorkStatusPojoFlowForName(name), dispatcher);
    }

    public static final Flow3<List<WorkInfo>> getWorkStatusPojoFlowForTag(WorkSpecDao workSpecDao, CoroutineDispatcher dispatcher, String tag) {
        Intrinsics3.m34267g(workSpecDao, "<this>");
        Intrinsics3.m34267g(dispatcher, "dispatcher");
        Intrinsics3.m34267g(tag, "tag");
        return dedup(workSpecDao.getWorkStatusPojoFlowForTag(tag), dispatcher);
    }
}
