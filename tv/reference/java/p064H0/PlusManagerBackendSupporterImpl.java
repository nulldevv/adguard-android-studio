package p064H0;

import android.content.Context;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import p003A2.HttpResponseExtensions;
import p014B4.Localization;
import p046F0.LicenseKeyStatus;
import p046F0.MobileLicenseType;
import p046F0.MobileStatus;
import p046F0.MobileStatusResponse;
import p046F0.SubscriptionStatusResponse;
import p137P1.ActivationStrategy;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p174T2.HttpResponseJsonResult;
import p181U0.SettingsManager;
import p201W2.PackageManagerWrapper;
import p238a3.JsonSerializer2;
import p282d2.AndroidUtils;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p431s1.Links;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H0.f, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 #2\u00020\u0001:\u0001\u0018B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010\"J\u0019\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010\"J\u0019\u0010'\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010\"J\u0019\u0010(\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010\"J#\u0010*\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020-*\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00102\u001a\u000201*\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u000204*\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\u000207*\u00020\u001dH\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006F"}, m19802d2 = {"LH0/f;", "LH0/e;", "Ls1/h;", "links", "LU0/a;", "settingsManager", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LB4/f;", "localization", "LH0/a;", "activeProtectionState", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "<init>", "(Ls1/h;LU0/a;Landroid/content/Context;LB4/f;LH0/a;LT2/a;La3/c;)V", "", "licenseKey", "LH0/d;", "O", "(Ljava/lang/String;)LH0/d;", "LH0/i;", "a", "(Ljava/lang/String;)LH0/i;", "", "b", "()Z", "LF0/f;", "q", "(Ljava/lang/String;)LF0/f;", "response", IntegerTokenConverter.CONVERTER_KEY, "(LF0/f;)LH0/i;", "h", "k", "l", "p", "o", "m", "currentLicenseKey", "n", "(LF0/f;Ljava/lang/String;)LH0/i;", "LF0/d;", "LH0/i$r;", "t", "(LF0/d;)LH0/i$r;", "LF0/g$b;", "LH0/i$q;", "s", "(LF0/g$b;)LH0/i$q;", "LH0/i$m;", "r", "(LF0/d;)LH0/i$m;", "LH0/i$l;", "j", "(LF0/f;)LH0/i$l;", "Ls1/h;", "LU0/a;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LB4/f;", "e", "LH0/a;", "f", "LT2/a;", "g", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusManagerBackendSupporterImpl implements PlusManagerBackendSupporter {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f1715i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PlusManagerBackendSupporterImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ActiveProtectionState activeProtectionState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: H0.f$b */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1723a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1724b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f1725c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f1726d;

        static {
            int[] iArr = new int[MobileStatus.values().length];
            try {
                iArr[MobileStatus.Expired.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MobileStatus.Trial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MobileStatus.Premium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MobileStatus.Free.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MobileStatus.Error.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1723a = iArr;
            int[] iArr2 = new int[LicenseKeyStatus.values().length];
            try {
                iArr2[LicenseKeyStatus.Blocked.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LicenseKeyStatus.NotExists.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LicenseKeyStatus.Expired.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[LicenseKeyStatus.MaxComputersExceed.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[LicenseKeyStatus.Valid.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f1724b = iArr2;
            int[] iArr3 = new int[MobileLicenseType.values().length];
            try {
                iArr3[MobileLicenseType.Personal.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[MobileLicenseType.Family.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[MobileLicenseType.Standard.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[MobileLicenseType.Beta.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[MobileLicenseType.Bonus.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            f1725c = iArr3;
            int[] iArr4 = new int[SubscriptionStatusResponse.b.values().length];
            try {
                iArr4[SubscriptionStatusResponse.b.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[SubscriptionStatusResponse.b.Yearly.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            f1726d = iArr4;
        }
    }

    /* JADX INFO: renamed from: H0.f$c */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1728i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f1729j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i9, String str) {
            super(1);
            this.f1728i = i9;
            this.f1729j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m2081a(HttpRequestBuilder post) {
            Intrinsics.m19859f(post, "$this$post");
            post.m6255e(PlusManagerBackendSupporterImpl.this.links.mo15055C());
            post.m6259i(this.f1728i);
            post.m6253c(this.f1728i);
            post.m6257g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo6427A0());
            post.m6257g("license_key", this.f1729j);
            post.m6257g("locale", PlusManagerBackendSupporterImpl.this.localization.m369a().m368c());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m2081a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.f$d */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1731i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f1732j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Void f1733k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Void f1734l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i9, String str, Void r9, Void r10) {
            super(1);
            this.f1731i = i9;
            this.f1732j = str;
            this.f1733k = r9;
            this.f1734l = r10;
        }

        /* JADX INFO: renamed from: a */
        public final void m2082a(HttpRequestBuilder post) {
            Intrinsics.m19859f(post, "$this$post");
            post.m6255e(PlusManagerBackendSupporterImpl.this.links.mo15055C());
            post.m6259i(this.f1731i);
            post.m6253c(this.f1731i);
            post.m6257g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo6427A0());
            PackageInfo packageInfoM7313e = PackageManagerWrapper.f6089a.m7313e(PlusManagerBackendSupporterImpl.this.context);
            post.m6257g("app_version", packageInfoM7313e != null ? packageInfoM7313e.versionName : null);
            post.m6257g("license_key", this.f1732j);
            post.m6257g("locale", PlusManagerBackendSupporterImpl.this.localization.m369a().m368c());
            post.m6257g("purchase_token", (String) this.f1733k);
            post.m6257g("store_name", (String) this.f1734l);
            post.m6257g("webmaster_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo6434N1());
            Integer numMo6435P = PlusManagerBackendSupporterImpl.this.settingsManager.mo6435P();
            post.m6257g("coupon_id", numMo6435P != null ? numMo6435P.toString() : null);
            post.m6257g("device_name", AndroidUtils.f12103a.m14317a());
            post.m6257g("send_tech_interaction_data", String.valueOf(PlusManagerBackendSupporterImpl.this.settingsManager.mo6455m()));
            post.m6257g("send_crash_reports", String.valueOf(PlusManagerBackendSupporterImpl.this.settingsManager.mo6450f()));
            Boolean isEnabled = PlusManagerBackendSupporterImpl.this.activeProtectionState.getIsEnabled();
            if (isEnabled != null) {
                post.m6257g("active_protection_enabled", String.valueOf(isEnabled.booleanValue()));
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m2082a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.f$e */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m2083a(HttpRequestBuilder post) {
            Intrinsics.m19859f(post, "$this$post");
            post.m6257g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo6427A0());
            post.m6255e(PlusManagerBackendSupporterImpl.this.links.mo15055C());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m2083a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    public PlusManagerBackendSupporterImpl(Links links, SettingsManager settingsManager, Context context, Localization localization, ActiveProtectionState activeProtectionState, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(activeProtectionState, "activeProtectionState");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.links = links;
        this.settingsManager = settingsManager;
        this.context = context;
        this.localization = localization;
        this.activeProtectionState = activeProtectionState;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p064H0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: O */
    public LicenseActivationState mo2060O(String licenseKey) {
        Intrinsics.m19859f(licenseKey, "licenseKey");
        HttpResponse httpResponseMo6221b = this.httpClient.mo6221b(this.links.mo15062c(), new c(2000, licenseKey));
        HttpResponseExtensions.m92a(httpResponseMo6221b, f1715i);
        MobileStatusResponse mobileStatusResponse = (MobileStatusResponse) HttpResponseJsonResult.m6282a(httpResponseMo6221b, MobileStatusResponse.INSTANCE, this.jsonSerializer);
        if (mobileStatusResponse == null) {
            return LicenseActivationState.f.f1713a;
        }
        MobileStatus status = mobileStatusResponse.getStatus();
        int i9 = status == null ? -1 : b.f1723a[status.ordinal()];
        if (i9 == -1) {
            return LicenseActivationState.f.f1713a;
        }
        if (i9 == 1) {
            return new LicenseActivationState.LicenseExpired(licenseKey);
        }
        if (i9 == 2) {
            return new LicenseActivationState.Success(ActivationStrategy.Trial);
        }
        if (i9 == 3) {
            return new LicenseActivationState.Success(mobileStatusResponse.getTrial() ? ActivationStrategy.Trial : ActivationStrategy.License);
        }
        LicenseKeyStatus licenseKeyStatus = mobileStatusResponse.getLicenseKeyStatus();
        int i10 = licenseKeyStatus != null ? b.f1724b[licenseKeyStatus.ordinal()] : -1;
        if (i10 == 1) {
            return new LicenseActivationState.LicenseBlocked(licenseKey);
        }
        if (i10 == 2) {
            return LicenseActivationState.d.f1711a;
        }
        if (i10 != 3) {
            return i10 != 4 ? LicenseActivationState.f.f1713a : new LicenseActivationState.LicenseMaxedOut(licenseKey);
        }
        return new LicenseActivationState.LicenseExpired(licenseKey);
    }

    @Override // p064H0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: a */
    public PlusState mo2061a(String licenseKey) {
        MobileStatusResponse mobileStatusResponseM2077q = m2077q(licenseKey);
        if (mobileStatusResponseM2077q == null) {
            PlusState.t tVar = PlusState.t.f1854e;
            f1715i.debug("The Backend response is null, let's provide the Unknown Plus state");
            return tVar;
        }
        if (mobileStatusResponseM2077q.getStatus() == MobileStatus.Error || mobileStatusResponseM2077q.getLicenseKeyStatus() == LicenseKeyStatus.Blocked) {
            PlusState plusStateM2071k = m2071k(mobileStatusResponseM2077q);
            if (plusStateM2071k != null) {
                return plusStateM2071k;
            }
            PlusState plusStateM2072l = m2072l(mobileStatusResponseM2077q);
            return plusStateM2072l == null ? m2073m(mobileStatusResponseM2077q) : plusStateM2072l;
        }
        PlusState plusStateM2076p = m2076p(mobileStatusResponseM2077q);
        if (plusStateM2076p != null) {
            return plusStateM2076p;
        }
        PlusState plusStateM2075o = m2075o(mobileStatusResponseM2077q);
        if (plusStateM2075o != null) {
            return plusStateM2075o;
        }
        PlusState plusStateM2074n = m2074n(mobileStatusResponseM2077q, licenseKey);
        if (plusStateM2074n != null) {
            return plusStateM2074n;
        }
        if (mobileStatusResponseM2077q.getStatus() == MobileStatus.Trial || mobileStatusResponseM2077q.getTrial()) {
            return new PlusState.Trial(mobileStatusResponseM2077q.getLicenseKey(), mobileStatusResponseM2077q.getExpirationDate(), mobileStatusResponseM2077q.getLicenseKeyOwner(), mobileStatusResponseM2077q.getExtTrialInfo(), mobileStatusResponseM2077q.getLicenseDevicesCount(), mobileStatusResponseM2077q.getLicenseMaxDevicesCount());
        }
        if (mobileStatusResponseM2077q.getStatus() != MobileStatus.Premium) {
            return new PlusState.Free(mobileStatusResponseM2077q.getLicenseKey(), mobileStatusResponseM2077q.getExtTrialInfo());
        }
        PlusState plusStateM2069i = m2069i(mobileStatusResponseM2077q);
        return plusStateM2069i == null ? m2068h(mobileStatusResponseM2077q) : plusStateM2069i;
    }

    @Override // p064H0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: b */
    public boolean mo2062b() {
        Integer numValueOf = Integer.valueOf(this.httpClient.mo6221b(this.links.mo15085z(), new e()).getStatusCode());
        if (numValueOf.intValue() != 200) {
            numValueOf = null;
        }
        return numValueOf != null;
    }

    /* JADX INFO: renamed from: h */
    public final PlusState m2068h(MobileStatusResponse response) {
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PaidLicense(licenseKey, m2078r(response.getLicenseType()), m2070j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive the license key and can't inflate the 'Paid license' plus state. Let's provide a 'Free' plus state");
        return free;
    }

    /* JADX INFO: renamed from: i */
    public final PlusState m2069i(MobileStatusResponse response) {
        SubscriptionStatusResponse.b duration;
        Date expirationDate;
        if (response.getLifetime() || response.getSubscriptionStatusResponse() == null || response.getSubscriptionStatusResponse().getStatus() != SubscriptionStatusResponse.c.Active || (duration = response.getSubscriptionStatusResponse().getDuration()) == null || (expirationDate = response.getExpirationDate()) == null) {
            return null;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PaidSubscription(licenseKey, m2080t(response.getLicenseType()), m2079s(duration), m2070j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), expirationDate, response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive the license key and can't inflate the 'Paid Subscription' plus state. Let's provide a 'Free' plus state");
        return free;
    }

    /* JADX INFO: renamed from: j */
    public final PlusState.l m2070j(MobileStatusResponse mobileStatusResponse) {
        PlusState.l withExpirationDate;
        if (mobileStatusResponse.getLifetime()) {
            return PlusState.l.a.f1818e;
        }
        SubscriptionStatusResponse subscriptionStatusResponse = mobileStatusResponse.getSubscriptionStatusResponse();
        if ((subscriptionStatusResponse != null ? subscriptionStatusResponse.getNextBillDate() : null) != null) {
            withExpirationDate = new PlusState.l.WithNextBillingDate(mobileStatusResponse.getSubscriptionStatusResponse().getNextBillDate());
        } else {
            if (mobileStatusResponse.getExpirationDate() == null) {
                PlusState.l.b bVar = PlusState.l.b.f1820e;
                f1715i.warn("We received a license without expiration. Let's call it 'Unknown'");
                return bVar;
            }
            withExpirationDate = new PlusState.l.WithExpirationDate(mobileStatusResponse.getExpirationDate());
        }
        return withExpirationDate;
    }

    /* JADX INFO: renamed from: k */
    public final PlusState m2071k(MobileStatusResponse response) {
        if (response.getStatus() == MobileStatus.Error && response.getLicenseKeyStatus() == LicenseKeyStatus.Blocked && response.getLicenseKey() == null) {
            return PlusState.a.f1780e;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final PlusState m2072l(MobileStatusResponse response) {
        if (response.getStatus() != MobileStatus.Error || response.getLicenseKeyStatus() != LicenseKeyStatus.Blocked || response.getLicenseKey() == null || response.getTrial()) {
            return null;
        }
        MobileLicenseType licenseType = response.getLicenseType();
        if (licenseType != null) {
            return new PlusState.BlockedLicense(response.getLicenseKey(), m2078r(licenseType), m2070j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive license type and can't inflate 'Blocked license' plus state. Let's provide a 'Free' state");
        return free;
    }

    /* JADX INFO: renamed from: m */
    public final PlusState m2073m(MobileStatusResponse response) {
        if (response.getStatus() != MobileStatus.Error || response.getLicenseKeyStatus() != LicenseKeyStatus.Blocked || !response.getTrial()) {
            return null;
        }
        if (response.getLicenseType() != null) {
            return new PlusState.BlockedTrial(response.getLicenseKey(), response.getExpirationDate(), response.getLicenseKeyOwner(), response.getExtTrialInfo(), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive license type and can't inflate 'Blocked trial' plus state. Let's provide a 'Free' state");
        return free;
    }

    /* JADX INFO: renamed from: n */
    public final PlusState m2074n(MobileStatusResponse response, String currentLicenseKey) {
        if (response.getStatus() != MobileStatus.Expired && response.getStatus() != MobileStatus.Error) {
            return null;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            currentLicenseKey = licenseKey;
        } else if (currentLicenseKey == null) {
            PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
            f1715i.warn("We didn't receive the license key and can't inflate the 'Expired license' plus state. Let's provide a 'Free' plus state");
            return free;
        }
        if (response.getExpirationDate() != null) {
            return new PlusState.ExpiredLicense(currentLicenseKey, m2078r(response.getLicenseType()), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), m2070j(response), response.getLicenseKeyOwner());
        }
        PlusState.Free free2 = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive the expiration date and can't inflate the 'Expired license' plus state. Let's provide a 'Free' plus state");
        return free2;
    }

    /* JADX INFO: renamed from: o */
    public final PlusState m2075o(MobileStatusResponse response) {
        if (response.getStatus() == MobileStatus.Expired && response.getTrial()) {
            return new PlusState.ExpiredTrial(response.getLicenseKey(), response.getExpirationDate(), response.getLicenseKeyOwner(), response.getExtTrialInfo(), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount());
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final PlusState m2076p(MobileStatusResponse response) {
        SubscriptionStatusResponse subscriptionStatusResponse = response.getSubscriptionStatusResponse();
        if ((subscriptionStatusResponse != null ? subscriptionStatusResponse.getStatus() : null) != SubscriptionStatusResponse.c.PastDue) {
            return null;
        }
        SubscriptionStatusResponse.b duration = response.getSubscriptionStatusResponse().getDuration();
        if (duration == null) {
            PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
            f1715i.warn("We didn't receive the subscription duration and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
            return free;
        }
        Date nextBillDate = response.getSubscriptionStatusResponse().getNextBillDate();
        if (nextBillDate == null) {
            PlusState.Free free2 = new PlusState.Free(null, response.getExtTrialInfo());
            f1715i.warn("We didn't receive the subscription's expiration date and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
            return free2;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PastDueSubscription(licenseKey, m2080t(response.getLicenseType()), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), nextBillDate, m2079s(duration), m2070j(response), response.getLicenseKeyOwner());
        }
        PlusState.Free free3 = new PlusState.Free(null, response.getExtTrialInfo());
        f1715i.warn("We didn't receive the license key and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
        return free3;
    }

    /* JADX INFO: renamed from: q */
    public final MobileStatusResponse m2077q(String licenseKey) {
        HttpResponse httpResponseMo6221b = this.httpClient.mo6221b(this.links.mo15071l(), new d(2000, licenseKey, null, null));
        HttpResponseExtensions.m92a(httpResponseMo6221b, f1715i);
        return (MobileStatusResponse) HttpResponseJsonResult.m6282a(httpResponseMo6221b, MobileStatusResponse.INSTANCE, this.jsonSerializer);
    }

    /* JADX INFO: renamed from: r */
    public final PlusState.m m2078r(MobileLicenseType mobileLicenseType) {
        int i9 = mobileLicenseType == null ? -1 : b.f1725c[mobileLicenseType.ordinal()];
        if (i9 == 1) {
            return PlusState.m.Personal;
        }
        if (i9 == 2) {
            return PlusState.m.Family;
        }
        if (i9 == 3) {
            return PlusState.m.Standard;
        }
        if (i9 != 4) {
            return i9 != 5 ? PlusState.m.Custom : PlusState.m.Bonus;
        }
        return PlusState.m.Beta;
    }

    /* JADX INFO: renamed from: s */
    public final PlusState.q m2079s(SubscriptionStatusResponse.b bVar) {
        int i9 = b.f1726d[bVar.ordinal()];
        if (i9 == 1) {
            return PlusState.q.Monthly;
        }
        if (i9 == 2) {
            return PlusState.q.Yearly;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final PlusState.r m2080t(MobileLicenseType mobileLicenseType) {
        int i9 = mobileLicenseType == null ? -1 : b.f1725c[mobileLicenseType.ordinal()];
        if (i9 == 1) {
            return PlusState.r.Personal;
        }
        if (i9 == 2) {
            return PlusState.r.Family;
        }
        if (i9 == 3) {
            return PlusState.r.Standard;
        }
        if (i9 != 4) {
            return i9 != 5 ? PlusState.r.Custom : PlusState.r.Bonus;
        }
        return PlusState.r.Beta;
    }
}
