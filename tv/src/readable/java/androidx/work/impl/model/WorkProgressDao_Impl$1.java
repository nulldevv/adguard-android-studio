package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Data;

/** WorkProgressDao_Impl.java */
class WorkProgressDao_Impl$1 extends EntityInsertionAdapter {
    final WorkProgressDao_Impl this$0;

    public WorkProgressDao_Impl$1(WorkProgressDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkProgress workProgress) {
        if (workProgress.getWorkSpecId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, workProgress.getWorkSpecId());
        }

        byte[] bytes = Data.toByteArrayInternal(workProgress.getProgress());
        if (bytes == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindBlob(2, bytes);
        }
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Object value) {
        this.bind(supportSQLiteStatement, (WorkProgress)value);
    }

    public String createQuery() {
        return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
    }
}
