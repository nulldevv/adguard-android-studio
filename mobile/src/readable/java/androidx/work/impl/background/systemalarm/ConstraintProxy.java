package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import java.util.Iterator;
import java.util.List;

abstract class ConstraintProxy extends BroadcastReceiver {
    private static final String TAG = Logger.tagWithPrefix("ConstraintProxy");

    public ConstraintProxy() {
    }

    public static void updateAll(Context context, List list) {
        Iterator iterator = list.iterator();
        boolean flag = false;
        boolean flag2 = false;
        boolean flag3 = flag2;
        boolean flag4 = flag2;

        boolean flag5;
        boolean flag6;
        boolean flag7;
        boolean flag8;
        while (true) {
            flag6 = flag;
            flag7 = flag2;
            flag8 = flag3;
            flag5 = flag4;
            if (!iterator.hasNext()) {
                break;
            }

            Constraints constraints = ((WorkSpec)iterator.next()).constraints;
            flag6 = flag | constraints.requiresBatteryNotLow();
            flag7 = flag2 | constraints.requiresCharging();
            flag8 = flag3 | constraints.requiresStorageNotLow();
            boolean flag9 = constraints.getRequiredNetworkType() != NetworkType.NOT_REQUIRED;

            flag5 = flag4 | flag9;
            flag = flag6;
            flag2 = flag7;
            flag3 = flag8;
            flag4 = flag5;
            if (flag6) {
                flag = flag6;
                flag2 = flag7;
                flag3 = flag8;
                flag4 = flag5;
                if (flag7) {
                    flag = flag6;
                    flag2 = flag7;
                    flag3 = flag8;
                    flag4 = flag5;
                    if (flag8) {
                        flag = flag6;
                        flag2 = flag7;
                        flag3 = flag8;
                        flag4 = flag5;
                        if (flag5) {
                            break;
                        }
                    }
                }
            }
        }

        context.sendBroadcast(ConstraintProxyUpdateReceiver.newConstraintProxyUpdateIntent(context, flag6, flag7, flag8, flag5));
    }

    public void onReceive(Context context, Intent intent) {
        Logger logger = Logger.get();
        String text = TAG;
        StringBuilder builder = new StringBuilder();
        builder.append("onReceive : ");
        builder.append(intent);
        logger.debug(text, builder.toString());
        context.startService(CommandHandler.createConstraintsChangedIntent(context));
    }
}
