package kotlin;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import p129O2.JobId;
import p129O2.PeriodicJobManager;
import p181U0.SettingsManager;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p376m6.Unit;
import p386n6._ArraysJvm;
import p391o1.StorageKey2;
import p402p2.Bus;
import p431s1.Configurations;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D0.c, reason: use source file name */
/* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
/* JADX INFO: loaded from: classes.dex */
@p522kotlin.Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m19802d2 = {"LD0/c;", "LO2/c;", "LD0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/a;", "configurations", "Lp2/e;", "bus", "LU0/a;", "settingsManager", "LD0/a;", "jobFactory", "<init>", "(Landroid/content/Context;Ls1/a;Lp2/e;LU0/a;LD0/a;)V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "k", "(Lh3/b;)V", "f", "LU0/a;", "g", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicUpdatesManager extends PeriodicJobManager<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static final PeriodicUpdateJobId[] f591h = {PeriodicUpdateJobId.Filters, PeriodicUpdateJobId.DnsFilters, PeriodicUpdateJobId.Extension, PeriodicUpdateJobId.Safebrowsing};

    /* JADX INFO: renamed from: i */
    public static final PeriodicUpdateJobId[] f592i = {PeriodicUpdateJobId.ApplicationUpdate, PeriodicUpdateJobId.CrLiteDbUpdate};

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: D0.c$a */
    /* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
    @p522kotlin.Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, PeriodicUpdatesManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m744t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m744t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((PeriodicUpdatesManager) this.receiver).m743k(p9);
        }
    }

    /* JADX INFO: renamed from: D0.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m19802d2 = {"LD0/c$b;", "", "<init>", "()V", "", "LD0/b;", "AUTO_UPDATE_DEPENDENT_JOBS", "[LD0/b;", "a", "()[LD0/b;", "AUTO_UPDATE_INDEPENDENT_JOBS", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PeriodicUpdateJobId[] m745a() {
            return PeriodicUpdatesManager.f591h;
        }

        /* JADX INFO: renamed from: b */
        public final PeriodicUpdateJobId[] m746b() {
            return PeriodicUpdatesManager.f592i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicUpdatesManager(Context context, Configurations configurations, Bus bus, SettingsManager settingsManager, PeriodicUpdateJobFactory jobFactory) {
        super(context, configurations.getAppVersion(), jobFactory);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(jobFactory, "jobFactory");
        this.settingsManager = settingsManager;
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: k */
    public final void m743k(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        if (storageKey == StorageKey2.AutoUpdatePeriod) {
            PeriodicUpdateJobId[] periodicUpdateJobIdArr = this.settingsManager.mo6428B() ? (PeriodicUpdateJobId[]) _ArraysJvm.m22150t(f592i, f591h) : f592i;
            m4716c((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
            m4720g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
            return;
        }
        if (storageKey == StorageKey2.AutoUpdateEnabled) {
            if (this.settingsManager.mo6428B()) {
                PeriodicUpdateJobId[] periodicUpdateJobIdArr2 = f591h;
                m4720g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr2, periodicUpdateJobIdArr2.length));
                return;
            } else {
                PeriodicUpdateJobId[] periodicUpdateJobIdArr3 = f591h;
                m4716c((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr3, periodicUpdateJobIdArr3.length));
                return;
            }
        }
        if (storageKey == StorageKey2.BrowsingSecurityRecommendedUpdateTime) {
            if (this.settingsManager.mo6428B()) {
                PeriodicJobManager.INSTANCE.m4721a().debug("Next recommended update time for Browsing Security has been changed");
                PeriodicUpdateJobId periodicUpdateJobId = PeriodicUpdateJobId.Safebrowsing;
                m4716c(periodicUpdateJobId);
                m4720g(periodicUpdateJobId);
                return;
            }
            return;
        }
        if (storageKey == StorageKey2.CRLiteRecommendedUpdateTime) {
            PeriodicJobManager.INSTANCE.m4721a().debug("Next recommended update time for CRLite has been changed");
            PeriodicUpdateJobId periodicUpdateJobId2 = PeriodicUpdateJobId.CrLiteDbUpdate;
            m4716c(periodicUpdateJobId2);
            m4720g(periodicUpdateJobId2);
        }
    }
}
