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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p054F3.ConnectivityManager;
import p063G2.ContextExtensions;
import p064G3.DeviceScreenStateAssistant;
import p114L3.PeriodicJobFactory;
import p224W3.Respawner;
import p262a1.SettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p411m7.EnumEntries;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p552z7._Ranges;
import p556J0.PeriodicUpdateJobFactory;
import p556J0.PeriodicUpdateJobId;
import p556J0.PeriodicUpdatesManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicUpdateWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001b\u0010#\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u00100¨\u00064"}, m34209d2 = {"Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "LJ0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LL3/b;", DateTokenConverter.CONVERTER_KEY, "()LL3/b;", "", "", "tags", "m", "(Ljava/util/Set;)LJ0/b;", "Le7/E;", "f", "()V", "", "b", "()Z", "id", "Landroidx/work/ListenableWorker$Result;", "l", "(LJ0/b;)Landroidx/work/ListenableWorker$Result;", "LJ0/c;", "k", "Le7/g;", "()LJ0/c;", "updatesManager", "LJ0/a;", IntegerTokenConverter.CONVERTER_KEY, "()LJ0/a;", "jobFactory", "LF3/e;", "g", "()LF3/e;", "connectivityManager", "La1/a;", "n", "j", "()La1/a;", "settingsManager", "LG3/a;", "o", "h", "()LG3/a;", "deviceScreenManager", "p", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicUpdateWorker extends PeriodicJobWorker<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f15701q = LoggerFactory.f756a.m1215b(Reflection.m34216b(PeriodicUpdateWorker.class));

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
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4382b extends Lambda implements InterfaceC10177a<PeriodicUpdatesManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15707e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4382b(String str) {
            super(0);
            this.f15707e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PeriodicUpdatesManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PeriodicUpdatesManager.class), this.f15707e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4383c extends Lambda implements InterfaceC10177a<PeriodicUpdateJobFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15708e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4383c(String str) {
            super(0);
            this.f15708e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J0.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PeriodicUpdateJobFactory invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PeriodicUpdateJobFactory.class), this.f15708e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4384d extends Lambda implements InterfaceC10177a<ConnectivityManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15709e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4384d(String str) {
            super(0);
            this.f15709e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F3.e, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ConnectivityManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ConnectivityManager.class), this.f15709e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4385e extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15710e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4385e(String str) {
            super(0);
            this.f15710e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f15710e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.periodic_update.PeriodicUpdateWorker$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4386f extends Lambda implements InterfaceC10177a<DeviceScreenStateAssistant> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15711e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4386f(String str) {
            super(0);
            this.f15711e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G3.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final DeviceScreenStateAssistant invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DeviceScreenStateAssistant.class), this.f15711e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicUpdateWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(workerParameters, "workerParameters");
        DI di = DI.f41138a;
        this.updatesManager = LazyJVM.m27662b(new C4382b(null));
        this.jobFactory = LazyJVM.m27662b(new C4383c(null));
        this.connectivityManager = LazyJVM.m27662b(new C4384d(null));
        this.settingsManager = LazyJVM.m27662b(new C4385e(null));
        this.deviceScreenManager = LazyJVM.m27662b(new C4386f(null));
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: b */
    public boolean mo16814b() {
        if (m16822j().mo14295s3() && m16819g().getConnectivityState().getNetworkType() != NetworkType.WiFi) {
            f15701q.info("Periodic updates are allowed only via Wi-Fi");
            return false;
        }
        if (m16820h().m3756c()) {
            return true;
        }
        f15701q.info("Periodic updates are allowed only when the device is idle");
        return false;
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: d */
    public PeriodicJobFactory<PeriodicUpdateJobId> mo16816d() {
        return m16821i();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: f */
    public void mo16818f() {
        Respawner respawner = Respawner.f11701a;
        Context applicationContext = getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        respawner.m12970g(ContextExtensions.m3748a(applicationContext));
    }

    /* JADX INFO: renamed from: g */
    public final ConnectivityManager m16819g() {
        return (ConnectivityManager) this.connectivityManager.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final DeviceScreenStateAssistant m16820h() {
        return (DeviceScreenStateAssistant) this.deviceScreenManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final PeriodicUpdateJobFactory m16821i() {
        return (PeriodicUpdateJobFactory) this.jobFactory.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final SettingsManager m16822j() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final PeriodicUpdatesManager m16823k() {
        return (PeriodicUpdatesManager) this.updatesManager.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ListenableWorker.Result mo16815c(PeriodicUpdateJobId id) {
        Intrinsics3.m34267g(id, "id");
        f15701q.warn("Periodic job was not found and will be cancelled. Tags: " + getTags() + ", resolved id: " + id);
        m16823k().m7686d(getId());
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics3.m34266f(resultSuccess, "success(...)");
        return resultSuccess;
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public PeriodicUpdateJobId mo16817e(Set<String> tags) {
        Intrinsics3.m34267g(tags, "tags");
        EnumEntries<PeriodicUpdateJobId> entries = PeriodicUpdateJobId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(entries, 10)), 16));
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
