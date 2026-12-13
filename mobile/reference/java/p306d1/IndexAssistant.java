package p306d1;

import ch.qos.logback.core.joran.action.Action;
import p022C1.StatisticsTable;
import p022C1.StatisticsTableInfo;
import p353h4.DatabaseAdapter;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: d1.g, reason: use source file name */
/* JADX INFO: compiled from: IndexAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"Ld1/g;", "", "Lh4/a;", "dbAdapter", "<init>", "(Lh4/a;)V", "Le7/E;", "a", "()V", "b", "Lh4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IndexAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    /* JADX INFO: renamed from: d1.g$a */
    /* JADX INFO: compiled from: IndexAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Ld1/g$a;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "IdxAverageTime", "IdxCompanyId", "IdxCompanyDomain", "IdxPackageName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        IdxAverageTime("idx_average_time"),
        IdxCompanyId("idx_company_id"),
        IdxCompanyDomain("idx_company_domain"),
        IdxPackageName("idx_package_name");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final String key;

        a(String str) {
            this.key = str;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public String getKey() {
            return this.key;
        }
    }

    public IndexAssistant(DatabaseAdapter dbAdapter) {
        Intrinsics3.m34267g(dbAdapter, "dbAdapter");
        this.dbAdapter = dbAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final void m26363a() {
        if (Intrinsics3.m34262b(this.dbAdapter.mo653k0(StatisticsTableInfo.f681c).m27612a(), Boolean.TRUE)) {
            DatabaseAdapter databaseAdapter = this.dbAdapter;
            String key = a.IdxAverageTime.getKey();
            StatisticsTable statisticsTable = StatisticsTable.TableName;
            databaseAdapter.mo639M0("CREATE INDEX IF NOT EXISTS " + key + " ON " + statisticsTable.getKey() + "(" + StatisticsTable.ColumnAverageTime.getKey() + ")");
            DatabaseAdapter databaseAdapter2 = this.dbAdapter;
            String key2 = a.IdxCompanyId.getKey();
            String key3 = statisticsTable.getKey();
            StatisticsTable statisticsTable2 = StatisticsTable.ColumnServerAddress;
            databaseAdapter2.mo639M0("CREATE INDEX IF NOT EXISTS " + key2 + " ON " + key3 + "(GET_COMPANY_ID(" + statisticsTable2.getKey() + "))");
            this.dbAdapter.mo639M0("CREATE INDEX IF NOT EXISTS " + a.IdxCompanyDomain.getKey() + " ON " + statisticsTable.getKey() + "(GET_COMPANY_DOMAIN(" + statisticsTable2.getKey() + "))");
            this.dbAdapter.mo639M0("CREATE INDEX IF NOT EXISTS " + a.IdxPackageName.getKey() + " ON " + statisticsTable.getKey() + "(" + StatisticsTable.ColumnPackageName.getKey() + ")");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26364b() {
        if (Intrinsics3.m34262b(this.dbAdapter.mo653k0(StatisticsTableInfo.f681c).m27612a(), Boolean.TRUE)) {
            this.dbAdapter.mo639M0("DROP INDEX IF EXISTS " + a.IdxCompanyId.getKey());
            this.dbAdapter.mo639M0("DROP INDEX IF EXISTS " + a.IdxAverageTime.getKey());
            this.dbAdapter.mo639M0("DROP INDEX IF EXISTS " + a.IdxCompanyDomain.getKey());
            this.dbAdapter.mo639M0("DROP INDEX IF EXISTS " + a.IdxPackageName.getKey());
        }
    }
}
