package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p262a1.SettingsManager;
import p323e7.Unit;
import p334f7._Sets;
import p343g5.RealTimeLiveData;
import p372j1.UiSettingsManager;
import p407m3.Bus;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;
import p570o2.UpdatesSettingsCatalog;

/* JADX INFO: renamed from: I2.q, reason: use source file name */
/* JADX INFO: compiled from: ConfigureUpdatesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u000212BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR#\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010+\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010/¨\u00063"}, m34209d2 = {"LI2/q;", "LI2/p;", "Lj1/c;", "uiSettingsManager", "La1/a;", "settingsManager", "Lo/a;", "androidPermissionManager", "Lo2/O0;", "catalog", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(Lj1/c;La1/a;Lo/a;Lo2/O0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "Lo2/n;", "updated", "e", "(Lo2/n;)V", "c", "Lj1/c;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "Lo/a;", "Lg5/l;", "LC5/b;", "LI2/q$b;", "f", "Lg5/l;", "h", "()Lg5/l;", "configureUpdatesLiveData", "", "g", "Z", "isFixAutoUpdatesSnackShown", "()Z", "j", "(Z)V", "LC5/b;", "configurationHolder", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConfigureUpdatesViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configureUpdatesLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isFixAutoUpdatesSnackShown;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: I2.q$b */
    /* JADX INFO: compiled from: ConfigureUpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\f\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LI2/q$b;", "", "", "Lo2/k;", "rows", "", "isNeedShowFixAutoUpdatesSnack", "isNeedShowDisableShowFixAutoUpdatesSnack", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;ZZLX4/a;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "c", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<CatalogRow> rows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean isNeedShowFixAutoUpdatesSnack;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean isNeedShowDisableShowFixAutoUpdatesSnack;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        public b(List<CatalogRow> rows, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(rows, "rows");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.rows = rows;
            this.isNeedShowFixAutoUpdatesSnack = z9;
            this.isNeedShowDisableShowFixAutoUpdatesSnack = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b */
        public final List<CatalogRow> m6024b() {
            return this.rows;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsNeedShowDisableShowFixAutoUpdatesSnack() {
            return this.isNeedShowDisableShowFixAutoUpdatesSnack;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsNeedShowFixAutoUpdatesSnack() {
            return this.isNeedShowFixAutoUpdatesSnack;
        }
    }

    /* JADX INFO: renamed from: I2.q$c */
    /* JADX INFO: compiled from: ConfigureUpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UiSettingsManager uiSettingsManager = ConfigureUpdatesViewModel.this.uiSettingsManager;
            uiSettingsManager.mo33012q1(_Sets.m28330m(uiSettingsManager.mo32985X2(), "snack about updating filters"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigureUpdatesViewModel(UiSettingsManager uiSettingsManager, SettingsManager settingsManager, AndroidPermissionManager androidPermissionManager, UpdatesSettingsCatalog catalog, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "configure-updates-view-model", catalog, threading);
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.settingsManager = settingsManager;
        this.androidPermissionManager = androidPermissionManager;
        this.configureUpdatesLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
        boolean z9 = false;
        boolean z10 = this.androidPermissionManager.mo35461a() && this.androidPermissionManager.mo35462b();
        boolean z11 = !this.uiSettingsManager.mo32985X2().contains("snack about updating filters");
        boolean zMo14268c1 = this.settingsManager.mo14268c1();
        OptionalHolder<b> optionalHolder = this.configurationHolder;
        List<CatalogRow> listM36040b = updated.m36040b();
        boolean z12 = this.isFixAutoUpdatesSnackShown;
        boolean z13 = (z12 || z10 || !z11) ? false : true;
        if (z12 && !z10 && z11) {
            z9 = true;
        }
        optionalHolder.m1367e(new b(listM36040b, z13, z9, ViewColorStrategyExtensions.m13529j(zMo14268c1)));
        this.configureUpdatesLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<b>> m6020h() {
        return this.configureUpdatesLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m6021i() {
        getSupply().getSingleThread().mo34931d(new c());
    }

    /* JADX INFO: renamed from: j */
    public final void m6022j(boolean z9) {
        this.isFixAutoUpdatesSnackShown = z9;
    }
}
