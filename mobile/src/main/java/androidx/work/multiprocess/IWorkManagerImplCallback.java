package androidx.work.multiprocess;

import android.os.IInterface;

public interface IWorkManagerImplCallback extends IInterface {
    String DESCRIPTOR = "androidx$work$multiprocess$IWorkManagerImplCallback".replace('$', '.');

    void onFailure(String text);

    void onSuccess(byte[] bytes);
}
