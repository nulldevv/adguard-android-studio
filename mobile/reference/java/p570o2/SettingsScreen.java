package p570o2;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: o2.J0, reason: use source file name */
/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/J0;", "", "Lkotlin/reflect/KClass;", "Lo2/G0;", "catalogClass", "<init>", "(Ljava/lang/String;ILkotlin/reflect/KClass;)V", "Lkotlin/reflect/KClass;", "getCatalogClass", "()Lkotlin/reflect/KClass;", "Root", "General", "Updates", "Advanced", "Automation", "LowLevel", "Filtering", "Filters", "Extensions", "Network", "HttpsFiltering", "HttpsFilteredWebsites", "Proxy", "Support", "AboutApp", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum SettingsScreen {
    Root(Reflection.m34216b(PreferencesCatalog.class)),
    General(Reflection.m34216b(GeneralSettingsCatalog.class)),
    Updates(Reflection.m34216b(UpdatesSettingsCatalog.class)),
    Advanced(Reflection.m34216b(AdvancedSettingsCatalog.class)),
    Automation(Reflection.m34216b(AutomationSettingsCatalog.class)),
    LowLevel(Reflection.m34216b(LowLevelSettingsCatalog3.class)),
    Filtering(Reflection.m34216b(FilteringSettingsCatalog.class)),
    Filters(Reflection.m34216b(FiltersCatalog.class)),
    Extensions(Reflection.m34216b(ExtensionsCatalog.class)),
    Network(Reflection.m34216b(NetworkSettingsCatalog.class)),
    HttpsFiltering(Reflection.m34216b(HttpsFilteringSettingsCatalog.class)),
    HttpsFilteredWebsites(Reflection.m34216b(HttpsFilteredWebsitesCatalog.class)),
    Proxy(Reflection.m34216b(ProxySettingsCatalog.class)),
    Support(Reflection.m34216b(SupportSettingsCatalog.class)),
    AboutApp(Reflection.m34216b(AboutAppSettingsCatalog.class));

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final KClass<? extends SettingsCatalog> catalogClass;

    SettingsScreen(KClass kClass) {
        this.catalogClass = kClass;
    }

    public static EnumEntries<SettingsScreen> getEntries() {
        return $ENTRIES;
    }

    public final KClass<? extends SettingsCatalog> getCatalogClass() {
        return this.catalogClass;
    }
}
