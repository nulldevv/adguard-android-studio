package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;

public class RescheduleReceiver extends BroadcastReceiver {
    private static final String TAG = Logger.tagWithPrefix("RescheduleReceiver");

    public void onReceive(Context context, Intent intent) {
        Logger logger = Logger.get();
        String text = TAG;
        StringBuilder builder = new StringBuilder();
        builder.append("Received intent ");
        builder.append(intent);
        logger.debug(text, builder.toString());

        try {
            WorkManagerImpl.getInstance(context).setReschedulePendingResult(this.goAsync());
        } catch (IllegalStateException illegalStateException) {
            Logger.get()
                .error(TAG, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", illegalStateException);
        }
    }
}
