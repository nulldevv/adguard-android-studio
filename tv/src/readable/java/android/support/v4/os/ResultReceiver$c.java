package android.support.v4.os;

import android.os.Bundle;

/** ResultReceiver.java */
public class ResultReceiver$c implements Runnable {
    public final int e;
    public final Bundle i;
    public final ResultReceiver j;

    public ResultReceiver$c(ResultReceiver resultReceiver, int number, Bundle bundle) {
        this.j = resultReceiver;
        this.e = number;
        this.i = bundle;
    }

    public void run() {
        this.j.a(this.e, this.i);
    }
}
