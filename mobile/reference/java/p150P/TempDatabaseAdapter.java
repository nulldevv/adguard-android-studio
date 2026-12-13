package p150P;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction;
import java.util.List;
import p320e4.StorageValue;
import p320e4.SystemCallConfiguration;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseAdapterImpl;
import p353h4.DatabaseInfo;
import p353h4.DatabaseTableInfo;
import p353h4.RowIterator;
import p375j4.SqliteFunctionType;
import p386k4.UpsertQuery;
import p397l4.InterfaceC9494c;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P.b, reason: use source file name */
/* JADX INFO: compiled from: TempDatabaseAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ;2\u00020\u0001:\u0001<B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0015J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J=\u0010+\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u000f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0$H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010:\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006="}, m34209d2 = {"LP/b;", "Lh4/a;", "Ll4/c;", "fsAdapter", "Le4/f;", "systemCallConfiguration", "Lm3/N;", "threading", "<init>", "(Ll4/c;Le4/f;Lm3/N;)V", "Le7/E;", "close", "()V", "", "sql", "", "M0", "(Ljava/lang/String;)Z", "Lh4/d;", "tableInfo", "E", "(Lh4/d;)Z", "Le4/e;", "Lh4/g;", "A", "(Lh4/d;Ljava/lang/String;)Le4/e;", "Lk4/a;", "query", "N0", "(Lk4/a;)Z", "u0", "(Lh4/d;Ljava/lang/String;)Z", "m0", "k0", "(Lh4/d;)Le4/e;", Action.NAME_ATTRIBUTE, "", "Lj4/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "z0", "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "C0", "(Ljava/util/List;)Z", "e", "Ll4/c;", IntegerTokenConverter.CONVERTER_KEY, "Le4/f;", "j", "Lm3/N;", "k", "Le7/g;", "p", "()Lh4/a;", "databaseAdapter", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TempDatabaseAdapter implements DatabaseAdapter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 databaseAdapter;

    /* JADX INFO: renamed from: P.b$b */
    /* JADX INFO: compiled from: TempDatabaseAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh4/b;", "a", "()Lh4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<DatabaseAdapterImpl> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DatabaseAdapterImpl invoke() {
            return new DatabaseAdapterImpl(new DatabaseInfo(TempDatabaseAdapter.this.fsAdapter.getVirtualRootDir().mo34367b("databases").mo34367b("impex_virtual.db")), TempDatabaseAdapter.this.fsAdapter, TempDatabaseAdapter.this.systemCallConfiguration, TempDatabaseAdapter.this.threading);
        }
    }

    public TempDatabaseAdapter(InterfaceC9494c fsAdapter, SystemCallConfiguration systemCallConfiguration, Threading threading) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics3.m34267g(threading, "threading");
        this.fsAdapter = fsAdapter;
        this.systemCallConfiguration = systemCallConfiguration;
        this.threading = threading;
        this.databaseAdapter = LazyJVM.m27662b(new b());
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: A */
    public StorageValue<RowIterator> mo635A(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return m9403p().mo635A(tableInfo, sql);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: C0 */
    public boolean mo636C0(List<String> statements) {
        Intrinsics3.m34267g(statements, "statements");
        return m9403p().mo636C0(statements);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: E */
    public boolean mo637E(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return m9403p().mo637E(tableInfo);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: M0 */
    public boolean mo639M0(String sql) {
        Intrinsics3.m34267g(sql, "sql");
        return m9403p().mo639M0(sql);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: N0 */
    public boolean mo640N0(UpsertQuery query) {
        Intrinsics3.m34267g(query, "query");
        return m9403p().mo640N0(query);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: k0 */
    public StorageValue<Boolean> mo653k0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return m9403p().mo653k0(tableInfo);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: m0 */
    public boolean mo655m0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return m9403p().mo655m0(tableInfo);
    }

    /* JADX INFO: renamed from: p */
    public final DatabaseAdapter m9403p() {
        return (DatabaseAdapter) this.databaseAdapter.getValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: u0 */
    public boolean mo657u0(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return m9403p().mo657u0(tableInfo, sql);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: z0 */
    public boolean mo658z0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(function, "function");
        return m9403p().mo658z0(name, parameterTypes, returnType, deterministic, function);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
