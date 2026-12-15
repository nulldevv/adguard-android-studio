package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** SystemIdInfoDao_Impl.java */
class SystemIdInfoDao_Impl$2 extends SharedSQLiteStatement {
    final SystemIdInfoDao_Impl this$0;

    public SystemIdInfoDao_Impl$2(SystemIdInfoDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
    }
}
