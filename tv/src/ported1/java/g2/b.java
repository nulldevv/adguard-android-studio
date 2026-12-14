package g2;

/** AdGuardLinks.kt */
public final class b implements s1.h {
    public b() {}

    public String A() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=dns_filtering_syntax&from=filters";
    }

    public String B(String from, String channel) {
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) channel, "channel");
        String text = V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=versionhistory&from={0}&channel={1}", "{0}", from, false, 4, (Object) null);
        return V7.o.E(text, "{1}", channel, false, 4, (Object) null);
    }

    public String C() {
        return "ip.mobile-api.rec.adguard.org.";
    }

    public String D(String licenseKey) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        return V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=renew&from=about_license&license_key={0}", "{0}", licenseKey, false, 4, (Object) null);
    }

    public String E(String from, String channel, String isPlayStoreAvailable) {
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) channel, "channel");
        kotlin.jvm.internal.p.f((Object) isPlayStoreAvailable, "isPlayStoreAvailable");
        String text = V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=download_adguard_vpn&from={0}&channel={1}&is_play_store_available={2}", "{0}", from, false, 4, (Object) null);
        String text2 = V7.o.E(text, "{1}", channel, false, 4, (Object) null);
        return V7.o.E(text2, "{2}", isPlayStoreAvailable, false, 4, (Object) null);
    }

    public String F() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=home&from=license_activation";
    }

    public String G() {
        return "https://filters.adtidy.org/dns/filters_apps_i18n.json";
    }

    public String a() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=create_your_own_filters&from=filters";
    }

    public String b() {
        return V7.o.E("https://mobile-api.adguard.org/api/2.0/checkupdate.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }

    public String c() {
        return V7.o.E("https://mobile-api.adguard.org/api/3.0/activate?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }

    public String d(String telemetryUrl) {
        kotlin.jvm.internal.p.f((Object) telemetryUrl, "telemetryUrl");
        return V7.o.E("{0}/api/v1/session_start", "{0}", telemetryUrl, false, 4, (Object) null);
    }

    public String e() {
        return V7.o.E("https://mobile-api.adguard.org/api/2.0/feedback.html?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }

    public String f(String telemetryUrl) {
        kotlin.jvm.internal.p.f((Object) telemetryUrl, "telemetryUrl");
        return V7.o.E("{0}/api/v1/event", "{0}", telemetryUrl, false, 4, (Object) null);
    }

    public String g(String appId, String from) {
        kotlin.jvm.internal.p.f((Object) appId, "appId");
        kotlin.jvm.internal.p.f((Object) from, "from");
        String text = V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=trial&app_id={0}&app_type=standalone&from={1}", "{0}", appId, false, 4, (Object) null);
        return V7.o.E(text, "{1}", from, false, 4, (Object) null);
    }

    public String h() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=acknowledgments&from={0}";
    }

    public String i() {
        return V7.o.E("https://mobile-api.adguard.org/api/1.0/promotions/active?app_name={0}", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }

    public String j() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_not_support_browsers";
    }

    public String k(String licenseKey) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        return V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=bind&key={0}&app_type=standalone&from=license&return_url=adguard:license", "{0}", licenseKey, false, 4, (Object) null);
    }

    public String l() {
        return V7.o.E("https://mobile-api.adguard.org/api/3.0/status?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }

    public String m() {
        return "https://filters.adtidy.org/android/filters_i18n.js";
    }

    public String n() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=support";
    }

    public String o() {
        return "https://filters.adtidy.org/dns/filters_apps.json";
    }

    public String p() {
        return "https://api.agrd-tm.com";
    }

    public String q() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=licenses";
    }

    public String r(String appId, String from) {
        kotlin.jvm.internal.p.f((Object) appId, "appId");
        kotlin.jvm.internal.p.f((Object) from, "from");
        String text = V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=activate&app_id={0}&app_type=standalone&from={1}", "{0}", appId, false, 4, (Object) null);
        return V7.o.E(text, "{1}", from, false, 4, (Object) null);
    }

    public String s() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_dns_providers&from=dns_servers_list";
    }

    public String t(String text, String text2, boolean flag) {
        kotlin.jvm.internal.p.f((Object) text, "licenseKey");
        kotlin.jvm.internal.p.f((Object) text2, "appId");
        String text3 = V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=purchase&from=license_purchase&license_key={0}&app_id={1}&hc={2}", "{0}", text, false, 4, (Object) null);
        String text4 = V7.o.E(text3, "{1}", text2, false, 4, (Object) null);
        boolean flag2 = (flag ^ true);
        String text5 = String.valueOf(flag2);
        return V7.o.E(text4, "{2}", text5, false, 4, (Object) null);
    }

    public String u() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_samsung_pay_ko";
    }

    public String v() {
        return "https://filters.adtidy.org/android/filters.js";
    }

    public String w(String from) {
        kotlin.jvm.internal.p.f((Object) from, "from");
        return V7.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=adguard_vpn_homepage&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String x() {
        return "https://icons.adguard.org/icon";
    }

    public String y() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_apps_conflicts";
    }

    public String z() {
        return V7.o.E("https://mobile-api.adguard.org/api/1.0/resetlicense.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android_tv", false, 4, (Object) null);
    }
}
