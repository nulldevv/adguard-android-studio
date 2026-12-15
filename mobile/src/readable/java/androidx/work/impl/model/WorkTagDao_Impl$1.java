package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;

/** WorkTagDao_Impl.java */
class WorkTagDao_Impl$1 extends EntityInsertionAdapter {
    final WorkTagDao_Impl this$0;

    public WorkTagDao_Impl$1(WorkTagDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkTag workTag) {
        if (workTag.getTag() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, workTag.getTag());
        }

        if (workTag.getWorkSpecId() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, workTag.getWorkSpecId());
        }
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Object value) {
        this.bind(supportSQLiteStatement, (WorkTag)value);
    }

    public String createQuery() {
        return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
    }
}
