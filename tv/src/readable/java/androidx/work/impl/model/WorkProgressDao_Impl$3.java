package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/** WorkProgressDao_Impl.java */
class WorkProgressDao_Impl$3 extends SharedSQLiteStatement {
    final WorkProgressDao_Impl this$0;

    public WorkProgressDao_Impl$3(WorkProgressDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public String createQuery() {
        return "DELETE FROM WorkProgress";
    }
}
