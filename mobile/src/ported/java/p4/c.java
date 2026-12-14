package p4;

/** LoggerConfiguratorStorageCommonImpl.kt */
public abstract class c implements p4.a {
    public final p4.d a;

    public c(p4.d pfsAdapter) {
        kotlin.jvm.internal.p.g((Object) pfsAdapter, "pfsAdapter");
        this.a = pfsAdapter;
    }

    public l4.e a() {
        p4.d item = this.a;
        return item.a();
    }

    public String b() {
        l4.e item = this.a();
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("/journal.log");
        return stringBuilder.toString();
    }
}
