package androidx.room;

/** RoomDatabase.kt */
final class RoomDatabase$beginTransaction$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.room.RoomDatabase this$0;

    public RoomDatabase$beginTransaction$1(androidx.room.RoomDatabase roomDatabase) {
        super(1);
        this.this$0 = roomDatabase;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        androidx.room.RoomDatabase roomDatabase = this.this$0;
        androidx.room.RoomDatabase.access$internalBeginTransaction(roomDatabase);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
