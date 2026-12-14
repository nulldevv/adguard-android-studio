package E1;

/** FilteringSettingsStorageImpl.kt */
public final class s implements E1.r {
    public Integer A;
    public Boolean B;
    public Integer C;
    public Integer D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public Boolean H;
    public Boolean I;
    public final o4.b a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Long f;
    public final com.adguard.android.storage.FilteringQuality g;
    public Boolean h;
    public Boolean i;
    public Integer j;
    public Boolean k;
    public Integer l;
    public Boolean m;
    public String n;
    public Boolean o;
    public String p;
    public Boolean q;
    public String r;
    public Boolean s;
    public Boolean t;
    public Boolean u;
    public Boolean v;
    public Boolean w;
    public Boolean x;
    public Boolean y;
    public Boolean z;

    public s(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
        com.adguard.android.storage.FilteringQuality filteringQuality = com.adguard.android.storage.FilteringQuality.Full;
        this.g = filteringQuality;
    }

    public Boolean A() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BlockWebRtc;
        Boolean item3 = this.u;
        return item.s((e4.c) item2, item3);
    }

    public Boolean A3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HideRefererFromThirdParties;
        Boolean item3 = this.q;
        return item.s((e4.c) item2, item3);
    }

    public Boolean B2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.RemoveXClientDataHeader;
        Boolean item3 = this.x;
        return item.s((e4.c) item2, item3);
    }

    public Boolean C() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelfDestructingThirdPartyCookie;
        Boolean item3 = this.k;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.storage.FilteringQuality G0() {
        return this.g;
    }

    public Boolean G3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisableCacheForThirdPartyRequests;
        Boolean item3 = this.w;
        return item.s((e4.c) item2, item3);
    }

    public Integer H() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ThirdPartyCookieValue;
        Integer integer = this.l;
        return item.h((e4.c) item2, integer);
    }

    public Boolean H1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SendDoNotTrackSignals;
        Boolean item3 = this.G;
        return item.s((e4.c) item2, item3);
    }

    public Boolean H2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IncreaseFirstPacketSize;
        Boolean item3 = this.F;
        return item.s((e4.c) item2, item3);
    }

    public void H3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BlockPushApi;
        item2.m((e4.c) item3, item);
    }

    public Boolean I2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.StealthModeEnabled;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public void I3(Long item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BrowsingSecurityRecommendedUpdateTime;
        item2.b((e4.c) item3, item);
    }

    public void J3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ClientHelloSplitFragmentSize;
        item.t((e4.c) item2, integer);
    }

    public void K3(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomUserAgent;
        item.j((e4.c) item2, text);
    }

    public void L3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.AdBlockingEnabled;
        item2.m((e4.c) item3, item);
    }

    public void M3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BlockWebRtc;
        item2.m((e4.c) item3, item);
    }

    public void N3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HttpSplitFragmentEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean O0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelfDestructingFirstPartyCookie;
        Boolean item3 = this.i;
        return item.s((e4.c) item2, item3);
    }

    public void O3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SplitDelayMs;
        item.t((e4.c) item2, integer);
    }

    public void P3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SelfDestructingThirdPartyCookie;
        item2.m((e4.c) item3, item);
    }

    public Integer Q0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpSplitFragmentSize;
        Integer integer = this.A;
        return item.h((e4.c) item2, integer);
    }

    public void Q3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpSplitFragmentSize;
        item.t((e4.c) item2, integer);
    }

    public void R3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ClientHelloSplitFragmentEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean S0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpSplitFragmentEnabled;
        Boolean item3 = this.z;
        return item.s((e4.c) item2, item3);
    }

    public void S3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ProtectFromDpi;
        item2.m((e4.c) item3, item);
    }

    public Boolean T0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.LanguageSpecificAdBlockingEnabled;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public void T3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.LanguageSpecificAdBlockingEnabled;
        item2.m((e4.c) item3, item);
    }

    public void U3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HideSearchQuery;
        item2.m((e4.c) item3, item);
    }

    public Boolean V2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HideUserAgent;
        Boolean item3 = this.m;
        return item.s((e4.c) item2, item3);
    }

    public void V3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.StealthModeEnabled;
        item2.m((e4.c) item3, item);
    }

    public void W3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HideUserAgent;
        item2.m((e4.c) item3, item);
    }

    public Integer X0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.FirstPartyCookieValue;
        Integer integer = this.j;
        return item.h((e4.c) item2, integer);
    }

    public void X3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.FirstPartyCookieValue;
        item.t((e4.c) item2, integer);
    }

    public void Y3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.WriteHAR;
        item2.m((e4.c) item3, item);
    }

    public Long Z2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BrowsingSecurityRecommendedUpdateTime;
        Long item3 = this.f;
        return item.g((e4.c) item2, item3);
    }

    public e4.a Z3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ClientHelloSplitStrategy;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
        return item.q((e4.c) item2, (x5.e$a) companion);
    }

    public void a3(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomReferer;
        item.j((e4.c) item2, text);
    }

    public void a4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.RemoveXClientDataHeader;
        item2.m((e4.c) item3, item);
    }

    public Boolean b0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ClientHelloSplitFragmentEnabled;
        Boolean item3 = this.B;
        return item.s((e4.c) item2, item3);
    }

    public void b4(com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ClientHelloSplitStrategy;
        item.d((e4.c) item2, (x5.e) clientHelloSplitStrategy);
    }

    public void c4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.AnnoyancesEnabled;
        item2.m((e4.c) item3, item);
    }

    public void d4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HideIpAddress;
        item2.m((e4.c) item3, item);
    }

    public void e4(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomIpAddress;
        item.j((e4.c) item2, text);
    }

    public void f4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.IncreaseFirstPacketSize;
        item2.m((e4.c) item3, item);
    }

    public Boolean g1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ProtectFromDpi;
        Boolean item3 = this.y;
        return item.s((e4.c) item2, item3);
    }

    public void g4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SendDoNotTrackSignals;
        item2.m((e4.c) item3, item);
    }

    public Boolean h() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HideIpAddress;
        Boolean item3 = this.o;
        return item.s((e4.c) item2, item3);
    }

    public void h4(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ThirdPartyCookieValue;
        item.t((e4.c) item2, integer);
    }

    public Boolean i0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisableThirdPartyRequestsAuthorization;
        Boolean item3 = this.v;
        return item.s((e4.c) item2, item3);
    }

    public void i4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BrowsingSecurityEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean j3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BrowsingSecurityEnabled;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public void j4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisableThirdPartyRequestsAuthorization;
        item2.m((e4.c) item3, item);
    }

    public String k0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomReferer;
        String text = this.r;
        return item.n((e4.c) item2, text);
    }

    public Boolean k1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.WriteHAR;
        Boolean item3 = this.I;
        return item.s((e4.c) item2, item3);
    }

    public void k4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HideRefererFromThirdParties;
        item2.m((e4.c) item3, item);
    }

    public void l4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DisableCacheForThirdPartyRequests;
        item2.m((e4.c) item3, item);
    }

    public com.adguard.android.management.filtering.ClientHelloSplitStrategy m1() {
        e4.a item = this.Z3();
        Object object = item.a();
        return (com.adguard.android.management.filtering.ClientHelloSplitStrategy) object;
    }

    public Boolean m2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BlockPushApi;
        Boolean item3 = this.t;
        return item.s((e4.c) item2, item3);
    }

    public void m4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HttpSpaceJuggling;
        item2.m((e4.c) item3, item);
    }

    public Integer n1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SplitDelayMs;
        Integer integer = this.D;
        return item.h((e4.c) item2, integer);
    }

    public void n4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BlockLocation;
        item2.m((e4.c) item3, item);
    }

    public Boolean o() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HideSearchQuery;
        Boolean item3 = this.H;
        return item.s((e4.c) item2, item3);
    }

    public void o4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SelfDestructingFirstPartyCookie;
        item2.m((e4.c) item3, item);
    }

    public Boolean p0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AdBlockingEnabled;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public Integer p1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ClientHelloSplitFragmentSize;
        Integer integer = this.C;
        return item.h((e4.c) item2, integer);
    }

    public String t2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomIpAddress;
        String text = this.p;
        return item.n((e4.c) item2, text);
    }

    public String t3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomUserAgent;
        String text = this.n;
        return item.n((e4.c) item2, text);
    }

    public Boolean u() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AnnoyancesEnabled;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean x0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpSpaceJuggling;
        Boolean item3 = this.E;
        return item.s((e4.c) item2, item3);
    }

    public Boolean y1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BlockLocation;
        Boolean item3 = this.s;
        return item.s((e4.c) item2, item3);
    }
}
