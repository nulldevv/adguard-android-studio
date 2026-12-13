package p279b3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p032D1.Links;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b3.b, reason: use source file name */
/* JADX INFO: compiled from: AdGuardLinks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bD\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0006J\u001f\u00100\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\u000eJ\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010\u000eJ\u001f\u00104\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u00101J'\u00106\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u000eJ\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u000eJ\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u000eJ\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u0010\u0006J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u00101J\u001f\u0010>\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u00101J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u000eJ\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0006J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\u000eJ\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u0010\u0006J\u000f\u0010E\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bF\u0010\u0006J\u0017\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010\u000eJ\u0017\u0010I\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bI\u0010\u000eJ\u000f\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010\u0006J\u0017\u0010L\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010\u000e¨\u0006M"}, m34209d2 = {"Lb3/b;", "LD1/h;", "<init>", "()V", "", "c0", "()Ljava/lang/String;", "licenseKey", "appId", "", "cryptoPaymentAllowed", "F", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Z", "(Ljava/lang/String;)Ljava/lang/String;", "from", "f0", "m", "D", "y", "e0", "g0", "N", "b", "E", "c", "T", "a0", "u", "R", "S", "Y", "Q", "g", "w", "o", "h", "p", "L", "G", "O", "H", "x", "z", "d0", "I", "k", "channel", "W", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "t", "P", "X", "isPlayStoreAvailable", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "v", "K", "V", DateTokenConverter.CONVERTER_KEY, "f", "r", "M", "s", "C", "A", "a", "n", "e", IntegerTokenConverter.CONVERTER_KEY, "B", "telemetryUrl", "j", "l", "U", "J", "q", "app_productionProdBackendMobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardLinks implements Links {
    @Override // p032D1.Links
    /* JADX INFO: renamed from: A */
    public String mo1611A(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=adguard_cert_module&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: B */
    public String getExample() {
        return "https://api.agrd-tm.com";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: C */
    public String mo1613C() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=licenses";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: D */
    public String mo1614D() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_automation&from=automation";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: E */
    public String mo1615E() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_dns_providers&from=dns_servers_list";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: F */
    public String mo1616F(String licenseKey, String appId, boolean cryptoPaymentAllowed) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        Intrinsics3.m34267g(appId, "appId");
        return StringsJVM.m8982E(StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=purchase&from=license_purchase&license_key={0}&app_id={1}&hc={2}", "{0}", licenseKey, false, 4, null), "{1}", appId, false, 4, null), "{2}", String.valueOf(!cryptoPaymentAllowed), false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: G */
    public String mo1617G() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_samsung_pay_ko";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: H */
    public String mo1618H() {
        return "https://filters.adtidy.org/android/filters.js";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: I */
    public String mo1619I() {
        return "https://icons.adguard.org/icon";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: J */
    public String mo1620J() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=user_agent&from=tracking_protection_screen";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: K */
    public String mo1621K(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_filters&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: L */
    public String mo1622L() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_apps_conflicts";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: M */
    public String mo1623M(String appId, String from) {
        Intrinsics3.m34267g(appId, "appId");
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=activate&app_id={0}&app_type=standalone&from={1}&return_url=adguard:check_license_activation?return_screen={1}", "{0}", appId, false, 4, null), "{1}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: N */
    public String mo1624N() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=userscripts&from=userscripts";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: O */
    public String mo1625O() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=how-does-adguard-protection-work";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: P */
    public String mo1626P(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=do_not_track&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Q */
    public String mo1627Q() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/1.0/resetlicense.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: R */
    public String mo1628R(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=stealth_mode&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: S */
    public String mo1629S(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=dns_filtering&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: T */
    public String mo1630T() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=dns_filtering_syntax&from=filters";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: U */
    public String mo1631U() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=share_link&from=preferences_screen";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: V */
    public String mo1632V(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=filter_lists&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: W */
    public String mo1633W(String from, String channel) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        return StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=versionhistory&from={0}&channel={1}", "{0}", from, false, 4, null), "{1}", channel, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: X */
    public String mo1634X(String from, String channel) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        return StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=download_adguard&from={0}&channel={1}", "{0}", from, false, 4, null), "{1}", channel, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Y */
    public String mo1635Y() {
        return "ip.mobile-api.rec.adguard.org.";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Z */
    public String mo1636Z(String licenseKey) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=renew&from=about_license&license_key={0}", "{0}", licenseKey, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: a */
    public String mo1637a() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=whats-new-release-notes-in-blog&from={0}";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: a0 */
    public String mo1638a0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_firefox_certificates";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: b */
    public String mo1639b() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=battery_info&from=battery_usage_screen";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: b0 */
    public String mo1640b0(String from, String channel, String isPlayStoreAvailable) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        Intrinsics3.m34267g(isPlayStoreAvailable, "isPlayStoreAvailable");
        return StringsJVM.m8982E(StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=download_adguard_vpn&from={0}&channel={1}&is_play_store_available={2}", "{0}", from, false, 4, null), "{1}", channel, false, 4, null), "{2}", isPlayStoreAvailable, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: c */
    public String mo1641c() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=create_your_own_filters&from=filters";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: c0 */
    public String mo1642c0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=home&from=license_activation";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: d */
    public String mo1643d() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=account&from={0}";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: d0 */
    public String mo1644d0() {
        return "https://filters.adtidy.org/dns/filters_apps_i18n.json";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: e */
    public String mo1645e() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=background_work&from=support";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: e0 */
    public String mo1646e0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=kb_https_filtering";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: f */
    public String mo1647f() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=adblocker&from={0}";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: f0 */
    public String mo1648f0(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=eula&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: g */
    public String mo1649g() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/2.0/checkupdate.html?app_name={0}&key=4DDBE80A3DA94D819A00523252FB6380", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: g0 */
    public String mo1650g0() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq&from=support";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: h */
    public String mo1651h() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/3.0/activate?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: i */
    public String mo1652i() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=filter_policy&from=filter_consent";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: j */
    public String mo1653j(String telemetryUrl) {
        Intrinsics3.m34267g(telemetryUrl, "telemetryUrl");
        return StringsJVM.m8982E("{0}/api/v1/session_start", "{0}", telemetryUrl, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: k */
    public String mo1654k() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/2.0/feedback.html?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: l */
    public String mo1655l(String telemetryUrl) {
        Intrinsics3.m34267g(telemetryUrl, "telemetryUrl");
        return StringsJVM.m8982E("{0}/api/v1/event", "{0}", telemetryUrl, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: m */
    public String mo1656m(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=privacy&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: n */
    public String mo1657n() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=acknowledgments&from={0}";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: o */
    public String mo1658o() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/1.0/promotions/active?app_name={0}", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: p */
    public String mo1659p() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=faq_not_support_browsers";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: q */
    public String mo1660q(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=other_products&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: r */
    public String mo1661r(String appId, String from) {
        Intrinsics3.m34267g(appId, "appId");
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E(StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=trial&app_id={0}&app_type=standalone&from={1}&return_url=adguard:check_trial_activation?return_screen={1}", "{0}", appId, false, 4, null), "{1}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: s */
    public String mo1662s(String licenseKey) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=bind&key={0}&app_type=standalone&from=license&return_url=adguard:license", "{0}", licenseKey, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: t */
    public String mo1663t(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=global_privacy_control&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: u */
    public String mo1664u() {
        return "https://link.adtidy.org/forward.html?&action=report";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: v */
    public String mo1665v(String from) {
        Intrinsics3.m34267g(from, "from");
        return StringsJVM.m8982E("https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=browsing_security&from={0}", "{0}", from, false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: w */
    public String mo1666w() {
        return StringsJVM.m8982E("https://mobile-api.adguard.org/api/3.0/status?key=4DDBE80A3DA94D819A00523252FB6380&app_name={0}", "{0}", "adguard_android", false, 4, null);
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: x */
    public String mo1667x() {
        return "https://filters.adtidy.org/android/filters_i18n.js";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: y */
    public String mo1668y() {
        return "https://link.adtidy.org/forward.html?app=android&v=4.16.2&action=outbound_proxy&from=info";
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: z */
    public String mo1669z() {
        return "https://filters.adtidy.org/dns/filters_apps.json";
    }
}
