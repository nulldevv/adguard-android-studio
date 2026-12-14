package S0;

/** ProtectionSettingsManagerImpl.kt */
public final class d$f$a extends kotlin.jvm.internal.r implements B6.a {
    public final java.util.List e;

    public d$f$a(java.util.List list) {
        super(0);
        this.e = list;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        java.util.List list = this.e;
        com.adguard.corelibs.CoreLibs.DeveloperModeFlag developerModeFlag = com.adguard.corelibs.CoreLibs.DeveloperModeFlag.PAGE_DEBUG_COMMENTS;
        boolean flag = list.contains((Object) developerModeFlag);
        String text = String.valueOf(flag);
        String[] array = new String[] {"Page debug comments", text};
        return n6.q.p((Object[]) array);
    }
}
