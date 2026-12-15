package androidx.work.multiprocess;

import android.os.IInterface;

public interface IListenableWorkerImpl extends IInterface {
    String DESCRIPTOR = "androidx$work$multiprocess$IListenableWorkerImpl".replace('$', '.');

    void interrupt(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);

    void startWork(byte[] bytes, IWorkManagerImplCallback iWorkManagerImplCallback);
}
