package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;

/** SystemIdInfoDao_Impl.java */
class SystemIdInfoDao_Impl$1 extends EntityInsertionAdapter {
    final SystemIdInfoDao_Impl this$0;

    public SystemIdInfoDao_Impl$1(SystemIdInfoDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, SystemIdInfo systemIdInfo) {
        String text = systemIdInfo.workSpecId;
        if (text == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, text);
        }

        supportSQLiteStatement.bindLong(2, systemIdInfo.getGeneration());
        supportSQLiteStatement.bindLong(3, systemIdInfo.systemId);
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Object value) {
        this.bind(supportSQLiteStatement, (SystemIdInfo)value);
    }

    public String createQuery() {
        return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
    }
}
