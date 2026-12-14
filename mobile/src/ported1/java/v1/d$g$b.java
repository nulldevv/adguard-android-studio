package v1;

/** BaseRespawnConfigurator.kt */
public final class d$g$b extends kotlin.jvm.internal.r implements t7.a {
    public final v1.d e;

    public d$g$b(v1.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        v1.d item = this.e;
        com.adguard.corelibs.CoreLibs.Versions versions = com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        kotlin.jvm.internal.p.f((Object) versions, "getCoreLibsVersions(...)");
        String text = v1.d.G(item, versions);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoreLibs versions: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
