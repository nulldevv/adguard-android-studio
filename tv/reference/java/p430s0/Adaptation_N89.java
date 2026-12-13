package p430s0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseInfo;
import p353k3.Row2;
import p353k3.RowIterator;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Sets2;
import p386n6._Collections;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p421r1.StatisticsTableInfo;
import p506z6.AutoCloseableJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N89.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\t\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Ls0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lq3/g;Landroid/content/Context;)V", "Lq3/b;", "a", "()Lq3/b;", "Lk3/a;", "dbAdapter", "f", "(Lk3/a;)Lq3/b;", "", "rowCountBefore", "g", "(ILk3/a;)I", "", "e", "(Lk3/a;)Z", "Ls0/a$b;", DateTokenConverter.CONVERTER_KEY, "(Lk3/a;)Ls0/a$b;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N89 extends Adaptation {

    /* JADX INFO: renamed from: e */
    public static final String f20152e = "base.db";

    /* JADX INFO: renamed from: f */
    public static final Logger2 f20153f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N89.class));

    /* JADX INFO: renamed from: g */
    public static final Set<String> f20154g = Sets2.m22034i("bytes_received", "bytes_sent", "bytes_saved", "blocked_ads", "blocked_threats", "blocked_trackers", "total_requests");

    /* JADX INFO: renamed from: s0.a$b */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Ls0/a$b;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Ls0/a$b$a;", "Ls0/a$b$b;", "Ls0/a$b$c;", "Ls0/a$b$d;", "Ls0/a$b$e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: s0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ls0/a$b$a;", "Ls0/a$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f20155a = new a();
        }

        /* JADX INFO: renamed from: s0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ls0/a$b$b;", "Ls0/a$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7874b implements b {

            /* JADX INFO: renamed from: a */
            public static final C7874b f20156a = new C7874b();
        }

        /* JADX INFO: renamed from: s0.a$b$c */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ls0/a$b$c;", "Ls0/a$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c implements b {

            /* JADX INFO: renamed from: a */
            public static final c f20157a = new c();
        }

        /* JADX INFO: renamed from: s0.a$b$d */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Ls0/a$b$d;", "Ls0/a$b;", "", "count", "<init>", "(I)V", "a", "I", "()I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int count;

            public d(int i9) {
                this.count = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCount() {
                return this.count;
            }
        }

        /* JADX INFO: renamed from: s0.a$b$e */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ls0/a$b$e;", "Ls0/a$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class e implements b {

            /* JADX INFO: renamed from: a */
            public static final e f20159a = new e();
        }
    }

    /* JADX INFO: renamed from: s0.a$c */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f20160e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return it + " < 0";
        }
    }

    /* JADX INFO: renamed from: s0.a$d */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f20161e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return it + " < 0";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N89(InterfaceC6946g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        f20153f.info("Applying adaptation N89: fixing negative values in statistics records");
        return m23856f(getAdapterFactory().mo21178c(new DatabaseInfo(getAdapterFactory().getFsAdapter().mo18832q().mo22546b("databases").mo22546b(f20152e))));
    }

    /* JADX INFO: renamed from: d */
    public final b m23854d(DatabaseAdapter dbAdapter) throws Exception {
        StatisticsTableInfo statisticsTableInfo = StatisticsTableInfo.f20041c;
        if (!Intrinsics.m19854a(dbAdapter.mo19234t(statisticsTableInfo).m15359a(), Boolean.TRUE)) {
            return b.e.f20159a;
        }
        RowIterator rowIteratorM15359a = dbAdapter.mo19230R(statisticsTableInfo, "SELECT COUNT(*) as count FROM statistics").m15359a();
        if (rowIteratorM15359a == null) {
            return b.a.f20155a;
        }
        try {
            Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
            Integer numMo19270b = row2Mo19273X != null ? row2Mo19273X.mo19270b("count") : null;
            b dVar = numMo19270b != null ? new b.d(numMo19270b.intValue()) : b.C7874b.f20156a;
            AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
            return dVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m23855e(DatabaseAdapter dbAdapter) throws Exception {
        Integer numMo19270b;
        try {
            RowIterator rowIteratorM15359a = dbAdapter.mo19230R(StatisticsTableInfo.f20041c, "SELECT EXISTS(SELECT 1 FROM statistics WHERE " + _Collections.m21932v0(f20154g, " OR ", null, null, 0, null, c.f20160e, 30, null) + ") as has_negatives").m15359a();
            boolean z9 = false;
            if (rowIteratorM15359a == null) {
                return false;
            }
            try {
                Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
                if (row2Mo19273X != null && (numMo19270b = row2Mo19273X.mo19270b("has_negatives")) != null && numMo19270b.intValue() == 1) {
                    z9 = true;
                }
                AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                return z9;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            f20153f.error("Error checking for negative values", e9);
            throw e9;
        }
    }

    /* JADX INFO: renamed from: f */
    public final AdaptationResult m23856f(DatabaseAdapter dbAdapter) throws Exception {
        AdaptationResult cVar;
        b bVarM23854d = m23854d(dbAdapter);
        if (!(bVarM23854d instanceof b.d)) {
            if (Intrinsics.m19854a(bVarM23854d, b.e.f20159a)) {
                f20153f.info("Statistics table does not exist, no cleanup needed");
                return AdaptationResult.a.f19660a;
            }
            if (Intrinsics.m19854a(bVarM23854d, b.a.f20155a)) {
                f20153f.warn("Couldn't properly get the row count in statistics table");
                return new AdaptationResult.c("Couldn't get row count from the table");
            }
            if (!Intrinsics.m19854a(bVarM23854d, b.c.f20157a) && !Intrinsics.m19854a(bVarM23854d, b.C7874b.f20156a)) {
                throw new NoWhenBranchMatchedException();
            }
            f20153f.error("Error checking statistics table: " + bVarM23854d);
            return new AdaptationResult.c("Error checking statistics database: " + bVarM23854d);
        }
        Logger2 logger2 = f20153f;
        b.d dVar = (b.d) bVarM23854d;
        logger2.info("Statistics table exists with " + dVar.getCount() + " records");
        int count = dVar.getCount();
        if (count == 0) {
            logger2.info("Statistics table is empty, no cleanup needed");
            return AdaptationResult.a.f19660a;
        }
        if (count < 0) {
            logger2.warn("Statistic table row count is negative. Not proceeding with cleanup");
            return new AdaptationResult.c("Statistic table row count is negative: " + count);
        }
        try {
            int iM23857g = m23857g(count, dbAdapter);
            if (iM23857g >= 0) {
                logger2.info("Successfully cleaned up " + iM23857g + " records with negative values");
                cVar = AdaptationResult.a.f19660a;
            } else {
                logger2.warn("Cleanup process completed but couldn't get number of cleaned records");
                cVar = new AdaptationResult.c("Cleanup completed with unknown result");
            }
            return cVar;
        } catch (Exception e9) {
            f20153f.error("Failed to clean up records with negative values", e9);
            return new AdaptationResult.c("Exception during cleanup: " + e9.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m23857g(int rowCountBefore, DatabaseAdapter dbAdapter) throws Exception {
        if (!m23855e(dbAdapter)) {
            f20153f.info("No records with negative values found, skipping cleanup");
            return 0;
        }
        Logger2 logger2 = f20153f;
        logger2.info("Starting cleanup for records with negative values. Total records: " + rowCountBefore);
        String strM21932v0 = _Collections.m21932v0(f20154g, " OR ", null, null, 0, null, d.f20161e, 30, null);
        if (!dbAdapter.mo19229K0(StatisticsTableInfo.f20041c, "DELETE FROM statistics WHERE " + strM21932v0)) {
            logger2.warn("Failed to remove records with negative values, attempting to recover");
            return -1;
        }
        b bVarM23854d = m23854d(dbAdapter);
        if (bVarM23854d instanceof b.d) {
            int count = ((b.d) bVarM23854d).getCount();
            int i9 = rowCountBefore - count;
            logger2.info("Successfully removed " + i9 + " records with negative values. Remaining records: " + count);
            return i9;
        }
        if (!Intrinsics.m19854a(bVarM23854d, b.C7874b.f20156a) && !Intrinsics.m19854a(bVarM23854d, b.c.f20157a) && !Intrinsics.m19854a(bVarM23854d, b.e.f20159a) && !Intrinsics.m19854a(bVarM23854d, b.a.f20155a)) {
            throw new NoWhenBranchMatchedException();
        }
        logger2.warn("Couldn't properly get the row count in statistics table. Reason: " + bVarM23854d);
        return -1;
    }
}
