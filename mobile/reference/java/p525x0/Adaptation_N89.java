package p525x0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTableInfo;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Sets2;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p353h4.Row2;
import p353h4.RowIterator;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p466r7.AutoCloseableJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N89.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\t\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lx0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ln4/g;Landroid/content/Context;)V", "Ln4/b;", "a", "()Ln4/b;", "Lh4/a;", "dbAdapter", "f", "(Lh4/a;)Ln4/b;", "", "rowCountBefore", "g", "(ILh4/a;)I", "", "e", "(Lh4/a;)Z", "Lx0/a$b;", DateTokenConverter.CONVERTER_KEY, "(Lh4/a;)Lx0/a$b;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N89 extends Adaptation {

    /* JADX INFO: renamed from: e */
    public static final String f41697e = "base.db";

    /* JADX INFO: renamed from: f */
    public static final Logger2 f41698f = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N89.class));

    /* JADX INFO: renamed from: g */
    public static final Set<String> f41699g = Sets2.m28326i("bytes_received", "bytes_sent", "bytes_saved", "blocked_ads", "blocked_threats", "blocked_trackers", "total_requests");

    /* JADX INFO: renamed from: x0.a$b */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"Lx0/a$b;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lx0/a$b$a;", "Lx0/a$b$b;", "Lx0/a$b$c;", "Lx0/a$b$d;", "Lx0/a$b$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: x0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lx0/a$b$a;", "Lx0/a$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f41700a = new a();
        }

        /* JADX INFO: renamed from: x0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lx0/a$b$b;", "Lx0/a$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11737b implements b {

            /* JADX INFO: renamed from: a */
            public static final C11737b f41701a = new C11737b();
        }

        /* JADX INFO: renamed from: x0.a$b$c */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lx0/a$b$c;", "Lx0/a$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements b {

            /* JADX INFO: renamed from: a */
            public static final c f41702a = new c();
        }

        /* JADX INFO: renamed from: x0.a$b$d */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lx0/a$b$d;", "Lx0/a$b;", "", "count", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int count;

            public d(int i10) {
                this.count = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCount() {
                return this.count;
            }
        }

        /* JADX INFO: renamed from: x0.a$b$e */
        /* JADX INFO: compiled from: Adaptation_N89.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lx0/a$b$e;", "Lx0/a$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e implements b {

            /* JADX INFO: renamed from: a */
            public static final e f41704a = new e();
        }
    }

    /* JADX INFO: renamed from: x0.a$c */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f41705e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return it + " < 0";
        }
    }

    /* JADX INFO: renamed from: x0.a$d */
    /* JADX INFO: compiled from: Adaptation_N89.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f41706e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return it + " < 0";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N89(InterfaceC9676g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        f41698f.info("Applying adaptation N89: fixing negative values in statistics records");
        return m39754f(getAdapterFactory().mo9076a(new DatabaseInfo(getAdapterFactory().getFsAdapter().getVirtualRootDir().mo34367b("databases").mo34367b(f41697e))));
    }

    /* JADX INFO: renamed from: d */
    public final b m39752d(DatabaseAdapter dbAdapter) throws Exception {
        StatisticsTableInfo statisticsTableInfo = StatisticsTableInfo.f681c;
        if (!Intrinsics3.m34262b(dbAdapter.mo653k0(statisticsTableInfo).m27612a(), Boolean.TRUE)) {
            return b.e.f41704a;
        }
        RowIterator rowIteratorM27612a = dbAdapter.mo635A(statisticsTableInfo, "SELECT COUNT(*) as count FROM statistics").m27612a();
        if (rowIteratorM27612a == null) {
            return b.a.f41700a;
        }
        try {
            Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
            Integer numMo29550b = row2Mo29553V != null ? row2Mo29553V.mo29550b("count") : null;
            b dVar = numMo29550b != null ? new b.d(numMo29550b.intValue()) : b.C11737b.f41701a;
            AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
            return dVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m39753e(DatabaseAdapter dbAdapter) throws Exception {
        Integer numMo29550b;
        try {
            RowIterator rowIteratorM27612a = dbAdapter.mo635A(StatisticsTableInfo.f681c, "SELECT EXISTS(SELECT 1 FROM statistics WHERE " + _Collections.m28223u0(f41699g, " OR ", null, null, 0, null, c.f41705e, 30, null) + ") as has_negatives").m27612a();
            boolean z9 = false;
            if (rowIteratorM27612a == null) {
                return false;
            }
            try {
                Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
                if (row2Mo29553V != null && (numMo29550b = row2Mo29553V.mo29550b("has_negatives")) != null && numMo29550b.intValue() == 1) {
                    z9 = true;
                }
                AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                return z9;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f41698f.error("Error checking for negative values", e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: f */
    public final AdaptationResult m39754f(DatabaseAdapter dbAdapter) throws Exception {
        AdaptationResult cVar;
        b bVarM39752d = m39752d(dbAdapter);
        if (!(bVarM39752d instanceof b.d)) {
            if (Intrinsics3.m34262b(bVarM39752d, b.e.f41704a)) {
                f41698f.info("Statistics table does not exist, no cleanup needed");
                return AdaptationResult.a.f37562a;
            }
            if (Intrinsics3.m34262b(bVarM39752d, b.a.f41700a)) {
                f41698f.warn("Couldn't properly get the row count in statistics table");
                return new AdaptationResult.c("Couldn't get row count from the table");
            }
            if (!Intrinsics3.m34262b(bVarM39752d, b.c.f41702a) && !Intrinsics3.m34262b(bVarM39752d, b.C11737b.f41701a)) {
                throw new NoWhenBranchMatchedException();
            }
            f41698f.error("Error checking statistics table: " + bVarM39752d);
            return new AdaptationResult.c("Error checking statistics database: " + bVarM39752d);
        }
        Logger2 logger2 = f41698f;
        b.d dVar = (b.d) bVarM39752d;
        logger2.info("Statistics table exists with " + dVar.getCount() + " records");
        int count = dVar.getCount();
        if (count == 0) {
            logger2.info("Statistics table is empty, no cleanup needed");
            return AdaptationResult.a.f37562a;
        }
        if (count < 0) {
            logger2.warn("Statistic table row count is negative. Not proceeding with cleanup");
            return new AdaptationResult.c("Statistic table row count is negative: " + count);
        }
        try {
            int iM39755g = m39755g(count, dbAdapter);
            if (iM39755g >= 0) {
                logger2.info("Successfully cleaned up " + iM39755g + " records with negative values");
                cVar = AdaptationResult.a.f37562a;
            } else {
                logger2.warn("Cleanup process completed but couldn't get number of cleaned records");
                cVar = new AdaptationResult.c("Cleanup completed with unknown result");
            }
            return cVar;
        } catch (Exception e10) {
            f41698f.error("Failed to clean up records with negative values", e10);
            return new AdaptationResult.c("Exception during cleanup: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m39755g(int rowCountBefore, DatabaseAdapter dbAdapter) throws Exception {
        if (!m39753e(dbAdapter)) {
            f41698f.info("No records with negative values found, skipping cleanup");
            return 0;
        }
        Logger2 logger2 = f41698f;
        logger2.info("Starting cleanup for records with negative values. Total records: " + rowCountBefore);
        String strM28223u0 = _Collections.m28223u0(f41699g, " OR ", null, null, 0, null, d.f41706e, 30, null);
        if (!dbAdapter.mo657u0(StatisticsTableInfo.f681c, "DELETE FROM statistics WHERE " + strM28223u0)) {
            logger2.warn("Failed to remove records with negative values, attempting to recover");
            return -1;
        }
        b bVarM39752d = m39752d(dbAdapter);
        if (bVarM39752d instanceof b.d) {
            int count = ((b.d) bVarM39752d).getCount();
            int i10 = rowCountBefore - count;
            logger2.info("Successfully removed " + i10 + " records with negative values. Remaining records: " + count);
            return i10;
        }
        if (!Intrinsics3.m34262b(bVarM39752d, b.C11737b.f41701a) && !Intrinsics3.m34262b(bVarM39752d, b.c.f41702a) && !Intrinsics3.m34262b(bVarM39752d, b.e.f41704a) && !Intrinsics3.m34262b(bVarM39752d, b.a.f41700a)) {
            throw new NoWhenBranchMatchedException();
        }
        logger2.warn("Couldn't properly get the row count in statistics table. Reason: " + bVarM39752d);
        return -1;
    }
}
