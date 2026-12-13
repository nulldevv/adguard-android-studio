package p173R2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p139N8.StringsJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p367i7.Comparisons;
import p407m3.Bus;
import p407m3.Threading;
import p450q2.SearchableSetting;
import p450q2.SettingsSearchOverlay;
import p450q2.SettingsTextResolver;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p554I2.CatalogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;
import p570o2.SettingCategory;
import p570o2.SettingDescriptor;
import p570o2.SettingKey;
import p570o2.SettingRoute;
import p570o2.SettingRoutes;
import p570o2.SettingText;
import p570o2.SettingsCatalogRegistry;

/* JADX INFO: renamed from: R2.c, reason: use source file name */
/* JADX INFO: compiled from: SettingsSearchViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002?&B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0 *\b\u0012\u0004\u0012\u00020\u001d0 H\u0002¢\u0006\u0004\b%\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*8\u0006¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R0\u00109\u001a\u001e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001d04j\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001d`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, m34209d2 = {"LR2/c;", "LI2/p;", "Lq2/e;", "textResolver", "Lq2/d;", "overlay", "Lo2/I0;", "registry", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(Lq2/e;Lq2/d;Lo2/I0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "", "query", "Le7/E;", "n", "(Ljava/lang/String;)V", "Lo2/n;", "updated", "e", "(Lo2/n;)V", "Lo2/k;", "row", "Lq2/c;", "o", "(Lo2/k;)Lq2/c;", "", "allSettings", "LR2/c$c;", "l", "(Ljava/util/List;)Ljava/util/List;", "p", "c", "Lq2/e;", DateTokenConverter.CONVERTER_KEY, "Lq2/d;", "Lg5/l;", "LC5/b;", "LR2/c$b;", "Lg5/l;", "m", "()Lg5/l;", "configurationLiveData", "f", "LC5/b;", "configurationHolder", "Ljava/util/LinkedHashMap;", "Lo2/A0;", "Lkotlin/collections/LinkedHashMap;", "g", "Ljava/util/LinkedHashMap;", "settings", "h", "Ljava/util/List;", "lastEmitted", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsSearchViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsTextResolver textResolver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsSearchOverlay overlay;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final LinkedHashMap<SettingKey, SearchableSetting> settings;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<SearchableSetting> lastEmitted;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String query;

    /* JADX INFO: renamed from: R2.c$a */
    /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Lo2/k;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends CatalogRow>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingsCatalogRegistry f8768e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CatalogStore f8769i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingsCatalogRegistry settingsCatalogRegistry, CatalogStore catalogStore) {
            super(0);
            this.f8768e = settingsCatalogRegistry;
            this.f8769i = catalogStore;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends CatalogRow> invoke() {
            return this.f8768e.m35565b(this.f8769i);
        }
    }

    /* JADX INFO: renamed from: R2.c$b, reason: from toString */
    /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LR2/c$b;", "", "", "LR2/c$c;", "entries", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<c> entries;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(List<? extends c> entries) {
            Intrinsics3.m34267g(entries, "entries");
            this.entries = entries;
        }

        /* JADX INFO: renamed from: a */
        public final List<c> m10288a() {
            return this.entries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Configuration) && Intrinsics3.m34262b(this.entries, ((Configuration) other).entries);
        }

        public int hashCode() {
            return this.entries.hashCode();
        }

        public String toString() {
            return "Configuration(entries=" + this.entries + ")";
        }
    }

    /* JADX INFO: renamed from: R2.c$c */
    /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LR2/c$c;", "", "a", "b", "LR2/c$c$a;", "LR2/c$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: R2.c$c$a, reason: from toString */
        /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m34209d2 = {"LR2/c$c$a;", "LR2/c$c;", "", "id", "title", "summary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Category implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String title;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final String summary;

            public Category(String id, String title, String str) {
                Intrinsics3.m34267g(id, "id");
                Intrinsics3.m34267g(title, "title");
                this.id = id;
                this.title = title;
                this.summary = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getSummary() {
                return this.summary;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Category)) {
                    return false;
                }
                Category category = (Category) other;
                return Intrinsics3.m34262b(this.id, category.id) && Intrinsics3.m34262b(this.title, category.title) && Intrinsics3.m34262b(this.summary, category.summary);
            }

            public int hashCode() {
                int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
                String str = this.summary;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Category(id=" + this.id + ", title=" + this.title + ", summary=" + this.summary + ")";
            }
        }

        /* JADX INFO: renamed from: R2.c$c$b, reason: from toString */
        /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LR2/c$c$b;", "LR2/c$c;", "Lq2/c;", "setting", "<init>", "(Lq2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq2/c;", "()Lq2/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Row implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final SearchableSetting setting;

            public Row(SearchableSetting setting) {
                Intrinsics3.m34267g(setting, "setting");
                this.setting = setting;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final SearchableSetting getSetting() {
                return this.setting;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Row) && Intrinsics3.m34262b(this.setting, ((Row) other).setting);
            }

            public int hashCode() {
                return this.setting.hashCode();
            }

            public String toString() {
                return "Row(setting=" + this.setting + ")";
            }
        }
    }

    /* JADX INFO: renamed from: R2.c$d */
    /* JADX INFO: compiled from: SettingsSearchViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8775e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingsSearchViewModel f8776i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, SettingsSearchViewModel settingsSearchViewModel) {
            super(0);
            this.f8775e = str;
            this.f8776i = settingsSearchViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String strM37726b = SearchQueryNormalization.m37726b(this.f8775e);
            if (Intrinsics3.m34262b(this.f8776i.query, strM37726b)) {
                return;
            }
            this.f8776i.query = strM37726b;
            OptionalHolder optionalHolder = this.f8776i.configurationHolder;
            SettingsSearchViewModel settingsSearchViewModel = this.f8776i;
            Collection collectionValues = settingsSearchViewModel.settings.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            optionalHolder.m1367e(new Configuration(settingsSearchViewModel.m10283l(_Collections.m28194Z0(collectionValues))));
            this.f8776i.m10284m().postValue(this.f8776i.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: R2.c$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            SettingRoute route = ((SearchableSetting) _Collections.m28214l0((ArrayList) t10)).getRow().getDescriptor().getCategory().getRoute();
            SettingRoutes settingRoutes = SettingRoutes.f37676a;
            return Comparisons.m29845d(Boolean.valueOf(Intrinsics3.m34262b(route, settingRoutes.m35492k())), Boolean.valueOf(Intrinsics3.m34262b(((SearchableSetting) _Collections.m28214l0((ArrayList) t11)).getRow().getDescriptor().getCategory().getRoute(), settingRoutes.m35492k())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsSearchViewModel(SettingsTextResolver textResolver, SettingsSearchOverlay overlay, SettingsCatalogRegistry registry, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "settings-search-view-model", new a(registry, store), threading);
        Intrinsics3.m34267g(textResolver, "textResolver");
        Intrinsics3.m34267g(overlay, "overlay");
        Intrinsics3.m34267g(registry, "registry");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.textResolver = textResolver;
        this.overlay = overlay;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.settings = new LinkedHashMap<>();
        this.query = "";
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        SearchableSetting searchableSettingM10286o;
        Intrinsics3.m34267g(updated, "updated");
        List<CatalogRow> listM36040b = updated.m36040b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM36040b, 10)), 16));
        for (Object obj : listM36040b) {
            linkedHashMap.put(((CatalogRow) obj).getDescriptor().getKey(), obj);
        }
        boolean isReseed = updated.getIsReseed();
        if (isReseed) {
            this.settings.clear();
        }
        for (SettingKey settingKey : updated.m36039a()) {
            CatalogRow catalogRow = (CatalogRow) linkedHashMap.get(settingKey);
            if (catalogRow != null && (searchableSettingM10286o = m10286o(catalogRow)) != null) {
                this.settings.put(settingKey, searchableSettingM10286o);
            }
        }
        Collection<SearchableSetting> collectionValues = this.settings.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        List<SearchableSetting> listM28194Z0 = _Collections.m28194Z0(collectionValues);
        List<SearchableSetting> list = this.lastEmitted;
        if (isReseed || list == null || !Intrinsics3.m34262b(list, listM28194Z0)) {
            this.lastEmitted = listM28194Z0;
            this.configurationHolder.m1367e(new Configuration(m10283l(listM28194Z0)));
            this.configurationLiveData.postValue(this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: l */
    public final List<c> m10283l(List<SearchableSetting> allSettings) {
        if (!StringsJVM.m8997y(this.query)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allSettings) {
                if (((SearchableSetting) obj).m37466d(this.query)) {
                    arrayList.add(obj);
                }
            }
            allSettings = arrayList;
        }
        return m10287p(allSettings);
    }

    /* JADX INFO: renamed from: m */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m10284m() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final void m10285n(String query) {
        Intrinsics3.m34267g(query, "query");
        getSupply().getSingleThread().mo34931d(new d(query, this));
    }

    /* JADX INFO: renamed from: o */
    public final SearchableSetting m10286o(CatalogRow row) {
        List<String> listM28624m;
        SettingText title;
        SettingText summary;
        List<CatalogRow> listM28616e = CollectionsJVM.m28616e(row);
        ArrayList arrayList = new ArrayList();
        for (CatalogRow catalogRow : listM28616e) {
            if (row.getDescriptor().getSearchable()) {
                SettingDescriptor descriptor = row.getDescriptor();
                List<String> listMo37454a = this.textResolver.mo37454a(descriptor.getTitle());
                SettingText summary2 = descriptor.getSummary();
                if (summary2 == null || (listM28624m = this.textResolver.mo37454a(summary2)) == null) {
                    listM28624m = Collections4.m28624m();
                }
                List listM28174H0 = _Collections.m28174H0(listMo37454a, listM28624m);
                List<SettingText> listM28624m2 = this.overlay.m37467a().get(descriptor.getKey());
                if (listM28624m2 == null) {
                    listM28624m2 = Collections4.m28624m();
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = listM28624m2.iterator();
                while (it.hasNext()) {
                    MutableCollections.m28640C(arrayList2, this.textResolver.mo37454a((SettingText) it.next()));
                }
                List listM28174H1 = _Collections.m28174H0(listM28174H0, arrayList2);
                SettingsTextResolver settingsTextResolver = this.textResolver;
                SettingCategory.Screen screen = descriptor.getCategory().getScreen();
                if (screen == null || (title = screen.getTitle()) == null) {
                    title = descriptor.getCategory().getTitle();
                }
                String str = (String) _Collections.m28216n0(settingsTextResolver.mo37454a(title));
                if (str == null) {
                    str = "";
                }
                SettingCategory.Screen screen2 = descriptor.getCategory().getScreen();
                return new SearchableSetting(row, str, (screen2 == null || (summary = screen2.getSummary()) == null) ? null : (String) _Collections.m28216n0(this.textResolver.mo37454a(summary)), _Collections.m28199c0(listM28174H1));
            }
        }
        return (SearchableSetting) _Collections.m28216n0(arrayList);
    }

    /* JADX INFO: renamed from: p */
    public final List<c> m10287p(List<SearchableSetting> list) {
        SearchableSetting searchableSetting;
        CatalogRow row;
        SettingDescriptor descriptor;
        ArrayList arrayList = new ArrayList();
        for (SearchableSetting searchableSetting2 : list) {
            SettingCategory category = searchableSetting2.getRow().getDescriptor().getCategory();
            ArrayList arrayList2 = (ArrayList) _Collections.m28227y0(arrayList);
            SettingCategory category2 = (arrayList2 == null || (searchableSetting = (SearchableSetting) _Collections.m28216n0(arrayList2)) == null || (row = searchableSetting.getRow()) == null || (descriptor = row.getDescriptor()) == null) ? null : descriptor.getCategory();
            if (arrayList2 != null) {
                if (Intrinsics3.m34262b(category2 != null ? category2.getScreen() : null, category.getScreen())) {
                    if (category.getScreen() == null) {
                        if (!Intrinsics3.m34262b(category2 != null ? category2.getId() : null, category.getId())) {
                        }
                    }
                    arrayList2.add(searchableSetting2);
                }
            }
            arrayList.add(Collections4.m28619h(searchableSetting2));
        }
        List<ArrayList> listM28185S0 = _Collections.m28185S0(arrayList, new e());
        ArrayList arrayList3 = new ArrayList();
        for (ArrayList arrayList4 : listM28185S0) {
            SearchableSetting searchableSetting3 = (SearchableSetting) _Collections.m28214l0(arrayList4);
            List listM28616e = CollectionsJVM.m28616e(new c.Category(searchableSetting3.getRow().getDescriptor().getCategory().getId(), searchableSetting3.getCategoryTitle(), searchableSetting3.getCategorySummary()));
            ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList5.add(new c.Row((SearchableSetting) it.next()));
            }
            MutableCollections.m28640C(arrayList3, _Collections.m28174H0(listM28616e, arrayList5));
        }
        return arrayList3;
    }
}
