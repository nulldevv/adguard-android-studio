package k2;

/** FlmConfigurationFactory.kt */
public final class e {
    public static final k2.e$a j;
    public final k2.f a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final int h;
    public final boolean i;

    static {
        k2.e$a item = new k2.e$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public e(k2.f env, String metadataUrl, String metadataLocalesUrl, String locale) {
        this(env, metadataUrl, metadataLocalesUrl, metadataUrl, metadataLocalesUrl, locale, 0x15180, 60000, true);
        kotlin.jvm.internal.p.f((Object) env, "env");
        kotlin.jvm.internal.p.f((Object) metadataUrl, "metadataUrl");
        kotlin.jvm.internal.p.f((Object) metadataLocalesUrl, "metadataLocalesUrl");
        kotlin.jvm.internal.p.f((Object) locale, "locale");
    }

    public e(k2.f item, String text, String text2, String text3, String text4, String text5) {
        this(item, text, text2, text3, text4, text5, 0x15180, 60000, true);
        kotlin.jvm.internal.p.f((Object) item, "env");
        kotlin.jvm.internal.p.f((Object) text, "metadataUrl");
        kotlin.jvm.internal.p.f((Object) text2, "metadataLocalesUrl");
        kotlin.jvm.internal.p.f((Object) text3, "dnsMetadataUrl");
        kotlin.jvm.internal.p.f((Object) text4, "dnsMetadataLocalesUrl");
        kotlin.jvm.internal.p.f((Object) text5, "locale");
    }

    public e(k2.f env, String metadataUrl, String metadataLocalesUrl, String dnsMetadataUrl, String dnsMetadataLocalesUrl, String locale, int value, int value2, boolean flag) {
        kotlin.jvm.internal.p.f((Object) env, "env");
        kotlin.jvm.internal.p.f((Object) metadataUrl, "metadataUrl");
        kotlin.jvm.internal.p.f((Object) metadataLocalesUrl, "metadataLocalesUrl");
        kotlin.jvm.internal.p.f((Object) dnsMetadataUrl, "dnsMetadataUrl");
        kotlin.jvm.internal.p.f((Object) dnsMetadataLocalesUrl, "dnsMetadataLocalesUrl");
        kotlin.jvm.internal.p.f((Object) locale, "locale");
        this.a = env;
        this.b = metadataUrl;
        this.c = metadataLocalesUrl;
        this.d = dnsMetadataUrl;
        this.e = dnsMetadataLocalesUrl;
        this.f = locale;
        this.g = value;
        this.h = value2;
        this.i = flag;
    }

    public final com.adguard.flm.protobuf.Configuration a() {
        com.adguard.flm.protobuf.FilterListType filterListType = com.adguard.flm.protobuf.FilterListType.DNS;
        k2.f item = this.a;
        String text = item.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("/dns");
        String text2 = stringBuilder.toString();
        String text3 = this.f;
        int value = this.g;
        String text4 = this.d;
        String text5 = this.e;
        int value2 = this.h;
        boolean flag = this.i;
        k2.f item2 = this.a;
        String text6 = item2.d();
        k2.f item3 = this.a;
        String text7 = item3.b();
        k2.f item4 = this.a;
        java.util.List list = item4.e();
        com.adguard.flm.protobuf.FiltersCompilationPolicy filtersCompilationPolicy = new com.adguard.flm.protobuf.FiltersCompilationPolicy(list, (h8.e) null, 2, (kotlin.jvm.internal.h) null);
        com.adguard.flm.protobuf.Configuration configuration = new com.adguard.flm.protobuf.Configuration(filterListType, text2, text3, value, filtersCompilationPolicy, text4, text5, value2, flag, (com.adguard.flm.protobuf.RawRequestProxyMode) null, (String) null, text6, text7, false, (String) null, 0, 0, (Boolean) null, (h8.e) null, 0x7e600, (kotlin.jvm.internal.h) null);
        return configuration;
    }

    public final com.adguard.flm.protobuf.Configuration b() {
        com.adguard.flm.protobuf.FilterListType filterListType = com.adguard.flm.protobuf.FilterListType.STANDARD;
        k2.f item = this.a;
        String text = item.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("/standard");
        String text2 = stringBuilder.toString();
        String text3 = this.f;
        int value = this.g;
        String text4 = this.b;
        String text5 = this.c;
        int value2 = this.h;
        boolean flag = this.i;
        k2.f item2 = this.a;
        String text6 = item2.d();
        k2.f item3 = this.a;
        String text7 = item3.b();
        k2.f item4 = this.a;
        java.util.List list = item4.e();
        com.adguard.flm.protobuf.FiltersCompilationPolicy filtersCompilationPolicy = new com.adguard.flm.protobuf.FiltersCompilationPolicy(list, (h8.e) null, 2, (kotlin.jvm.internal.h) null);
        com.adguard.flm.protobuf.Configuration configuration = new com.adguard.flm.protobuf.Configuration(filterListType, text2, text3, value, filtersCompilationPolicy, text4, text5, value2, flag, (com.adguard.flm.protobuf.RawRequestProxyMode) null, (String) null, text6, text7, false, (String) null, 0, 0, (Boolean) null, (h8.e) null, 0x7e600, (kotlin.jvm.internal.h) null);
        return configuration;
    }
}
