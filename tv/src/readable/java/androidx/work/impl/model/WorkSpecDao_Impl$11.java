package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkSpecDao_Impl.java */
class WorkSpecDao_Impl$11 extends SharedSQLiteStatement {
    final WorkSpecDao_Impl this$0;

    public WorkSpecDao_Impl$11(WorkSpecDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
    }
}
