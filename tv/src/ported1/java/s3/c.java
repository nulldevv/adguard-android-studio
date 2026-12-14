package s3;

/** LoggerConfiguratorStorageCommonImpl.kt */
public abstract class c implements s3.a {
    public final s3.d a;

    public c(s3.d pfsAdapter) {
        kotlin.jvm.internal.p.f((Object) pfsAdapter, "pfsAdapter");
        this.a = pfsAdapter;
    }

    public o3.c a() {
        s3.d item = this.a;
        return item.a();
    }

    public String b() {
        o3.c item = this.a();
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("/journal.log");
        return stringBuilder.toString();
    }
}
