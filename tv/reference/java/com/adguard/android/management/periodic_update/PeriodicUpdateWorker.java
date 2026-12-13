package com.adguard.android.management.periodic_update;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.PeriodicUpdateJobFactory;
import kotlin.PeriodicUpdateJobId;
import kotlin.PeriodicUpdatesManager;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p075I2.ConnectivityManager;
import p084J2.DeviceScreenStateAssistant;
import p129O2.PeriodicJobFactory;
import p181U0.SettingsManager;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p456u6.EnumEntries;
import p492y2.DI;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicUpdateWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001b\u0010#\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u00100¨\u00064"}, m19802d2 = {"Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "LD0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LO2/b;", DateTokenConverter.CONVERTER_KEY, "()LO2/b;", "", "", "tags", "m", "(Ljava/util/Set;)LD0/b;", "Lm6/E;", "f", "()V", "", "b", "()Z", "id", "Landroidx/work/ListenableWorker$Result;", "l", "(LD0/b;)Landroidx/work/ListenableWorker$Result;", "LD0/c;", "k", "Lm6/g;", "()LD0/c;", "updatesManager", "LD0/a;", IntegerTokenConverter.CONVERTER_KEY, "()LD0/a;", "jobFactory", "LI2/e;", "g", "()LI2/e;", "connectivityManager", "LU0/a;", "n", "j", "()LU0/a;", "settingsManager", "LJ2/a;", "o", "h", "()LJ2/a;", "deviceScreenManager", "p", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicUpdateWorker extends PeriodicJobWorker<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f9343q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PeriodicUpdateWorker.class));

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 updatesManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 jobFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 connectivityManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 deviceScreenManager;

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3568b extends Lambda implements InterfaceC0107a<PeriodicUpdatesManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9349e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3568b(String str) {
            super(0);
            this.f9349e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D0.c, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final PeriodicUpdatesManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(PeriodicUpdatesManager.class), this.f9349e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3569c extends Lambda implements InterfaceC0107a<PeriodicUpdateJobFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3569c(String str) {
            super(0);
            this.f9350e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final PeriodicUpdateJobFactory invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(PeriodicUpdateJobFactory.class), this.f9350e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3570d extends Lambda implements InterfaceC0107a<ConnectivityManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9351e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3570d(String str) {
            super(0);
            this.f9351e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [I2.e, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ConnectivityManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ConnectivityManager.class), this.f9351e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3571e extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3571e(String str) {
            super(0);
            this.f9352e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9352e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3572f extends Lambda implements InterfaceC0107a<DeviceScreenStateAssistant> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3572f(String str) {
            super(0);
            this.f9353e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J2.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final DeviceScreenStateAssistant invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DeviceScreenStateAssistant.class), this.f9353e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicUpdateWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(workerParameters, "workerParameters");
        DI di = DI.f21784a;
        this.updatesManager = LazyJVM.m21605a(new C3568b(null));
        this.jobFactory = LazyJVM.m21605a(new C3569c(null));
        this.connectivityManager = LazyJVM.m21605a(new C3570d(null));
        this.settingsManager = LazyJVM.m21605a(new C3571e(null));
        this.deviceScreenManager = LazyJVM.m21605a(new C3572f(null));
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: b */
    public boolean mo10704b() {
        if (m10712j().mo6457o0() && m10709g().getConnectivityState().getNetworkType() != NetworkType.WiFi) {
            f9343q.info("Periodic updates are allowed only via Wi-Fi");
            return false;
        }
        if (m10710h().m2915c()) {
            return true;
        }
        f9343q.info("Periodic updates are allowed only when the device is idle");
        return false;
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: d */
    public PeriodicJobFactory<PeriodicUpdateJobId> mo10706d() {
        return m10711i();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: f */
    public void mo10708f() {
        Respawner respawner = Respawner.f6781a;
        Context applicationContext = getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        respawner.m8434g(ContextExtensions.m6944a(applicationContext));
    }

    /* JADX INFO: renamed from: g */
    public final ConnectivityManager m10709g() {
        return (ConnectivityManager) this.connectivityManager.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final DeviceScreenStateAssistant m10710h() {
        return (DeviceScreenStateAssistant) this.deviceScreenManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final PeriodicUpdateJobFactory m10711i() {
        return (PeriodicUpdateJobFactory) this.jobFactory.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final SettingsManager m10712j() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final PeriodicUpdatesManager m10713k() {
        return (PeriodicUpdatesManager) this.updatesManager.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ListenableWorker.Result mo10705c(PeriodicUpdateJobId id) {
        Intrinsics.m19859f(id, "id");
        f9343q.warn("Periodic job was not found and will be cancelled. Tags: " + getTags() + ", resolved id: " + id);
        m10713k().m4717d(getId());
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.m19858e(resultSuccess, "success(...)");
        return resultSuccess;
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public PeriodicUpdateJobId mo10707e(Set<String> tags) {
        Intrinsics.m19859f(tags, "tags");
        EnumEntries<PeriodicUpdateJobId> entries = PeriodicUpdateJobId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(entries, 10)), 16));
        for (PeriodicUpdateJobId periodicUpdateJobId : entries) {
            linkedHashMap.put(periodicUpdateJobId.getTag(), periodicUpdateJobId);
        }
        PeriodicUpdateJobId periodicUpdateJobId2 = null;
        if (!(!tags.isEmpty())) {
            tags = null;
        }
        if (tags != null) {
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                PeriodicUpdateJobId periodicUpdateJobId3 = (PeriodicUpdateJobId) linkedHashMap.get((String) it.next());
                if (periodicUpdateJobId3 != null) {
                    periodicUpdateJobId2 = periodicUpdateJobId3;
                    break;
                }
            }
            if (periodicUpdateJobId2 != null) {
                return periodicUpdateJobId2;
            }
        }
        return PeriodicUpdateJobId.Unknown;
    }
}
