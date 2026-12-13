package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p094J3.EventsManager;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.Threading;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.AboutAppSettingsCatalog;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;

/* JADX INFO: renamed from: I2.a, reason: use source file name */
/* JADX INFO: compiled from: AboutAppViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f¨\u0006\""}, m34209d2 = {"LI2/a;", "LI2/p;", "LD1/a;", "configurations", "Lo2/a;", "catalog", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(LD1/a;Lo2/a;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "Lo2/n;", "updated", "Le7/E;", "e", "(Lo2/n;)V", "c", "LD1/a;", "Lg5/l;", "LC5/b;", "LI2/a$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AboutAppViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: I2.a$a, reason: from toString */
    /* JADX INFO: compiled from: AboutAppViewModel.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0019"}, m34209d2 = {"LI2/a$a;", "", "", "Lo2/k;", "rows", "", "versionTitle", "appVersionToUpdate", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<CatalogRow> rows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String versionTitle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String appVersionToUpdate;

        public Configuration(List<CatalogRow> rows, String versionTitle, String appVersionToUpdate) {
            Intrinsics3.m34267g(rows, "rows");
            Intrinsics3.m34267g(versionTitle, "versionTitle");
            Intrinsics3.m34267g(appVersionToUpdate, "appVersionToUpdate");
            this.rows = rows;
            this.versionTitle = versionTitle;
            this.appVersionToUpdate = appVersionToUpdate;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAppVersionToUpdate() {
            return this.appVersionToUpdate;
        }

        /* JADX INFO: renamed from: b */
        public final List<CatalogRow> m5367b() {
            return this.rows;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getVersionTitle() {
            return this.versionTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.rows, configuration.rows) && Intrinsics3.m34262b(this.versionTitle, configuration.versionTitle) && Intrinsics3.m34262b(this.appVersionToUpdate, configuration.appVersionToUpdate);
        }

        public int hashCode() {
            return (((this.rows.hashCode() * 31) + this.versionTitle.hashCode()) * 31) + this.appVersionToUpdate.hashCode();
        }

        public String toString() {
            return "Configuration(rows=" + this.rows + ", versionTitle=" + this.versionTitle + ", appVersionToUpdate=" + this.appVersionToUpdate + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutAppViewModel(Configurations configurations, AboutAppSettingsCatalog catalog, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "about-app-view-model", catalog, threading);
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.configurations = configurations;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
        this.configurationHolder.m1367e(new Configuration(updated.m36040b(), this.configurations.getVersionTitle(), this.configurations.getAppVersionToUpdate()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5365g() {
        return this.configurationLiveData;
    }
}
