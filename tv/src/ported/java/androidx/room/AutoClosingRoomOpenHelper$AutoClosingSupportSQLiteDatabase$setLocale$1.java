package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setLocale$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final java.util.Locale $locale;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setLocale$1(java.util.Locale locale) {
        super(1);
        this.$locale = locale;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        java.util.Locale locale = this.$locale;
        db.setLocale(locale);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
