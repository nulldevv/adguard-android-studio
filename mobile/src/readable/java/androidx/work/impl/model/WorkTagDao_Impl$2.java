package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkTagDao_Impl.java */
class WorkTagDao_Impl$2 extends SharedSQLiteStatement {
    final WorkTagDao_Impl this$0;

    public WorkTagDao_Impl$2(WorkTagDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "DELETE FROM worktag WHERE work_spec_id=?";
    }
}
