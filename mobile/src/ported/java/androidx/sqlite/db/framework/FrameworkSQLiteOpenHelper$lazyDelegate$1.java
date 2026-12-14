package androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt */
final class FrameworkSQLiteOpenHelper$lazyDelegate$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper this$0;

    public FrameworkSQLiteOpenHelper$lazyDelegate$1(androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper) {
        super(0);
        this.this$0 = frameworkSQLiteOpenHelper;
    }

    public final androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper invokeTyped() {
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper = this.this$0;
        String text = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getName$p(frameworkSQLiteOpenHelper);
        if (text == null) {
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper2 = this.this$0;
            android.content.Context context = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getContext$p(frameworkSQLiteOpenHelper2);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper3 = this.this$0;
            String text2 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getName$p(frameworkSQLiteOpenHelper3);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder dBRefHolder = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder((androidx.sqlite.db.framework.FrameworkSQLiteDatabase) null);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper4 = this.this$0;
            androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getCallback$p(frameworkSQLiteOpenHelper4);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper5 = this.this$0;
            boolean flag = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getAllowDataLossOnRecovery$p(frameworkSQLiteOpenHelper5);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper openHelper = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper(context, text2, dBRefHolder, callback, flag);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper6 = this.this$0;
            boolean flag2 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getWriteAheadLoggingEnabled$p(frameworkSQLiteOpenHelper6);
            androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled((android.database.sqlite.SQLiteOpenHelper) openHelper, flag2);
            return openHelper;
        }
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper7 = this.this$0;
        boolean flag3 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getUseNoBackupDirectory$p(frameworkSQLiteOpenHelper7);
        if (!flag3) {
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper8 = this.this$0;
            android.content.Context context2 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getContext$p(frameworkSQLiteOpenHelper8);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper9 = this.this$0;
            String text3 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getName$p(frameworkSQLiteOpenHelper9);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder dBRefHolder2 = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder((androidx.sqlite.db.framework.FrameworkSQLiteDatabase) null);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper10 = this.this$0;
            androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback2 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getCallback$p(frameworkSQLiteOpenHelper10);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper11 = this.this$0;
            boolean flag4 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getAllowDataLossOnRecovery$p(frameworkSQLiteOpenHelper11);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper openHelper2 = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper(context2, text3, dBRefHolder2, callback2, flag4);
            androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper12 = this.this$0;
            boolean flag5 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getWriteAheadLoggingEnabled$p(frameworkSQLiteOpenHelper12);
            androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled((android.database.sqlite.SQLiteOpenHelper) openHelper2, flag5);
            return openHelper2;
        }
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper13 = this.this$0;
        android.content.Context context3 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getContext$p(frameworkSQLiteOpenHelper13);
        java.io.File file = androidx.sqlite.db.SupportSQLiteCompat$Api21Impl.getNoBackupFilesDir(context3);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper14 = this.this$0;
        String text4 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getName$p(frameworkSQLiteOpenHelper14);
        java.io.File file2 = new java.io.File(file, text4);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper15 = this.this$0;
        android.content.Context context4 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getContext$p(frameworkSQLiteOpenHelper15);
        String text5 = file2.getAbsolutePath();
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder dBRefHolder3 = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder((androidx.sqlite.db.framework.FrameworkSQLiteDatabase) null);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper16 = this.this$0;
        androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback3 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getCallback$p(frameworkSQLiteOpenHelper16);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper17 = this.this$0;
        boolean flag6 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getAllowDataLossOnRecovery$p(frameworkSQLiteOpenHelper17);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper openHelper3 = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper(context4, text5, dBRefHolder3, callback3, flag6);
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper18 = this.this$0;
        boolean flag7 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.access$getWriteAheadLoggingEnabled$p(frameworkSQLiteOpenHelper18);
        androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled((android.database.sqlite.SQLiteOpenHelper) openHelper3, flag7);
        return openHelper3;
    }

    public Object invoke() {
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper openHelper = this.invokeTyped();
        return openHelper;
    }
}
