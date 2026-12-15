package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkProgressDao_Impl.java */
class WorkProgressDao_Impl$2 extends SharedSQLiteStatement {
    final WorkProgressDao_Impl this$0;

    public WorkProgressDao_Impl$2(WorkProgressDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "DELETE from WorkProgress where work_spec_id=?";
    }
}
