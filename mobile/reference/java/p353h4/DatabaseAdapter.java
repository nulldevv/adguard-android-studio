package p353h4;

import ch.qos.logback.core.joran.action.Action;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction;
import java.util.List;
import p320e4.StorageValue;
import p375j4.SqliteFunctionType;
import p386k4.UpsertQuery;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: h4.a, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010 \u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H&¢\u0006\u0004\b#\u0010$¨\u0006%"}, m34209d2 = {"Lh4/a;", "Ljava/lang/AutoCloseable;", "", "sql", "", "M0", "(Ljava/lang/String;)Z", "Lh4/d;", "tableInfo", "E", "(Lh4/d;)Z", "Le4/e;", "Lh4/g;", "A", "(Lh4/d;Ljava/lang/String;)Le4/e;", "Lk4/a;", "query", "N0", "(Lk4/a;)Z", "u0", "(Lh4/d;Ljava/lang/String;)Z", "m0", "k0", "(Lh4/d;)Le4/e;", Action.NAME_ATTRIBUTE, "", "Lj4/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "z0", "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "C0", "(Ljava/util/List;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DatabaseAdapter extends AutoCloseable {
    /* JADX INFO: renamed from: A */
    StorageValue<RowIterator> mo635A(DatabaseTableInfo tableInfo, String sql);

    /* JADX INFO: renamed from: C0 */
    boolean mo636C0(List<String> statements);

    /* JADX INFO: renamed from: E */
    boolean mo637E(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: M0 */
    boolean mo639M0(String sql);

    /* JADX INFO: renamed from: N0 */
    boolean mo640N0(UpsertQuery query);

    /* JADX INFO: renamed from: k0 */
    StorageValue<Boolean> mo653k0(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: m0 */
    boolean mo655m0(DatabaseTableInfo tableInfo);

    /* JADX INFO: renamed from: u0 */
    boolean mo657u0(DatabaseTableInfo tableInfo, String sql);

    /* JADX INFO: renamed from: z0 */
    boolean mo658z0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function);
}
