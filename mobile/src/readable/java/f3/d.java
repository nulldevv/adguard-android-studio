package f3;

import com.adguard.flm.FlmAdapter;
import f3.d$a;
import kotlin.jvm.internal.p;

/** FlmAdapters.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0011"},
    d2 = {"Lf3/d;", "Ljava/lang/AutoCloseable;", "Lcom/adguard/flm/FlmAdapter;", "standard", "dns", "<init>", "(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V", "Le7/E;", "close", "()V", "standard", "Lcom/adguard/flm/FlmAdapter;", "i", "()Lcom/adguard/flm/FlmAdapter;", "f", "j", "a", "adguard_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d implements AutoCloseable {
    public static final d$a j = new d$a(null);
    public final FlmAdapter standard;
    public final FlmAdapter i;

    public d(FlmAdapter standard, FlmAdapter dns) {
        p.g(standard, "standard");
        p.g(dns, "dns");
        this.standard = standard;
        this.i = dns;
    }

    public void close() throws java.lang.Exception {
        try {
            this.standard.close();
        } finally {
            this.i.close();
        }
    }

    public final FlmAdapter f() {
        return this.i;
    }

    public final FlmAdapter i() {
        return this.standard;
    }
}
