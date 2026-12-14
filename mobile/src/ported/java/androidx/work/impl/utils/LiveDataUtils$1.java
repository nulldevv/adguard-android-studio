package androidx.work.impl.utils;

/** LiveDataUtils.java */
class LiveDataUtils$1 implements androidx.lifecycle.Observer {
    Object mCurrentOutput;
    final Object val$lock;
    final androidx.arch.core.util.Function val$mappingMethod;
    final androidx.lifecycle.MediatorLiveData val$outputLiveData;
    final androidx.work.impl.utils.taskexecutor.TaskExecutor val$workTaskExecutor;

    public LiveDataUtils$1(androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor, Object object, androidx.arch.core.util.Function function, androidx.lifecycle.MediatorLiveData mediatorLiveData) {
        this.val$workTaskExecutor = taskExecutor;
        this.val$lock = object;
        this.val$mappingMethod = function;
        this.val$outputLiveData = mediatorLiveData;
        this.mCurrentOutput = null;
    }

    public void onChanged(Object object) {
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.val$workTaskExecutor;
        androidx.work.impl.utils.LiveDataUtils$1$1 item = new androidx.work.impl.utils.LiveDataUtils$1$1(this, object);
        taskExecutor.executeOnTaskThread((Runnable) item);
    }
}
