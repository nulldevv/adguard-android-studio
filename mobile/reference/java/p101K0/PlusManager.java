package p101K0;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p287c0.PlusSettingsImpexParamsApplier;
import p287c0.PlusSettingsImpexParamsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: K0.a, reason: use source file name */
/* JADX INFO: compiled from: PlusManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u001f !\"J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006#"}, m34209d2 = {"LK0/a;", "Lc0/c;", "Lc0/b;", "LN0/k;", "cb", "()LN0/k;", "LK0/a$a;", "cacheStrategy", "LK0/a$e;", "retryStrategy", "l7", "(LK0/a$a;LK0/a$e;)LN0/k;", "", Action.KEY_ATTRIBUTE, "LN0/f;", "Y1", "(Ljava/lang/String;)LN0/f;", "V4", "LK0/c;", "plusSettings", "Le7/E;", "z6", "(LK0/c;)V", "", "id", "Ha", "(I)V", "LK0/a$d;", "listener", "x9", "(LK0/a$d;)V", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PlusManager extends PlusSettingsImpexParamsProvider, PlusSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: K0.a$a */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LK0/a$a;", "", "<init>", "()V", "a", "b", "LK0/a$a$a;", "LK0/a$a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: K0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LK0/a$a$a;", "LK0/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class C10938a extends a {

            /* JADX INFO: renamed from: a */
            public static final C10938a f5926a = new C10938a();

            public C10938a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C10938a);
            }

            public int hashCode() {
                return -919482804;
            }

            public String toString() {
                return "Default";
            }
        }

        /* JADX INFO: renamed from: K0.a$a$b */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LK0/a$a$b;", "LK0/a$a;", "<init>", "()V", "a", "b", "LK0/a$a$b$a;", "LK0/a$a$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class b extends a {

            /* JADX INFO: renamed from: K0.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusManager.kt */
            @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LK0/a$a$b$a;", "LK0/a$a$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final /* data */ class C10939a extends b {

                /* JADX INFO: renamed from: a */
                public static final C10939a f5927a = new C10939a();

                public C10939a() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C10939a);
                }

                public int hashCode() {
                    return -644069596;
                }

                public String toString() {
                    return "IgnoreUnknown";
                }
            }

            /* JADX INFO: renamed from: K0.a$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusManager.kt */
            @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LK0/a$a$b$b;", "LK0/a$a$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final /* data */ class C10940b extends b {

                /* JADX INFO: renamed from: a */
                public static final C10940b f5928a = new C10940b();

                public C10940b() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C10940b);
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

    /* JADX INFO: renamed from: K0.a$b */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ PlusState m7019a(PlusManager plusManager, a aVar, e eVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrFetchState");
            }
            if ((i10 & 1) != 0) {
                aVar = a.C10938a.f5926a;
            }
            if ((i10 & 2) != 0) {
                eVar = e.b.f5931b;
            }
            return plusManager.mo7016l7(aVar, eVar);
        }
    }

    /* JADX INFO: renamed from: K0.a$c */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LK0/a$c;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a */
        public static final c f5929a = new c();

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

    /* JADX INFO: renamed from: K0.a$d */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LK0/a$d;", "", "Le7/E;", "z", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface d {
        /* JADX INFO: renamed from: z */
        void mo7020z();
    }

    /* JADX INFO: renamed from: K0.a$e */
    /* JADX INFO: compiled from: PlusManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m34209d2 = {"LK0/a$e;", "", "<init>", "()V", "a", "b", "c", "LK0/a$e$b;", "LK0/a$e$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class e {

        /* JADX INFO: renamed from: K0.a$e$b */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LK0/a$e$b;", "LK0/a$e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends e {

            /* JADX INFO: renamed from: b */
            public static final b f5931b = new b();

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

        /* JADX INFO: renamed from: K0.a$e$c, reason: from toString */
        /* JADX INFO: compiled from: PlusManager.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\n¨\u0006\u0013"}, m34209d2 = {"LK0/a$e$c;", "LK0/a$e;", "", "retryCount", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

            public Retry(int i10) {
                super(null);
                this.retryCount = i10;
            }

            public /* synthetic */ Retry(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? 1 : i10);
            }
        }

        public e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Ha */
    void mo7012Ha(int id);

    /* JADX INFO: renamed from: V4 */
    PlusState mo7013V4();

    /* JADX INFO: renamed from: Y1 */
    LicenseActivationState mo7014Y1(String key);

    /* JADX INFO: renamed from: cb */
    PlusState mo7015cb();

    /* JADX INFO: renamed from: l7 */
    PlusState mo7016l7(a cacheStrategy, e retryStrategy);

    /* JADX INFO: renamed from: x9 */
    void mo7017x9(d listener);

    /* JADX INFO: renamed from: z6 */
    void mo7018z6(PlusSettings plusSettings);
}
