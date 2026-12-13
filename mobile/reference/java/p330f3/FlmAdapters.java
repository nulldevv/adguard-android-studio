package p330f3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.flm.FlmAdapter;
import com.adguard.flm.FlmAdapterFactory;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f3.d, reason: use source file name */
/* JADX INFO: compiled from: FlmAdapters.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000e\u0010\r¨\u0006\u0011"}, m34209d2 = {"Lf3/d;", "Ljava/lang/AutoCloseable;", "Lcom/adguard/flm/FlmAdapter;", "standard", "dns", "<init>", "(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V", "Le7/E;", "close", "()V", "e", "Lcom/adguard/flm/FlmAdapter;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/flm/FlmAdapter;", "f", "j", "a", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmAdapters implements AutoCloseable {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FlmAdapter standard;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FlmAdapter dns;

    /* JADX INFO: renamed from: f3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FlmAdapters.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lf3/d$a;", "", "<init>", "()V", "Lf3/e;", "configFactory", "Lf3/d;", "a", "(Lf3/e;)Lf3/d;", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FlmAdapters m28157a(FlmConfigurationFactory configFactory) {
            Intrinsics3.m34267g(configFactory, "configFactory");
            FlmAdapterFactory flmAdapterFactory = FlmAdapterFactory.INSTANCE;
            FlmAdapter flmAdapterCreate = flmAdapterFactory.create(configFactory.m28159b());
            if (flmAdapterCreate == null) {
                throw new IllegalStateException("Failed to create standard FlmAdapter".toString());
            }
            try {
                FlmAdapter flmAdapterCreate2 = flmAdapterFactory.create(configFactory.m28158a());
                if (flmAdapterCreate2 != null) {
                    return new FlmAdapters(flmAdapterCreate, flmAdapterCreate2);
                }
                throw new IllegalStateException("Failed to create DNS FlmAdapter".toString());
            } catch (Throwable th) {
                try {
                    Result2.Companion companion = Result2.INSTANCE;
                    flmAdapterCreate.close();
                    Result2.m27668a(Unit.f31232a);
                } catch (Throwable th2) {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    Result2.m27668a(Result3.m27672a(th2));
                }
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FlmAdapters(FlmAdapter standard, FlmAdapter dns) {
        Intrinsics3.m34267g(standard, "standard");
        Intrinsics3.m34267g(dns, "dns");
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
