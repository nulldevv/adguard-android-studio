package p037E0;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p064H0.LicenseActivationState;
import p064H0.PlusState;
import p216Y.PlusSettingsImpexParamsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E0.a, reason: use source file name */
/* JADX INFO: compiled from: PlusManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u001b\u001c\u001d\u001eJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, m19802d2 = {"LE0/a;", "LY/b;", "", "LH0/i;", "L1", "()LH0/i;", "LE0/a$a;", "cacheStrategy", "LE0/a$e;", "retryStrategy", "Y0", "(LE0/a$a;LE0/a$e;)LH0/i;", "", Action.KEY_ATTRIBUTE, "LH0/d;", "O", "(Ljava/lang/String;)LH0/d;", "B0", "", "id", "Lm6/E;", "H1", "(I)V", "LE0/a$d;", "listener", "Z0", "(LE0/a$d;)V", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PlusManager extends PlusSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: E0.a$a */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"LE0/a$a;", "", "<init>", "()V", "a", "b", "LE0/a$a$a;", "LE0/a$a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: E0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LE0/a$a$a;", "LE0/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7662a extends a {

            /* JADX INFO: renamed from: a */
            public static final C7662a f922a = new C7662a();

            public C7662a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7662a);
            }

            public int hashCode() {
                return -919482804;
            }

            public String toString() {
                return "Default";
            }
        }

        /* JADX INFO: renamed from: E0.a$a$b */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"LE0/a$a$b;", "LE0/a$a;", "<init>", "()V", "a", "b", "LE0/a$a$b$a;", "LE0/a$a$b$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static abstract class b extends a {

            /* JADX INFO: renamed from: E0.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusManager.kt */
            @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LE0/a$a$b$a;", "LE0/a$a$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class C7663a extends b {

                /* JADX INFO: renamed from: a */
                public static final C7663a f923a = new C7663a();

                public C7663a() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C7663a);
                }

                public int hashCode() {
                    return -644069596;
                }

                public String toString() {
                    return "IgnoreUnknown";
                }
            }

            /* JADX INFO: renamed from: E0.a$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusManager.kt */
            @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LE0/a$a$b$b;", "LE0/a$a$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class C7664b extends b {

                /* JADX INFO: renamed from: a */
                public static final C7664b f924a = new C7664b();

                public C7664b() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C7664b);
                }

                public int hashCode() {
                    return -1174672208;
                }

                public String toString() {
                    return "WithUnknown";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public b() {
                super(null);
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E0.a$b */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ PlusState m1113a(PlusManager plusManager, a aVar, e eVar, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrFetchState");
            }
            if ((i9 & 1) != 0) {
                aVar = a.C7662a.f922a;
            }
            if ((i9 & 2) != 0) {
                eVar = e.b.f927b;
            }
            return plusManager.mo1111Y0(aVar, eVar);
        }
    }

    /* JADX INFO: renamed from: E0.a$c */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LE0/a$c;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a */
        public static final c f925a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -347361777;
        }

        public String toString() {
            return "FailedResetLicenseEvent";
        }
    }

    /* JADX INFO: renamed from: E0.a$d */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"LE0/a$d;", "", "Lm6/E;", "z0", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface d {
        /* JADX INFO: renamed from: z0 */
        void mo1114z0();
    }

    /* JADX INFO: renamed from: E0.a$e */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m19802d2 = {"LE0/a$e;", "", "<init>", "()V", "a", "b", "c", "LE0/a$e$b;", "LE0/a$e$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class e {

        /* JADX INFO: renamed from: E0.a$e$b */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LE0/a$e$b;", "LE0/a$e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends e {

            /* JADX INFO: renamed from: b */
            public static final b f927b = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 438583816;
            }

            public String toString() {
                return "NoRetry";
            }
        }

        /* JADX INFO: renamed from: E0.a$e$c, reason: from toString */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\n¨\u0006\u0013"}, m19802d2 = {"LE0/a$e$c;", "LE0/a$e;", "", "retryCount", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Retry extends e {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int retryCount;

            public Retry() {
                this(0, 1, null);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getRetryCount() {
                return this.retryCount;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Retry) && this.retryCount == ((Retry) other).retryCount;
            }

            public int hashCode() {
                return Integer.hashCode(this.retryCount);
            }

            public String toString() {
                return "Retry(retryCount=" + this.retryCount + ")";
            }

            public Retry(int i9) {
                super(null);
                this.retryCount = i9;
            }

            public /* synthetic */ Retry(int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? 1 : i9);
            }
        }

        public e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: B0 */
    PlusState mo1107B0();

    /* JADX INFO: renamed from: H1 */
    void mo1108H1(int id);

    /* JADX INFO: renamed from: L1 */
    PlusState mo1109L1();

    /* JADX INFO: renamed from: O */
    LicenseActivationState mo1110O(String key);

    /* JADX INFO: renamed from: Y0 */
    PlusState mo1111Y0(a cacheStrategy, e retryStrategy);

    /* JADX INFO: renamed from: Z0 */
    void mo1112Z0(d listener);
}
