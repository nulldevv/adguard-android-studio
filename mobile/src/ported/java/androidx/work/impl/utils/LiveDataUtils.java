package androidx.work.impl.utils;

/** LiveDataUtils.java */
public class LiveDataUtils {
    private LiveDataUtils() {}

    public static androidx.lifecycle.LiveData dedupedMappedLiveDataFor(androidx.lifecycle.LiveData liveData, androidx.arch.core.util.Function function, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        Object object = new Object();
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        androidx.work.impl.utils.LiveDataUtils$1 item = new androidx.work.impl.utils.LiveDataUtils$1(taskExecutor, object, function, mediatorLiveData);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item);
        return mediatorLiveData;
    }
}
