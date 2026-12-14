package t1;

/** FilteringSettingsStorageImpl.kt */
public final class s implements t1.r {
    public Integer A;
    public Boolean B;
    public Integer C;
    public Integer D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public Boolean H;
    public Boolean I;
    public final r3.b a;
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

    public s(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
        com.adguard.android.storage.FilteringQuality filteringQuality = com.adguard.android.storage.FilteringQuality.Full;
        this.g = filteringQuality;
    }

    public Boolean A() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SendDoNotTrackSignals;
        Boolean item3 = this.G;
        return item.a((h3.c) item2, item3);
    }

    public h3.a B() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ClientHelloSplitStrategy;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
        return item.k((h3.c) item2, (t4.e$a) companion);
    }

    public Boolean C() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BlockPushApi;
        Boolean item3 = this.t;
        return item.a((h3.c) item2, item3);
    }

    public String D() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomIpAddress;
        String text = this.p;
        return item.c((h3.c) item2, text);
    }

    public Boolean E() {
        r3.b item = this.a;
        o1.p item2 = o1.p.WriteHAR;
        Boolean item3 = this.I;
        return item.a((h3.c) item2, item3);
    }

    public Boolean F() {
        r3.b item = this.a;
        o1.p item2 = o1.p.RemoveXClientDataHeader;
        Boolean item3 = this.x;
        return item.a((h3.c) item2, item3);
    }

    public Boolean G() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IncreaseFirstPacketSize;
        Boolean item3 = this.F;
        return item.a((h3.c) item2, item3);
    }

    public Boolean H() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HideUserAgent;
        Boolean item3 = this.m;
        return item.a((h3.c) item2, item3);
    }

    public void I(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.BrowsingSecurityEnabled;
        item2.q((h3.c) item3, item);
    }

    public String J() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomUserAgent;
        String text = this.n;
        return item.c((h3.c) item2, text);
    }

    public Boolean K() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HideRefererFromThirdParties;
        Boolean item3 = this.q;
        return item.a((h3.c) item2, item3);
    }

    public Boolean L() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisableCacheForThirdPartyRequests;
        Boolean item3 = this.w;
        return item.a((h3.c) item2, item3);
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HideIpAddress;
        Boolean item3 = this.o;
        return item.a((h3.c) item2, item3);
    }

    public Boolean b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HideSearchQuery;
        Boolean item3 = this.H;
        return item.a((h3.c) item2, item3);
    }

    public Boolean b0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.StealthModeEnabled;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public Boolean c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AnnoyancesEnabled;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public void d(Long item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.BrowsingSecurityRecommendedUpdateTime;
        item2.g((h3.c) item3, item);
    }

    public Boolean e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BlockWebRtc;
        Boolean item3 = this.u;
        return item.a((h3.c) item2, item3);
    }

    public Boolean f() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelfDestructingThirdPartyCookie;
        Boolean item3 = this.k;
        return item.a((h3.c) item2, item3);
    }

    public Integer g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ThirdPartyCookieValue;
        Integer integer = this.l;
        return item.p((h3.c) item2, integer);
    }

    public Long g0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BrowsingSecurityRecommendedUpdateTime;
        Long item3 = this.f;
        return item.e((h3.c) item2, item3);
    }

    public void h(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.AdBlockingEnabled;
        item2.q((h3.c) item3, item);
    }

    public Boolean i() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ClientHelloSplitFragmentEnabled;
        Boolean item3 = this.B;
        return item.a((h3.c) item2, item3);
    }

    public Boolean j() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisableThirdPartyRequestsAuthorization;
        Boolean item3 = this.v;
        return item.a((h3.c) item2, item3);
    }

    public String k() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomReferer;
        String text = this.r;
        return item.c((h3.c) item2, text);
    }

    public Boolean l() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpSpaceJuggling;
        Boolean item3 = this.E;
        return item.a((h3.c) item2, item3);
    }

    public com.adguard.android.storage.FilteringQuality m() {
        return this.g;
    }

    public Boolean m0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BrowsingSecurityEnabled;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public Boolean n() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelfDestructingFirstPartyCookie;
        Boolean item3 = this.i;
        return item.a((h3.c) item2, item3);
    }

    public Integer o() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpSplitFragmentSize;
        Integer integer = this.A;
        return item.p((h3.c) item2, integer);
    }

    public Boolean p() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpSplitFragmentEnabled;
        Boolean item3 = this.z;
        return item.a((h3.c) item2, item3);
    }

    public Boolean q() {
        r3.b item = this.a;
        o1.p item2 = o1.p.LanguageSpecificAdBlockingEnabled;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public Integer r() {
        r3.b item = this.a;
        o1.p item2 = o1.p.FirstPartyCookieValue;
        Integer integer = this.j;
        return item.p((h3.c) item2, integer);
    }

    public void s(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.StealthModeEnabled;
        item2.q((h3.c) item3, item);
    }

    public Boolean t() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ProtectFromDpi;
        Boolean item3 = this.y;
        return item.a((h3.c) item2, item3);
    }

    public Boolean u() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AdBlockingEnabled;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }

    public com.adguard.android.management.filtering.ClientHelloSplitStrategy v() {
        h3.a item = this.B();
        Object object = item.a();
        return (com.adguard.android.management.filtering.ClientHelloSplitStrategy) object;
    }

    public Integer w() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SplitDelayMs;
        Integer integer = this.D;
        return item.p((h3.c) item2, integer);
    }

    public Integer x() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ClientHelloSplitFragmentSize;
        Integer integer = this.C;
        return item.p((h3.c) item2, integer);
    }

    public Boolean y() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BlockLocation;
        Boolean item3 = this.s;
        return item.a((h3.c) item2, item3);
    }

    public void z(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.WriteHAR;
        item2.q((h3.c) item3, item);
    }
}
