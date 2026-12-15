package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;

public class SystemAlarmScheduler implements Scheduler {
    private static final String TAG = Logger.tagWithPrefix("SystemAlarmScheduler");
    private final Context mContext;

    public SystemAlarmScheduler(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private void scheduleWorkSpec(WorkSpec workSpec) {
        Logger logger = Logger.get();
        String text = TAG;
        StringBuilder builder = new StringBuilder();
        builder.append("Scheduling work with workSpecId ");
        builder.append(workSpec.id);
        logger.debug(text, builder.toString());
        Intent intent = CommandHandler.createScheduleWorkIntent(this.mContext, WorkSpecKt.generationalId(workSpec));
        this.mContext.startService(intent);
    }

    public void cancel(String text) {
        Intent intent = CommandHandler.createStopWorkIntent(this.mContext, text);
        this.mContext.startService(intent);
    }

    public boolean hasLimitedSchedulingSlots() {
        return true;
    }

    public void schedule(WorkSpec... value) {
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this.scheduleWorkSpec(value[index]);
        }
    }
}
