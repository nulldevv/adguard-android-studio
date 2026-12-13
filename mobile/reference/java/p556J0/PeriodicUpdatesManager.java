package p556J0;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import p032D1.Configurations;
import p114L3.JobId;
import p114L3.PeriodicJobManager;
import p262a1.SettingsManager;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.Unit;
import p334f7._ArraysJvm;
import p407m3.Bus;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J0.c, reason: use source file name */
/* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m34209d2 = {"LJ0/c;", "LL3/c;", "LJ0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/a;", "configurations", "Lm3/e;", "bus", "La1/a;", "settingsManager", "LJ0/a;", "jobFactory", "<init>", "(Landroid/content/Context;LD1/a;Lm3/e;La1/a;LJ0/a;)V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "k", "(Le4/b;)V", "f", "La1/a;", "g", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicUpdatesManager extends PeriodicJobManager<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static final PeriodicUpdateJobId[] f5702h = {PeriodicUpdateJobId.Filters, PeriodicUpdateJobId.DnsFilters, PeriodicUpdateJobId.Extension, PeriodicUpdateJobId.Safebrowsing};

    /* JADX INFO: renamed from: i */
    public static final PeriodicUpdateJobId[] f5703i = {PeriodicUpdateJobId.ApplicationUpdate, PeriodicUpdateJobId.CrLiteDbUpdate};

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: J0.c$a */
    /* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, PeriodicUpdatesManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6720b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((PeriodicUpdatesManager) this.receiver).m6719k(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m6720b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J0.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PeriodicUpdatesManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m34209d2 = {"LJ0/c$b;", "", "<init>", "()V", "", "LJ0/b;", "AUTO_UPDATE_DEPENDENT_JOBS", "[LJ0/b;", "a", "()[LJ0/b;", "AUTO_UPDATE_INDEPENDENT_JOBS", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PeriodicUpdateJobId[] m6721a() {
            return PeriodicUpdatesManager.f5702h;
        }

        /* JADX INFO: renamed from: b */
        public final PeriodicUpdateJobId[] m6722b() {
            return PeriodicUpdatesManager.f5703i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicUpdatesManager(Context context, Configurations configurations, Bus bus, SettingsManager settingsManager, PeriodicUpdateJobFactory jobFactory) {
        super(context, configurations.getAppVersion(), jobFactory);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(jobFactory, "jobFactory");
        this.settingsManager = settingsManager;
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: k */
    public final void m6719k(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        if (storageKey == StorageKey2.AutoUpdatePeriod) {
            PeriodicUpdateJobId[] periodicUpdateJobIdArr = this.settingsManager.mo14268c1() ? (PeriodicUpdateJobId[]) _ArraysJvm.m28444t(f5703i, f5702h) : f5703i;
            m7685c((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
            m7689g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr, periodicUpdateJobIdArr.length));
            return;
        }
        if (storageKey == StorageKey2.AutoUpdateEnabled) {
            if (this.settingsManager.mo14268c1()) {
                PeriodicUpdateJobId[] periodicUpdateJobIdArr2 = f5702h;
                m7689g((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr2, periodicUpdateJobIdArr2.length));
                return;
            } else {
                PeriodicUpdateJobId[] periodicUpdateJobIdArr3 = f5702h;
                m7685c((JobId[]) Arrays.copyOf(periodicUpdateJobIdArr3, periodicUpdateJobIdArr3.length));
                return;
            }
        }
        if (storageKey == StorageKey2.BrowsingSecurityRecommendedUpdateTime) {
            if (this.settingsManager.mo14268c1()) {
                PeriodicJobManager.INSTANCE.m7690a().debug("Next recommended update time for Browsing Security has been changed");
                PeriodicUpdateJobId periodicUpdateJobId = PeriodicUpdateJobId.Safebrowsing;
                m7685c(periodicUpdateJobId);
                m7689g(periodicUpdateJobId);
                return;
            }
            return;
        }
        if (storageKey == StorageKey2.CRLiteRecommendedUpdateTime) {
            PeriodicJobManager.INSTANCE.m7690a().debug("Next recommended update time for CRLite has been changed");
            PeriodicUpdateJobId periodicUpdateJobId2 = PeriodicUpdateJobId.CrLiteDbUpdate;
            m7685c(periodicUpdateJobId2);
            m7689g(periodicUpdateJobId2);
        }
    }
}
