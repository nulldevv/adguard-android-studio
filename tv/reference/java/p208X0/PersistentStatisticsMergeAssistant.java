package p208X0;

import ch.qos.logback.core.joran.action.Action;
import p197V7.Indent;
import p353k3.DatabaseAdapter;
import p386n6.Collections5;
import p421r1.StatisticsTable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X0.h, reason: use source file name */
/* JADX INFO: compiled from: PersistentStatisticsMergeAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0002\t\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m19802d2 = {"LX0/h;", "", "Lk3/a;", "dbAdapter", "<init>", "(Lk3/a;)V", "", "minTime", "Lm6/E;", "a", "(J)V", "Lk3/a;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PersistentStatisticsMergeAssistant {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f6186c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PersistentStatisticsMergeAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    /* JADX INFO: renamed from: X0.h$b */
    /* JADX INFO: compiled from: PersistentStatisticsMergeAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LX0/h$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "MergedTable", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        MergedTable("statistics_merged");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        private final String key;

        b(String str) {
            this.key = str;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public String getKey() {
            return this.key;
        }
    }

    public PersistentStatisticsMergeAssistant(DatabaseAdapter dbAdapter) {
        Intrinsics.m19859f(dbAdapter, "dbAdapter");
        this.dbAdapter = dbAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final void m7458a(long minTime) {
        Logger2 logger2 = f6186c;
        logger2.info("Starting single-pass statistics merge");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            b bVar = b.MergedTable;
            String key = bVar.getKey();
            StatisticsTable statisticsTable = StatisticsTable.ColumnPackageName;
            String key2 = statisticsTable.getKey();
            StatisticsTable statisticsTable2 = StatisticsTable.ColumnNetworkType;
            String key3 = statisticsTable2.getKey();
            StatisticsTable statisticsTable3 = StatisticsTable.ColumnBytesSent;
            String key4 = statisticsTable3.getKey();
            StatisticsTable statisticsTable4 = StatisticsTable.ColumnBytesReceived;
            String key5 = statisticsTable4.getKey();
            StatisticsTable statisticsTable5 = StatisticsTable.ColumnBytesSaved;
            String key6 = statisticsTable5.getKey();
            StatisticsTable statisticsTable6 = StatisticsTable.ColumnBlockedAds;
            String key7 = statisticsTable6.getKey();
            StatisticsTable statisticsTable7 = StatisticsTable.ColumnBlockedThreats;
            String key8 = statisticsTable7.getKey();
            StatisticsTable statisticsTable8 = StatisticsTable.ColumnBlockedTrackers;
            String key9 = statisticsTable8.getKey();
            StatisticsTable statisticsTable9 = StatisticsTable.ColumnTotalRequests;
            String key10 = statisticsTable9.getKey();
            StatisticsTable statisticsTable10 = StatisticsTable.ColumnAverageTime;
            String key11 = statisticsTable10.getKey();
            StatisticsTable statisticsTable11 = StatisticsTable.ColumnServerAddress;
            String strM7111g = Indent.m7111g("\n                   CREATE TABLE " + key + " (\n                       " + key2 + "        TEXT NOT NULL,\n                       " + key3 + "        INTEGER NOT NULL,\n                       " + key4 + "          INTEGER NOT NULL,\n                       " + key5 + "      INTEGER NOT NULL,\n                       " + key6 + "         INTEGER NOT NULL,\n                       " + key7 + "         INTEGER NOT NULL,\n                       " + key8 + "     INTEGER NOT NULL,\n                       " + key9 + "    INTEGER NOT NULL,\n                       " + key10 + "      INTEGER NOT NULL,\n                       " + key11 + "        INTEGER NOT NULL,\n                       " + statisticsTable11.getKey() + "      TEXT,\n                       " + StatisticsTable.ColumnUid.getKey() + "                INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL\n                   )\n               ");
            String key12 = bVar.getKey();
            String key13 = statisticsTable.getKey();
            String key14 = statisticsTable2.getKey();
            String key15 = statisticsTable3.getKey();
            String key16 = statisticsTable4.getKey();
            String key17 = statisticsTable5.getKey();
            String key18 = statisticsTable6.getKey();
            String key19 = statisticsTable7.getKey();
            String key20 = statisticsTable8.getKey();
            String key21 = statisticsTable9.getKey();
            String key22 = statisticsTable10.getKey();
            String key23 = statisticsTable11.getKey();
            String key24 = statisticsTable.getKey();
            String key25 = statisticsTable2.getKey();
            String key26 = statisticsTable3.getKey();
            String key27 = statisticsTable4.getKey();
            String key28 = statisticsTable5.getKey();
            String key29 = statisticsTable6.getKey();
            String key30 = statisticsTable7.getKey();
            String key31 = statisticsTable8.getKey();
            String key32 = statisticsTable9.getKey();
            String key33 = statisticsTable10.getKey();
            String key34 = statisticsTable11.getKey();
            StatisticsTable statisticsTable12 = StatisticsTable.TableName;
            String strM7111g2 = Indent.m7111g("\n                   INSERT INTO " + key12 + " (\n                       " + key13 + ",\n                       " + key14 + ",\n                       " + key15 + ",\n                       " + key16 + ",\n                       " + key17 + ",\n                       " + key18 + ",\n                       " + key19 + ",\n                       " + key20 + ",\n                       " + key21 + ",\n                       " + key22 + ",\n                       " + key23 + "\n                   )\n                   SELECT\n                       " + key24 + ",\n                       " + key25 + ",\n                       MAX(0, SUM(" + key26 + ")),\n                       MAX(0, SUM(" + key27 + ")),\n                       MAX(0, SUM(" + key28 + ")),\n                       MAX(0, SUM(" + key29 + ")),\n                       MAX(0, SUM(" + key30 + ")),\n                       MAX(0, SUM(" + key31 + ")),\n                       MAX(0, SUM(" + key32 + ")),\n                       TRUNCATE_TIME(" + key33 + ", " + jCurrentTimeMillis + "),\n                       " + key34 + "\n                   FROM " + statisticsTable12.getKey() + "\n                   WHERE " + statisticsTable10.getKey() + " >= " + minTime + "\n                   GROUP BY \n                       " + statisticsTable.getKey() + ",\n                       " + statisticsTable11.getKey() + ",\n                       " + statisticsTable2.getKey() + ",\n                       TRUNCATE_TIME(" + statisticsTable10.getKey() + ", " + jCurrentTimeMillis + ")\n               ");
            String key35 = statisticsTable12.getKey();
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE IF EXISTS ");
            sb.append(key35);
            try {
                this.dbAdapter.mo19235y0(Collections5.m22328p(strM7111g, strM7111g2, sb.toString(), "ALTER TABLE " + bVar.getKey() + " RENAME TO " + statisticsTable12.getKey()));
                logger2.info("Merge transaction succeeded");
            } catch (Throwable th) {
                th = th;
                f6186c.error("Failed merge", th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        f6186c.info("Merge done. New stats count");
    }
}
