package androidx.work.impl.model;

/** RawWorkInfoDao.kt */
public final class RawWorkInfoDaoKt {
    private RawWorkInfoDaoKt() {}

    public static final S8.e getWorkInfoPojosFlow(androidx.work.impl.model.RawWorkInfoDao rawWorkInfoDao, P8.D dispatcher, androidx.sqlite.db.SupportSQLiteQuery query) {
        kotlin.jvm.internal.p.g((Object) rawWorkInfoDao, "<this>");
        kotlin.jvm.internal.p.g((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.g((Object) query, "query");
        S8.e item = rawWorkInfoDao.getWorkInfoPojosFlow(query);
        return androidx.work.impl.model.WorkSpecDaoKt.dedup(item, dispatcher);
    }
}
