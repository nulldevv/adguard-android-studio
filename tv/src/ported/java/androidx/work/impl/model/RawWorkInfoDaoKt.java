package androidx.work.impl.model;

/** RawWorkInfoDao.kt */
public final class RawWorkInfoDaoKt {
    private RawWorkInfoDaoKt() {}

    public static final a8.e getWorkInfoPojosFlow(androidx.work.impl.model.RawWorkInfoDao rawWorkInfoDao, X7.D dispatcher, androidx.sqlite.db.SupportSQLiteQuery query) {
        kotlin.jvm.internal.p.f((Object) rawWorkInfoDao, "<this>");
        kotlin.jvm.internal.p.f((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.f((Object) query, "query");
        a8.e item = rawWorkInfoDao.getWorkInfoPojosFlow(query);
        return androidx.work.impl.model.WorkSpecDaoKt.dedup(item, dispatcher);
    }
}
