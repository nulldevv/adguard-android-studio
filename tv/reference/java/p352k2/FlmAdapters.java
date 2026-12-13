package p352k2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.flm.FlmAdapter;
import com.adguard.flm.FlmAdapterFactory;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k2.d, reason: use source file name */
/* JADX INFO: compiled from: FlmAdapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000e\u0010\r¨\u0006\u0011"}, m19802d2 = {"Lk2/d;", "Ljava/lang/AutoCloseable;", "Lcom/adguard/flm/FlmAdapter;", "standard", "dns", "<init>", "(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V", "Lm6/E;", "close", "()V", "e", "Lcom/adguard/flm/FlmAdapter;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/flm/FlmAdapter;", "f", "j", "a", "adguard_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmAdapters implements AutoCloseable {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FlmAdapter standard;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FlmAdapter dns;

    /* JADX INFO: renamed from: k2.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FlmAdapters.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lk2/d$a;", "", "<init>", "()V", "Lk2/e;", "configFactory", "Lk2/d;", "a", "(Lk2/e;)Lk2/d;", "adguard_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FlmAdapters m19224a(FlmConfigurationFactory configFactory) {
            Intrinsics.m19859f(configFactory, "configFactory");
            FlmAdapterFactory flmAdapterFactory = FlmAdapterFactory.INSTANCE;
            FlmAdapter flmAdapterCreate = flmAdapterFactory.create(configFactory.m19226b());
            if (flmAdapterCreate == null) {
                throw new IllegalStateException("Failed to create standard FlmAdapter".toString());
            }
            try {
                FlmAdapter flmAdapterCreate2 = flmAdapterFactory.create(configFactory.m19225a());
                if (flmAdapterCreate2 != null) {
                    return new FlmAdapters(flmAdapterCreate, flmAdapterCreate2);
                }
                throw new IllegalStateException("Failed to create DNS FlmAdapter".toString());
            } catch (Throwable th) {
                try {
                    Result2.Companion companion = Result2.INSTANCE;
                    flmAdapterCreate.close();
                    Result2.m21612a(Unit.f18551a);
                } catch (Throwable th2) {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    Result2.m21612a(Result3.m21616a(th2));
                }
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FlmAdapters(FlmAdapter standard, FlmAdapter dns) {
        Intrinsics.m19859f(standard, "standard");
        Intrinsics.m19859f(dns, "dns");
        this.standard = standard;
        this.dns = dns;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        try {
            this.standard.close();
        } finally {
            this.dns.close();
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FlmAdapter getDns() {
        return this.dns;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final FlmAdapter getStandard() {
        return this.standard;
    }
}
