package m1;

/** BaseRespawnConfigurator.kt */
public final class d$g$b extends kotlin.jvm.internal.r implements B6.a {
    public final m1.d e;

    public d$g$b(m1.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        m1.d item = this.e;
        com.adguard.corelibs.CoreLibs.Versions versions = com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        kotlin.jvm.internal.p.e((Object) versions, "getCoreLibsVersions(...)");
        String text = m1.d.G(item, versions);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoreLibs versions: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
