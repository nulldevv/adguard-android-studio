package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;

/** WorkNameDao_Impl.java */
class WorkNameDao_Impl$1 extends EntityInsertionAdapter {
    final WorkNameDao_Impl this$0;

    public WorkNameDao_Impl$1(WorkNameDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkName workName) {
        if (workName.getName() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, workName.getName());
        }

        if (workName.getWorkSpecId() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, workName.getWorkSpecId());
        }
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Object value) {
        this.bind(supportSQLiteStatement, (WorkName)value);
    }

    public String createQuery() {
        return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
    }
}
