package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkSpecDao_Impl.java */
class WorkSpecDao_Impl$15 extends SharedSQLiteStatement {
    final WorkSpecDao_Impl this$0;

    public WorkSpecDao_Impl$15(WorkSpecDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }
}
