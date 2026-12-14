package androidx.work.impl.workers;

/** DiagnosticsWorker.kt */
public final class DiagnosticsWorker extends androidx.work.Worker {
    public DiagnosticsWorker(android.content.Context context, androidx.work.WorkerParameters parameters) {
        super(context, parameters);
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) parameters, "parameters");
    }

    public androidx.work.ListenableWorker$Result doWork() {
        android.content.Context context = this.getApplicationContext();
        androidx.work.impl.WorkManagerImpl workManagerImpl = androidx.work.impl.WorkManagerImpl.getInstance(context);
        kotlin.jvm.internal.p.e((Object) workManagerImpl, "getInstance(applicationContext)");
        androidx.work.impl.WorkDatabase workDatabase = workManagerImpl.getWorkDatabase();
        kotlin.jvm.internal.p.e((Object) workDatabase, "workManager.workDatabase");
        androidx.work.impl.model.WorkSpecDao workSpecDao = workDatabase.workSpecDao();
        androidx.work.impl.model.WorkNameDao workNameDao = workDatabase.workNameDao();
        androidx.work.impl.model.WorkTagDao workTagDao = workDatabase.workTagDao();
        androidx.work.impl.model.SystemIdInfoDao systemIdInfoDao = workDatabase.systemIdInfoDao();
        androidx.work.Configuration configuration = workManagerImpl.getConfiguration();
        androidx.work.Clock clock = configuration.getClock();
        long value = clock.currentTimeMillis();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.DAYS;
        long value2 = timeUnit.toMillis(1L);
        long value3 = (value - value2);
        java.util.List list = workSpecDao.getRecentlyCompletedWork(value3);
        java.util.List list2 = workSpecDao.getRunningWork();
        java.util.List list3 = workSpecDao.getAllEligibleWorkSpecsForScheduling(200);
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            boolean flag3 = ((java.util.Collection) list2).isEmpty();
            boolean flag4 = (flag3 ^ true);
            if (!flag4) {
                boolean flag5 = ((java.util.Collection) list3).isEmpty();
                boolean flag6 = (flag5 ^ true);
                if (!flag6) {
                    androidx.work.ListenableWorker$Result result = androidx.work.ListenableWorker$Result.success();
                    kotlin.jvm.internal.p.e((Object) result, "success()");
                    return result;
                }
                androidx.work.Logger logger = androidx.work.Logger.get();
                String text = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
                logger.info(text, "Enqueued work:\n\n");
                androidx.work.Logger logger2 = androidx.work.Logger.get();
                String text2 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
                String text3 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list3);
                logger2.info(text2, text3);
                androidx.work.ListenableWorker$Result result2 = androidx.work.ListenableWorker$Result.success();
                kotlin.jvm.internal.p.e((Object) result2, "success()");
                return result2;
            }
            androidx.work.Logger logger3 = androidx.work.Logger.get();
            String text4 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            logger3.info(text4, "Running work:\n\n");
            androidx.work.Logger logger4 = androidx.work.Logger.get();
            String text5 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            String text6 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list2);
            logger4.info(text5, text6);
            boolean flag7 = ((java.util.Collection) list3).isEmpty();
            boolean flag8 = (flag7 ^ true);
            if (!flag8) {
                androidx.work.ListenableWorker$Result result3 = androidx.work.ListenableWorker$Result.success();
                kotlin.jvm.internal.p.e((Object) result3, "success()");
                return result3;
            }
            androidx.work.Logger logger5 = androidx.work.Logger.get();
            String text7 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            logger5.info(text7, "Enqueued work:\n\n");
            androidx.work.Logger logger6 = androidx.work.Logger.get();
            String text8 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            String text9 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list3);
            logger6.info(text8, text9);
            androidx.work.ListenableWorker$Result result4 = androidx.work.ListenableWorker$Result.success();
            kotlin.jvm.internal.p.e((Object) result4, "success()");
            return result4;
        }
        androidx.work.Logger logger7 = androidx.work.Logger.get();
        String text10 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        logger7.info(text10, "Recently completed work:\n\n");
        androidx.work.Logger logger8 = androidx.work.Logger.get();
        String text11 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        String text12 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list);
        logger8.info(text11, text12);
        boolean flag9 = ((java.util.Collection) list2).isEmpty();
        boolean flag10 = (flag9 ^ true);
        if (!flag10) {
            boolean flag11 = ((java.util.Collection) list3).isEmpty();
            boolean flag12 = (flag11 ^ true);
            if (!flag12) {
                androidx.work.ListenableWorker$Result result5 = androidx.work.ListenableWorker$Result.success();
                kotlin.jvm.internal.p.e((Object) result5, "success()");
                return result5;
            }
            androidx.work.Logger logger9 = androidx.work.Logger.get();
            String text13 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            logger9.info(text13, "Enqueued work:\n\n");
            androidx.work.Logger logger10 = androidx.work.Logger.get();
            String text14 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
            String text15 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list3);
            logger10.info(text14, text15);
            androidx.work.ListenableWorker$Result result6 = androidx.work.ListenableWorker$Result.success();
            kotlin.jvm.internal.p.e((Object) result6, "success()");
            return result6;
        }
        androidx.work.Logger logger11 = androidx.work.Logger.get();
        String text16 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        logger11.info(text16, "Running work:\n\n");
        androidx.work.Logger logger12 = androidx.work.Logger.get();
        String text17 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        String text18 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list2);
        logger12.info(text17, text18);
        boolean flag13 = ((java.util.Collection) list3).isEmpty();
        boolean flag14 = (flag13 ^ true);
        if (!flag14) {
            androidx.work.ListenableWorker$Result result7 = androidx.work.ListenableWorker$Result.success();
            kotlin.jvm.internal.p.e((Object) result7, "success()");
            return result7;
        }
        androidx.work.Logger logger13 = androidx.work.Logger.get();
        String text19 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        logger13.info(text19, "Enqueued work:\n\n");
        androidx.work.Logger logger14 = androidx.work.Logger.get();
        String text20 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$getTAG$p();
        String text21 = androidx.work.impl.workers.DiagnosticsWorkerKt.access$workSpecRows(workNameDao, workTagDao, systemIdInfoDao, list3);
        logger14.info(text20, text21);
        androidx.work.ListenableWorker$Result result8 = androidx.work.ListenableWorker$Result.success();
        kotlin.jvm.internal.p.e((Object) result8, "success()");
        return result8;
    }
}
