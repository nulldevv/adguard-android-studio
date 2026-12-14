package androidx.work;

/** WorkContinuation.java */
public abstract class WorkContinuation {
    public WorkContinuation() {}

    public static androidx.work.WorkContinuation combine(java.util.List list) {
        Object object = list.get(0);
        androidx.work.WorkContinuation workContinuation = (androidx.work.WorkContinuation) object;
        return workContinuation.combineInternal(list);
    }

    public abstract androidx.work.WorkContinuation combineInternal(java.util.List list);

    public abstract androidx.work.Operation enqueue();

    public abstract a6.a getWorkInfos();

    public abstract androidx.lifecycle.LiveData getWorkInfosLiveData();

    public final androidx.work.WorkContinuation then(androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.then(list);
    }

    public abstract androidx.work.WorkContinuation then(java.util.List list);
}
