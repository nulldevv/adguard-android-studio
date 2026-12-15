package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkSpecDao_Impl.java */
class WorkSpecDao_Impl$9 extends SharedSQLiteStatement {
    final WorkSpecDao_Impl this$0;

    public WorkSpecDao_Impl$9(WorkSpecDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
    }
}
