package androidx.work.multiprocess;

/** RemoteWorkContinuation.java */
public abstract class RemoteWorkContinuation {
    public RemoteWorkContinuation() {}

    public static androidx.work.multiprocess.RemoteWorkContinuation combine(java.util.List list) {
        Object object = list.get(0);
        androidx.work.multiprocess.RemoteWorkContinuation remoteWorkContinuation = (androidx.work.multiprocess.RemoteWorkContinuation) object;
        return remoteWorkContinuation.combineInternal(list);
    }

    public abstract androidx.work.multiprocess.RemoteWorkContinuation combineInternal(java.util.List list);

    public abstract W4.a enqueue();

    public final androidx.work.multiprocess.RemoteWorkContinuation then(androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.then(list);
    }

    public abstract androidx.work.multiprocess.RemoteWorkContinuation then(java.util.List list);
}
