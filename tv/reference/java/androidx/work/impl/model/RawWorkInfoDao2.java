package androidx.work.impl.model;

import androidx.sqlite.p247db.SupportSQLiteQuery;
import androidx.work.WorkInfo;
import java.util.List;
import p215X7.CoroutineDispatcher;
import p243a8.Flow3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.model.RawWorkInfoDaoKt, reason: use source file name */
/* JADX INFO: compiled from: RawWorkInfoDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Landroidx/work/impl/model/RawWorkInfoDao;", "LX7/D;", "dispatcher", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "La8/e;", "", "Landroidx/work/WorkInfo;", "getWorkInfoPojosFlow", "(Landroidx/work/impl/model/RawWorkInfoDao;LX7/D;Landroidx/sqlite/db/SupportSQLiteQuery;)La8/e;", "work-runtime_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class RawWorkInfoDao2 {
    public static final Flow3<List<WorkInfo>> getWorkInfoPojosFlow(RawWorkInfoDao rawWorkInfoDao, CoroutineDispatcher dispatcher, SupportSQLiteQuery query) {
        Intrinsics.m19859f(rawWorkInfoDao, "<this>");
        Intrinsics.m19859f(dispatcher, "dispatcher");
        Intrinsics.m19859f(query, "query");
        return WorkSpecDao2.dedup(rawWorkInfoDao.getWorkInfoPojosFlow(query), dispatcher);
    }
}
