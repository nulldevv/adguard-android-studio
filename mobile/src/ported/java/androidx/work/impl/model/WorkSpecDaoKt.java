package androidx.work.impl.model;

/** WorkSpecDao.kt */
public final class WorkSpecDaoKt {
    private static final String WORK_INFO_BY_IDS = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (:ids)";
    private static final String WORK_INFO_BY_NAME = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)";
    private static final String WORK_INFO_BY_TAG = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=:tag)";
    private static final String WORK_INFO_COLUMNS = "id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason";

    private WorkSpecDaoKt() {}

    public static final S8.e dedup(S8.e item, P8.D dispatcher) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) dispatcher, "dispatcher");
        androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1 item2 = new androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1(item);
        S8.e item3 = S8.g.d((S8.e) item2);
        return S8.g.h(item3, (j7.g) dispatcher);
    }

    public static final S8.e getWorkStatusPojoFlowDataForIds(androidx.work.impl.model.WorkSpecDao workSpecDao, java.util.UUID id) {
        kotlin.jvm.internal.p.g((Object) workSpecDao, "<this>");
        kotlin.jvm.internal.p.g((Object) id, "id");
        String text = String.valueOf((Object) id);
        java.util.List list = f7.q.e((Object) text);
        S8.e item = workSpecDao.getWorkStatusPojoFlowDataForIds(list);
        androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1 item2 = new androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1(item);
        return S8.g.d((S8.e) item2);
    }

    public static final S8.e getWorkStatusPojoFlowForName(androidx.work.impl.model.WorkSpecDao workSpecDao, P8.D dispatcher, String name) {
        kotlin.jvm.internal.p.g((Object) workSpecDao, "<this>");
        kotlin.jvm.internal.p.g((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.g((Object) name, "name");
        S8.e item = workSpecDao.getWorkStatusPojoFlowForName(name);
        return androidx.work.impl.model.WorkSpecDaoKt.dedup(item, dispatcher);
    }

    public static final S8.e getWorkStatusPojoFlowForTag(androidx.work.impl.model.WorkSpecDao workSpecDao, P8.D dispatcher, String tag) {
        kotlin.jvm.internal.p.g((Object) workSpecDao, "<this>");
        kotlin.jvm.internal.p.g((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        S8.e item = workSpecDao.getWorkStatusPojoFlowForTag(tag);
        return androidx.work.impl.model.WorkSpecDaoKt.dedup(item, dispatcher);
    }
}
