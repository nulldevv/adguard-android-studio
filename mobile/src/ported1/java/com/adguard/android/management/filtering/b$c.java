package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$c {
    public final android.content.Context a;
    public final F5.f b;
    public final m3.e c;
    public final com.adguard.corelibs.proxy.DefaultFilteringSettings d;
    public final com.adguard.android.management.filtering.StealthModeLevel e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy f;

    public b$c(android.content.Context context, F5.f localization, m3.e bus) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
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

    public final String A() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.h(stealthModeLevel, "");
    }

    public final String B() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.i(stealthModeLevel, "");
    }

    public final boolean C() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.j(stealthModeLevel, false);
    }

    public final boolean D() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.k(stealthModeLevel, false);
    }

    public final String E() {
        return "";
    }

    public final java.util.List F() {
        return f7.q.m();
    }

    public final int G() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getFirstPartyCookiesTtlMin();
        return this.l(stealthModeLevel, value);
    }

    public final String H() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        String text = defaultFilteringSettings.getHiddenIp();
        kotlin.jvm.internal.p.f((Object) text, "getHiddenIp(...)");
        return this.g(stealthModeLevel, text);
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
        return this.f0(stealthModeLevel, false);
    }

    public final boolean L() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.g0(stealthModeLevel, false);
    }

    public final boolean M() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        boolean flag = defaultFilteringSettings.isHttpSpaceJugglingEnabled();
        return this.h0(stealthModeLevel, flag);
    }

    public final boolean N() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.i0(stealthModeLevel, true);
    }

    public final int O() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultHttpSplitFragmentSize();
        return this.j0(stealthModeLevel, value);
    }

    public final boolean P() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        boolean flag = defaultFilteringSettings.isIncreaseFirstPacketSizeEnabled();
        return this.k0(stealthModeLevel, flag);
    }

    public final boolean Q() {
        return true;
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

    public final boolean U() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.o0(stealthModeLevel, false);
    }

    public final boolean V() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.p0(stealthModeLevel, false);
    }

    public final int W() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultSplitDelayMs();
        return this.q0(stealthModeLevel, value);
    }

    public final boolean X() {
        return false;
    }

    public final int Y() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getThirdPartyCookiesTtlMin();
        return this.r0(stealthModeLevel, value);
    }

    public final boolean Z() {
        return true;
    }

    public final boolean a(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean a0() {
        return false;
    }

    public final boolean b(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy b0() {
        return com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
    }

    public final boolean c(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy c0() {
        return this.f;
    }

    public final boolean d(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean d0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final int e(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return value;
    }

    public final boolean e0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy f(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, com.adguard.android.management.filtering.ClientHelloSplitStrategy customValue) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.g((Object) customValue, "customValue");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            com.adguard.corelibs.proxy.SplitStrategy splitStrategy = defaultFilteringSettings.getDefaultChSplitStrategy();
            kotlin.jvm.internal.p.f((Object) splitStrategy, "getDefaultChSplitStrategy(...)");
            return companion.toClientHelloSplitStrategy(splitStrategy);
        }
        if (value2 == 2) {
            com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion2 = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            com.adguard.corelibs.proxy.SplitStrategy splitStrategy2 = defaultFilteringSettings2.getDefaultChSplitStrategy();
            kotlin.jvm.internal.p.f((Object) splitStrategy2, "getDefaultChSplitStrategy(...)");
            return companion2.toClientHelloSplitStrategy(splitStrategy2);
        }
        if (value2 == 3) {
            com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion3 = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            com.adguard.corelibs.proxy.SplitStrategy splitStrategy3 = defaultFilteringSettings3.getDefaultChSplitStrategy();
            kotlin.jvm.internal.p.f((Object) splitStrategy3, "getDefaultChSplitStrategy(...)");
            return companion3.toClientHelloSplitStrategy(splitStrategy3);
        }
        if (value2 != 4) {
            e7.l item = new e7.l();
            throw item;
        }
        return customValue;
    }

    public final boolean f0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final String g(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.g((Object) customValue, "customValue");
        int[] array = com.adguard.android.management.filtering.b$c$a.a;
        int value = ((Enum) stealthModeLevel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
            String text = defaultFilteringSettings.getHiddenIp();
            kotlin.jvm.internal.p.f((Object) text, "getHiddenIp(...)");
            return text;
        }
        if (value2 == 2) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings2 = this.d;
            String text2 = defaultFilteringSettings2.getHiddenIp();
            kotlin.jvm.internal.p.f((Object) text2, "getHiddenIp(...)");
            return text2;
        }
        if (value2 == 3) {
            com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings3 = this.d;
            String text3 = defaultFilteringSettings3.getHiddenIp();
            kotlin.jvm.internal.p.f((Object) text3, "getHiddenIp(...)");
            return text3;
        }
        if (value2 != 4) {
            e7.l item = new e7.l();
            throw item;
        }
        return customValue;
    }

    public final boolean g0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final String h(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.g((Object) customValue, "customValue");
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
            e7.l item = new e7.l();
            throw item;
        }
        return customValue;
    }

    public final boolean h0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final String i(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, String customValue) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
        kotlin.jvm.internal.p.g((Object) customValue, "customValue");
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
            e7.l item = new e7.l();
            throw item;
        }
        return customValue;
    }

    public final boolean i0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean j(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final int j0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return value;
    }

    public final boolean k(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean k0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final int l(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return value;
    }

    public final boolean l0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean m() {
        return true;
    }

    public final boolean m0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final java.util.List n() {
        return f7.q.m();
    }

    public final boolean n0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final boolean o() {
        return true;
    }

    public final boolean o0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final String p() {
        return "";
    }

    public final boolean p0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return flag;
    }

    public final java.util.Set q() {
        return f7.V.d();
    }

    public final int q0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return value;
    }

    public final boolean r() {
        return false;
    }

    public final int r0(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, int value) {
        kotlin.jvm.internal.p.g((Object) stealthModeLevel, "stealthModeLevel");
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
            e7.l item = new e7.l();
            throw item;
        }
        return value;
    }

    public final boolean s() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.a(stealthModeLevel, false);
    }

    public final boolean t() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.b(stealthModeLevel, false);
    }

    public final boolean u() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.c(stealthModeLevel, false);
    }

    public final boolean v() {
        return true;
    }

    public final long w() {
        return 0L;
    }

    public final boolean x() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        return this.d(stealthModeLevel, true);
    }

    public final int y() {
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        int value = defaultFilteringSettings.getDefaultChSplitFragmentSize();
        return this.e(stealthModeLevel, value);
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy z() {
        com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion companion = com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.d;
        com.adguard.corelibs.proxy.SplitStrategy splitStrategy = defaultFilteringSettings.getDefaultChSplitStrategy();
        kotlin.jvm.internal.p.f((Object) splitStrategy, "getDefaultChSplitStrategy(...)");
        return companion.toClientHelloSplitStrategy(splitStrategy);
    }
}
