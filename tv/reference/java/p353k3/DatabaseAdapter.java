package p353k3;

import ch.qos.logback.core.joran.action.Action;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction;
import java.util.List;
import p323h3.StorageValue;
import p373m3.SqliteFunctionType;
import p383n3.UpsertQuery;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: k3.a, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010 \u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H&¢\u0006\u0004\b#\u0010$¨\u0006%"}, m19802d2 = {"Lk3/a;", "Ljava/lang/AutoCloseable;", "", "sql", "", "F0", "(Ljava/lang/String;)Z", "Lk3/d;", "tableInfo", "r0", "(Lk3/d;)Z", "Lh3/e;", "Lk3/g;", "R", "(Lk3/d;Ljava/lang/String;)Lh3/e;", "Ln3/a;", "query", "l0", "(Ln3/a;)Z", "K0", "(Lk3/d;Ljava/lang/String;)Z", "G0", "t", "(Lk3/d;)Lh3/e;", Action.NAME_ATTRIBUTE, "", "Lm3/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "f0", "(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "y0", "(Ljava/util/List;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DatabaseAdapter extends AutoCloseable {
    /* JADX INFO: renamed from: F0 */
    boolean mo19227F0(String sql);

    /* JADX INFO: renamed from: G0 */
    boolean mo19228G0(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: K0 */
    boolean mo19229K0(DatabaseTableInfo tableInfo, String sql);

    /* JADX INFO: renamed from: R */
    StorageValue<RowIterator> mo19230R(DatabaseTableInfo tableInfo, String sql);

    /* JADX INFO: renamed from: f0 */
    boolean mo19231f0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function);

    /* JADX INFO: renamed from: l0 */
    boolean mo19232l0(UpsertQuery query);

    /* JADX INFO: renamed from: r0 */
    boolean mo19233r0(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: t */
    StorageValue<Boolean> mo19234t(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: y0 */
    boolean mo19235y0(List<String> statements);
}
