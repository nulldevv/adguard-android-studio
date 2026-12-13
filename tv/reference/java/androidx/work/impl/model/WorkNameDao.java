package androidx.work.impl.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: WorkNameDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m19802d2 = {"Landroidx/work/impl/model/WorkNameDao;", "", "Landroidx/work/impl/model/WorkName;", "workName", "Lm6/E;", "insert", "(Landroidx/work/impl/model/WorkName;)V", "", Action.NAME_ATTRIBUTE, "", "getWorkSpecIdsWithName", "(Ljava/lang/String;)Ljava/util/List;", "workSpecId", "getNamesForWorkSpecId", "work-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface WorkNameDao {
    @Query("SELECT name FROM workname WHERE work_spec_id=:workSpecId")
    List<String> getNamesForWorkSpecId(String workSpecId);

    @Query("SELECT work_spec_id FROM workname WHERE name=:name")
    List<String> getWorkSpecIdsWithName(String name);

    @Insert(onConflict = 5)
    void insert(WorkName workName);
}
