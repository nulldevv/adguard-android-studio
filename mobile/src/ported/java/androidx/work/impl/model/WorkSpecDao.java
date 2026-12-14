package androidx.work.impl.model;

/** WorkSpecDao.kt */
public interface WorkSpecDao {
    int countNonFinishedContentUriTriggerWorkers();

    void delete(String text);

    java.util.List getAllEligibleWorkSpecsForScheduling(int value);

    java.util.List getAllUnfinishedWork();

    java.util.List getAllWorkSpecIds();

    androidx.lifecycle.LiveData getAllWorkSpecIdsLiveData();

    java.util.List getEligibleWorkForScheduling(int value);

    java.util.List getEligibleWorkForSchedulingWithContentUris();

    java.util.List getInputsFromPrerequisites(String text);

    java.util.List getRecentlyCompletedWork(long value);

    java.util.List getRunningWork();

    androidx.lifecycle.LiveData getScheduleRequestedAtLiveData(String text);

    java.util.List getScheduledWork();

    androidx.work.WorkInfo$State getState(String text);

    java.util.List getUnfinishedWorkWithName(String text);

    java.util.List getUnfinishedWorkWithTag(String text);

    androidx.work.impl.model.WorkSpec getWorkSpec(String text);

    java.util.List getWorkSpecIdAndStatesForName(String text);

    S8.e getWorkStatusPojoFlowDataForIds(java.util.List list);

    S8.e getWorkStatusPojoFlowForName(String text);

    S8.e getWorkStatusPojoFlowForTag(String text);

    androidx.work.impl.model.WorkSpec$WorkInfoPojo getWorkStatusPojoForId(String text);

    java.util.List getWorkStatusPojoForIds(java.util.List list);

    java.util.List getWorkStatusPojoForName(String text);

    java.util.List getWorkStatusPojoForTag(String text);

    androidx.lifecycle.LiveData getWorkStatusPojoLiveDataForIds(java.util.List list);

    androidx.lifecycle.LiveData getWorkStatusPojoLiveDataForName(String text);

    androidx.lifecycle.LiveData getWorkStatusPojoLiveDataForTag(String text);

    boolean hasUnfinishedWork();

    void incrementGeneration(String text);

    void incrementPeriodCount(String text);

    int incrementWorkSpecRunAttemptCount(String text);

    void insertWorkSpec(androidx.work.impl.model.WorkSpec workSpec);

    int markWorkSpecScheduled(String text, long value);

    void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();

    int resetScheduledState();

    void resetWorkSpecNextScheduleTimeOverride(String text, int value);

    int resetWorkSpecRunAttemptCount(String text);

    int setCancelledState(String text);

    void setLastEnqueueTime(String text, long value);

    void setNextScheduleTimeOverride(String text, long value);

    void setOutput(String text, androidx.work.Data data);

    int setState(androidx.work.WorkInfo$State state, String text);

    void setStopReason(String text, int value);

    void updateWorkSpec(androidx.work.impl.model.WorkSpec workSpec);
}
