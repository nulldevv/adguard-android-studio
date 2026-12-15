package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkSpecDao_Impl.java */
class WorkSpecDao_Impl$17 extends SharedSQLiteStatement {
    final WorkSpecDao_Impl this$0;

    public WorkSpecDao_Impl$17(WorkSpecDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "UPDATE workspec SET stop_reason=? WHERE id=?";
    }
}
