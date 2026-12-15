package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;

/** PreferenceDao_Impl.java */
class PreferenceDao_Impl$1 extends EntityInsertionAdapter {
    final PreferenceDao_Impl this$0;

    public PreferenceDao_Impl$1(PreferenceDao_Impl this$0, RoomDatabase roomDatabase) {
        super(roomDatabase);
        this.this$0 = this$0;
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Preference preference) {
        if (preference.getKey() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, preference.getKey());
        }

        if (preference.getValue() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindLong(2, preference.getValue());
        }
    }

    public void bind(SupportSQLiteStatement supportSQLiteStatement, Object value) {
        this.bind(supportSQLiteStatement, (Preference)value);
    }

    public String createQuery() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }
}
