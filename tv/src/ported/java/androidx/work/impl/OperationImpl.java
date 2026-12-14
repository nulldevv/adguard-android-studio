package androidx.work.impl;

/** OperationImpl.java */
public class OperationImpl implements androidx.work.Operation {
    private final androidx.work.impl.utils.futures.SettableFuture mOperationFuture;
    private final androidx.lifecycle.MutableLiveData mOperationState;

    public OperationImpl() {
        androidx.lifecycle.MutableLiveData mutableLiveData = new androidx.lifecycle.MutableLiveData();
        this.mOperationState = mutableLiveData;
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        this.mOperationFuture = settableFuture;
        androidx.work.Operation$State$IN_PROGRESS iN_PROGRESS = androidx.work.Operation.IN_PROGRESS;
        this.markState((androidx.work.Operation$State) iN_PROGRESS);
    }

    public W4.a getResult() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = this.mOperationFuture;
        return settableFuture;
    }

    public androidx.lifecycle.LiveData getState() {
        androidx.lifecycle.MutableLiveData mutableLiveData = this.mOperationState;
        return mutableLiveData;
    }

    public void markState(androidx.work.Operation$State state) {
        androidx.lifecycle.MutableLiveData mutableLiveData = this.mOperationState;
        mutableLiveData.postValue((Object) state);
        boolean flag = state instanceof androidx.work.Operation$State$SUCCESS;
        if (!flag) {
            boolean flag2 = state instanceof androidx.work.Operation$State$FAILURE;
            if (!flag2) {
                return;
            }
            androidx.work.Operation$State$FAILURE fAILURE = (androidx.work.Operation$State$FAILURE) state;
            androidx.work.impl.utils.futures.SettableFuture settableFuture = this.mOperationFuture;
            Throwable throwable = fAILURE.getThrowable();
            settableFuture.setException(throwable);
            return;
        }
        androidx.work.impl.utils.futures.SettableFuture settableFuture2 = this.mOperationFuture;
        androidx.work.Operation$State$SUCCESS sUCCESS = (androidx.work.Operation$State$SUCCESS) state;
        settableFuture2.set((Object) sUCCESS);
    }
}
