package androidx.work.impl.model;

/** RawWorkInfoDao.kt */
public interface RawWorkInfoDao {
    java.util.List getWorkInfoPojos(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery);

    a8.e getWorkInfoPojosFlow(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery);

    androidx.lifecycle.LiveData getWorkInfoPojosLiveData(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery);
}
