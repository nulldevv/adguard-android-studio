package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;

/** ResultReceiver.java */
public class ResultReceiver$b extends android.support.v4.os.a$a {
    public final ResultReceiver c;

    public ResultReceiver$b(ResultReceiver resultReceiver) {
        this.c = resultReceiver;
    }

    public void l0(int number, Bundle bundle) {
        ResultReceiver resultReceiver = this.c;
        Handler handler = resultReceiver.i;
        if (handler != null) {
            handler.post(new ResultReceiver$c(resultReceiver, number, bundle));
        } else {
            resultReceiver.a(number, bundle);
        }
    }
}
