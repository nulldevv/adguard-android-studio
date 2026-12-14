package androidx.work.impl.background.systemalarm;

/** Alarms.java */
class Alarms {
    private static final String TAG;

    static {
        String text = androidx.work.Logger.tagWithPrefix("Alarms");
        TAG = text;
    }

    private Alarms() {}

    public static void cancelAlarm(android.content.Context context, androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.model.WorkGenerationalId workGenerationalId) {
        androidx.work.impl.model.SystemIdInfoDao systemIdInfoDao = workDatabase.systemIdInfoDao();
        androidx.work.impl.model.SystemIdInfo systemIdInfo = systemIdInfoDao.getSystemIdInfo(workGenerationalId);
        if (systemIdInfo == null) {
            return;
        }
        int value = systemIdInfo.systemId;
        androidx.work.impl.background.systemalarm.Alarms.cancelExactAlarm(context, workGenerationalId, value);
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.background.systemalarm.Alarms.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removing SystemIdInfo for workSpecId (");
        stringBuilder.append((Object) workGenerationalId);
        stringBuilder.append(")");
        String text2 = stringBuilder.toString();
        logger.debug(text, text2);
        systemIdInfoDao.removeSystemIdInfo(workGenerationalId);
    }

    private static void cancelExactAlarm(android.content.Context context, androidx.work.impl.model.WorkGenerationalId workGenerationalId, int value) {
        Object object = context.getSystemService("alarm");
        android.app.AlarmManager alarmManager = (android.app.AlarmManager) object;
        android.content.Intent intent = androidx.work.impl.background.systemalarm.CommandHandler.createDelayMetIntent(context, workGenerationalId);
        android.app.PendingIntent pendingIntent = android.app.PendingIntent.getService(context, value, intent, 0x24000000);
        if (pendingIntent == null) {
            return;
        }
        if (alarmManager == null) {
            return;
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.background.systemalarm.Alarms.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cancelling existing alarm with (workSpecId, systemId) (");
        stringBuilder.append((Object) workGenerationalId);
        stringBuilder.append(", ");
        stringBuilder.append(value);
        stringBuilder.append(")");
        String text2 = stringBuilder.toString();
        logger.debug(text, text2);
        alarmManager.cancel(pendingIntent);
    }

    public static void setAlarm(android.content.Context context, androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.model.WorkGenerationalId workGenerationalId, long value) {
        androidx.work.impl.model.SystemIdInfoDao systemIdInfoDao = workDatabase.systemIdInfoDao();
        androidx.work.impl.model.SystemIdInfo systemIdInfo = systemIdInfoDao.getSystemIdInfo(workGenerationalId);
        if (systemIdInfo == null) {
            androidx.work.impl.utils.IdGenerator idGenerator = new androidx.work.impl.utils.IdGenerator(workDatabase);
            int value2 = idGenerator.nextAlarmManagerId();
            androidx.work.impl.model.SystemIdInfo systemIdInfo2 = androidx.work.impl.model.SystemIdInfoKt.systemIdInfo(workGenerationalId, value2);
            systemIdInfoDao.insertSystemIdInfo(systemIdInfo2);
            androidx.work.impl.background.systemalarm.Alarms.setExactAlarm(context, workGenerationalId, value2, value);
            return;
        }
        int value3 = systemIdInfo.systemId;
        androidx.work.impl.background.systemalarm.Alarms.cancelExactAlarm(context, workGenerationalId, value3);
        int value4 = systemIdInfo.systemId;
        androidx.work.impl.background.systemalarm.Alarms.setExactAlarm(context, workGenerationalId, value4, value);
    }

    private static void setExactAlarm(android.content.Context context, androidx.work.impl.model.WorkGenerationalId workGenerationalId, int value, long value2) {
        Object object = context.getSystemService("alarm");
        android.app.AlarmManager alarmManager = (android.app.AlarmManager) object;
        android.content.Intent intent = androidx.work.impl.background.systemalarm.CommandHandler.createDelayMetIntent(context, workGenerationalId);
        android.app.PendingIntent pendingIntent = android.app.PendingIntent.getService(context, value, intent, 0xc000000);
        if (alarmManager == null) {
            return;
        }
        androidx.work.impl.background.systemalarm.Alarms$Api19Impl.setExact(alarmManager, 0, value2, pendingIntent);
    }
}
