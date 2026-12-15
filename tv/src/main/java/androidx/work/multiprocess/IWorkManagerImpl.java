package androidx.work.multiprocess;

import android.os.IInterface;

public interface IWorkManagerImpl extends IInterface {
    String DESCRIPTOR = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', '.');

    void cancelAllWork(IWorkManagerImplCallback iWorkManagerImplCallback);

    void cancelAllWorkByTag(String text, IWorkManagerImplCallback iWorkManagerImplCallback);

    void cancelUniqueWork(String text, IWorkManagerImplCallback iWorkManagerImplCallback);

    void cancelWorkById(String text, IWorkManagerImplCallback iWorkManagerImplCallback);

    void enqueueContinuation(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void enqueueWorkRequests(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void queryWorkInfo(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void setForegroundAsync(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void setProgress(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void updateUniquePeriodicWorkRequest(String text, byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);
}
