package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$c {
    public final android.content.Context a;
    public final B4.f b;
    public final p2.e c;
    public final com.adguard.corelibs.proxy.DefaultFilteringSettings d;
    public final com.adguard.android.management.filtering.StealthModeLevel e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy f;

    public b$c(android.content.Context context, B4.f localization, p2.e bus) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) localization, "localization");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        this.a = context;
        this.b = localization;
        this.c = bus;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        this.d = defaultFilteringSettings;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = com.adguard.android.management.filtering.StealthModeLevel.Standard;
        this.e = stealthModeLevel;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
        this.f = clientHelloSplitStrategy;
    }

    public final boolean A() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.i(stealthModeLevel, false);
    }

    public final boolean B() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.j(stealthModeLevel, false);
    }

    public final String C() {
        return "";
    }

    public final java.util.List D() {
        return n6.q.m();
    }

    public final int E() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getFirstPartyCookiesTtlMin();
        return this.k(stealthModeLevel, value);
    }

    public final String F() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        String text = defaultFilteringSettings.getHiddenIp();
        kotlin.jvm.internal.p.e((Object) text, "getHiddenIp(...)");
        return this.f(stealthModeLevel, text);
    }

    public final boolean G() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.b0(stealthModeLevel, false);
    }

    public final boolean H() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.c0(stealthModeLevel, false);
    }

    public final boolean I() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.d0(stealthModeLevel, false);
    }

    public final boolean J() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.e0(stealthModeLevel, false);
    }

    public final boolean K() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        boolean flag = defaultFilteringSettings.isHttpSpaceJugglingEnabled();
        return this.f0(stealthModeLevel, flag);
    }

    public final boolean L() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.g0(stealthModeLevel, true);
    }

    public final int M() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultHttpSplitFragmentSize();
        return this.h0(stealthModeLevel, value);
    }

    public final boolean N() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        boolean flag = defaultFilteringSettings.isIncreaseFirstPacketSizeEnabled();
        return this.i0(stealthModeLevel, flag);
    }

    public final boolean O() {
        return true;
    }

    public final boolean P() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.j0(stealthModeLevel, false);
    }

    public final boolean Q() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.k0(stealthModeLevel, false);
    }

    public final boolean R() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.l0(stealthModeLevel, false);
    }

    public final boolean S() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.m0(stealthModeLevel, false);
    }

    public final boolean T() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.n0(stealthModeLevel, false);
    }

    public final int U() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultSplitDelayMs();
        return this.o0(stealthModeLevel, value);
    }

    public final boolean V() {
        return false;
    }

    public final int W() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getThirdPartyCookiesTtlMin();
        return this.p0(stealthModeLevel, value);
    }

    public final boolean X() {
        return true;
    }

    public final boolean Y() {
        return false;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy Z() {
        return com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
    }

    public final boolean a(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy a0() {
        return this.f;
    }

    public final boolean b(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean b0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean c(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean c0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean d(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return true;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean d0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final int e(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value2 = ((Enum) stealthModeLevel).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            return 1;
        }
        if (value3 == 2) {
            return 1;
        }
        if (value3 == 3) {
            return 1;
        }
        if (value3 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return value;
    }

    public final boolean e0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final String f(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.f((Object) customValue, "customValue");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            String text = defaultFilteringSettings.getHiddenIp();
            kotlin.jvm.internal.p.e((Object) text, "getHiddenIp(...)");
            return text;
        }
        if (value2 == 2) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            String text2 = defaultFilteringSettings2.getHiddenIp();
            kotlin.jvm.internal.p.e((Object) text2, "getHiddenIp(...)");
            return text2;
        }
        if (value2 == 3) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            String text3 = defaultFilteringSettings3.getHiddenIp();
            kotlin.jvm.internal.p.e((Object) text3, "getHiddenIp(...)");
            return text3;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return customValue;
    }

    public final boolean f0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final String g(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.f((Object) customValue, "customValue");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return "";
        }
        if (value2 == 2) {
            return "";
        }
        if (value2 == 3) {
            return "";
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return customValue;
    }

    public final boolean g0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return true;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final String h(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.f((Object) customValue, "customValue");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return "";
        }
        if (value2 == 2) {
            return "";
        }
        if (value2 == 3) {
            return "";
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return customValue;
    }

    public final int h0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value2 = ((Enum) stealthModeLevel).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            return 1;
        }
        if (value3 == 2) {
            return 1;
        }
        if (value3 == 3) {
            return 1;
        }
        if (value3 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return value;
    }

    public final boolean i(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean i0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean j(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean j0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final int k(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value2 = ((Enum) stealthModeLevel).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            return defaultFilteringSettings.getFirstPartyCookiesTtlMin();
        }
        if (value3 == 2) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            return defaultFilteringSettings2.getFirstPartyCookiesTtlMin();
        }
        if (value3 == 3) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            return defaultFilteringSettings3.getFirstPartyCookiesTtlMin();
        }
        if (value3 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return value;
    }

    public final boolean k0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return true;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean l() {
        return true;
    }

    public final boolean l0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return false;
        }
        if (value2 == 3) {
            return false;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final java.util.List m() {
        return n6.q.m();
    }

    public final boolean m0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final boolean n() {
        return true;
    }

    public final boolean n0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return true;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        if (value2 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return flag;
    }

    public final String o() {
        return "";
    }

    public final int o0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value2 = ((Enum) stealthModeLevel).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            return defaultFilteringSettings.getDefaultSplitDelayMs();
        }
        if (value3 == 2) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            return defaultFilteringSettings2.getDefaultSplitDelayMs();
        }
        if (value3 == 3) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            return defaultFilteringSettings3.getDefaultSplitDelayMs();
        }
        if (value3 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return value;
    }

    public final boolean p() {
        return false;
    }

    public final int p0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.f((Object) stealthModeLevel, "stealthModeLevel");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value2 = ((Enum) stealthModeLevel).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            return defaultFilteringSettings.getThirdPartyCookiesTtlMin();
        }
        if (value3 == 2) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            return defaultFilteringSettings2.getThirdPartyCookiesTtlMin();
        }
        if (value3 == 3) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            return defaultFilteringSettings3.getThirdPartyCookiesTtlMin();
        }
        if (value3 != 4) {
            m6.l item = new m6.l();
            throw item;
        }
        return value;
    }

    public final boolean q() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.a(stealthModeLevel, false);
    }

    public final boolean r() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.b(stealthModeLevel, false);
    }

    public final boolean s() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.c(stealthModeLevel, false);
    }

    public final boolean t() {
        return true;
    }

    public final long u() {
        return 0L;
    }

    public final boolean v() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.d(stealthModeLevel, true);
    }

    public final int w() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultChSplitFragmentSize();
        return this.e(stealthModeLevel, value);
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy x() {
        com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        com.adguard.corelibs.proxy.SplitStrategy splitStrategy = defaultFilteringSettings.getDefaultChSplitStrategy();
        kotlin.jvm.internal.p.e((Object) splitStrategy, "getDefaultChSplitStrategy(...)");
        return companion.toClientHelloSplitStrategy(splitStrategy);
    }

    public final String y() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.g(stealthModeLevel, "");
    }

    public final String z() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.h(stealthModeLevel, "");
    }
}
