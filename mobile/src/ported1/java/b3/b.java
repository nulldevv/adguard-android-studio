package b3;

/** AdGuardLinks.kt */
public final class b implements D1.h {
    public b() {}

    public String A(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=adguard_cert_module&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String B() {
        return "https://api.agrd-tm.com";
    }

    public String C() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=licenses";
    }

    public String D() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_automation&from=automation";
    }

    public String E() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_dns_providers&from=dns_servers_list";
    }

    public String F(String text, String text2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) text, "licenseKey");
        kotlin.jvm.internal.p.g((Object) text2, "appId");
        String text3 = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=purchase&from=license_purchase&license_key={0}&app_id={1}&hc={2}", "{0}", text, false, 4, (Object) null);
        String text4 = N8.o.E(text3, "{1}", text2, false, 4, (Object) null);
        boolean flag2 = (flag ^ true);
        String text5 = String.valueOf(flag2);
        return N8.o.E(text4, "{2}", text5, false, 4, (Object) null);
    }

    public String G() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_samsung_pay_ko";
    }

    public String H() {
        return "https://filters.adtidy.org/android/filters.js";
    }

    public String I() {
        return "https://icons.adguard.org/icon";
    }

    public String J() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=user_agent&from=tracking_protection_screen";
    }

    public String K(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_filters&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String L() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_apps_conflicts";
    }

    public String M(String appId, String from) {
        kotlin.jvm.internal.p.g((Object) appId, "appId");
        kotlin.jvm.internal.p.g((Object) from, "from");
        String text = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=activate&app_id={0}&app_type=standalone&from={1}&return_url=adguard:check_license_activation?return_screen={1}", "{0}", appId, false, 4, (Object) null);
        return N8.o.E(text, "{1}", from, false, 4, (Object) null);
    }

    public String N() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=userscripts&from=userscripts";
    }

    public String O() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=how-does-adguard-protection-work";
    }

    public String P(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=do_not_track&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String Q() {
        return N8.o.E("https://mobile-api.adguard.org/api/1.0/resetlicense.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String R(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=stealth_mode&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String S(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=dns_filtering&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String T() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=dns_filtering_syntax&from=filters";
    }

    public String U() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=share_link&from=preferences_screen";
    }

    public String V(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=filter_lists&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String W(String from, String channel) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) channel, "channel");
        String text = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=versionhistory&from={0}&channel={1}", "{0}", from, false, 4, (Object) null);
        return N8.o.E(text, "{1}", channel, false, 4, (Object) null);
    }

    public String X(String from, String channel) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) channel, "channel");
        String text = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=download_adguard&from={0}&channel={1}", "{0}", from, false, 4, (Object) null);
        return N8.o.E(text, "{1}", channel, false, 4, (Object) null);
    }

    public String Y() {
        return "ip.mobile-api.rec.adguard.org.";
    }

    public String Z(String licenseKey) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=renew&from=about_license&license_key={0}", "{0}", licenseKey, false, 4, (Object) null);
    }

    public String a() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=whats-new-release-notes-in-blog&from={0}";
    }

    public String a0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_firefox_certificates";
    }

    public String b() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=battery_info&from=battery_usage_screen";
    }

    public String b0(String from, String channel, String isPlayStoreAvailable) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) channel, "channel");
        kotlin.jvm.internal.p.g((Object) isPlayStoreAvailable, "isPlayStoreAvailable");
        String text = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=download_adguard_vpn&from={0}&channel={1}&is_play_store_available={2}", "{0}", from, false, 4, (Object) null);
        String text2 = N8.o.E(text, "{1}", channel, false, 4, (Object) null);
        return N8.o.E(text2, "{2}", isPlayStoreAvailable, false, 4, (Object) null);
    }

    public String c() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=create_your_own_filters&from=filters";
    }

    public String c0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=home&from=license_activation";
    }

    public String d() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=account&from={0}";
    }

    public String d0() {
        return "https://filters.adtidy.org/dns/filters_apps_i18n.json";
    }

    public String e() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=background_work&from=support";
    }

    public String e0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_https_filtering";
    }

    public String f() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=adblocker&from={0}";
    }

    public String f0(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=eula&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String g() {
        return N8.o.E("https://mobile-api.adguard.org/api/2.0/checkupdate.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String g0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq&from=support";
    }

    public String h() {
        return N8.o.E("https://mobile-api.adguard.org/api/3.0/activate?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String i() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=filter_policy&from=filter_consent";
    }

    public String j(String telemetryUrl) {
        kotlin.jvm.internal.p.g((Object) telemetryUrl, "telemetryUrl");
        return N8.o.E("{0}/api/v1/session_start", "{0}", telemetryUrl, false, 4, (Object) null);
    }

    public String k() {
        return N8.o.E("https://mobile-api.adguard.org/api/2.0/feedback.html?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String l(String telemetryUrl) {
        kotlin.jvm.internal.p.g((Object) telemetryUrl, "telemetryUrl");
        return N8.o.E("{0}/api/v1/event", "{0}", telemetryUrl, false, 4, (Object) null);
    }

    public String m(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=privacy&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String n() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=acknowledgments&from={0}";
    }

    public String o() {
        return N8.o.E("https://mobile-api.adguard.org/api/1.0/promotions/active?app_name={0}", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String p() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_not_support_browsers";
    }

    public String q(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=other_products&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String r(String appId, String from) {
        kotlin.jvm.internal.p.g((Object) appId, "appId");
        kotlin.jvm.internal.p.g((Object) from, "from");
        String text = N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=trial&app_id={0}&app_type=standalone&from={1}&return_url=adguard:check_trial_activation?return_screen={1}", "{0}", appId, false, 4, (Object) null);
        return N8.o.E(text, "{1}", from, false, 4, (Object) null);
    }

    public String s(String licenseKey) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=bind&key={0}&app_type=standalone&from=license&return_url=adguard:license", "{0}", licenseKey, false, 4, (Object) null);
    }

    public String t(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=global_privacy_control&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String u() {
        return "https://link.adtidy.org/forward.html?&action=report";
    }

    public String v(String from) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        return N8.o.E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=browsing_security&from={0}", "{0}", from, false, 4, (Object) null);
    }

    public String w() {
        return N8.o.E("https://mobile-api.adguard.org/api/3.0/status?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, (Object) null);
    }

    public String x() {
        return "https://filters.adtidy.org/android/filters_i18n.js";
    }

    public String y() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=outbound_proxy&from=info";
    }

    public String z() {
        return "https://filters.adtidy.org/dns/filters_apps.json";
    }
}
