package p131N0;

import android.content.Context;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.Links;
import p056F5.Localization;
import p111L0.LicenseKeyStatus;
import p111L0.MobileLicenseType;
import p111L0.MobileStatus;
import p111L0.MobileStatusResponse;
import p111L0.SubscriptionStatusResponse;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseJsonResult;
import p194T3.PackageManagerWrapper;
import p234X3.JsonSerializer2;
import p243Y2.AndroidUtils;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p516w2.ActivationStrategy;
import p528x3.HttpResponseExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N0.h, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 #2\u00020\u0001:\u0001\u0018B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010\"J\u0019\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010\"J\u0019\u0010'\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010\"J\u0019\u0010(\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010\"J#\u0010*\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020-*\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00102\u001a\u000201*\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u000204*\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\u000207*\u00020\u001dH\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006F"}, m34209d2 = {"LN0/h;", "LN0/g;", "LD1/h;", "links", "La1/a;", "settingsManager", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LF5/f;", "localization", "LN0/a;", "activeProtectionState", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "<init>", "(LD1/h;La1/a;Landroid/content/Context;LF5/f;LN0/a;LQ3/a;LX3/c;)V", "", "licenseKey", "LN0/f;", "Y1", "(Ljava/lang/String;)LN0/f;", "LN0/k;", "a", "(Ljava/lang/String;)LN0/k;", "", "b", "()Z", "LL0/f;", "q", "(Ljava/lang/String;)LL0/f;", "response", IntegerTokenConverter.CONVERTER_KEY, "(LL0/f;)LN0/k;", "h", "k", "l", "p", "o", "m", "currentLicenseKey", "n", "(LL0/f;Ljava/lang/String;)LN0/k;", "LL0/d;", "LN0/k$r;", "t", "(LL0/d;)LN0/k$r;", "LL0/g$b;", "LN0/k$q;", "s", "(LL0/g$b;)LN0/k$q;", "LN0/k$m;", "r", "(LL0/d;)LN0/k$m;", "LN0/k$l;", "j", "(LL0/f;)LN0/k$l;", "LD1/h;", "La1/a;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LF5/f;", "e", "LN0/a;", "f", "LQ3/a;", "g", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusManagerBackendSupporterImpl implements PlusManagerBackendSupporter {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f7135i = LoggerFactory.f756a.m1215b(Reflection.m34216b(PlusManagerBackendSupporterImpl.class));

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

    /* JADX INFO: renamed from: N0.h$b */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7143a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f7144b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f7145c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f7146d;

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
            f7143a = iArr;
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
            f7144b = iArr2;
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
            f7145c = iArr3;
            int[] iArr4 = new int[SubscriptionStatusResponse.b.values().length];
            try {
                iArr4[SubscriptionStatusResponse.b.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[SubscriptionStatusResponse.b.Yearly.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            f7146d = iArr4;
        }
    }

    /* JADX INFO: renamed from: N0.h$c */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f7148i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f7149j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, String str) {
            super(1);
            this.f7148i = i10;
            this.f7149j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m8293a(HttpRequestBuilder post) {
            Intrinsics3.m34267g(post, "$this$post");
            post.m10192e(PlusManagerBackendSupporterImpl.this.links.mo1635Y());
            post.m10196i(this.f7148i);
            post.m10190c(this.f7148i);
            post.m10194g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo14248I4());
            post.m10194g("license_key", this.f7149j);
            post.m10194g("locale", PlusManagerBackendSupporterImpl.this.localization.m3187a().m3185c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m8293a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.h$d */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f7151i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f7152j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Void f7153k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Void f7154l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10, String str, Void r10, Void r11) {
            super(1);
            this.f7151i = i10;
            this.f7152j = str;
            this.f7153k = r10;
            this.f7154l = r11;
        }

        /* JADX INFO: renamed from: a */
        public final void m8294a(HttpRequestBuilder post) {
            Intrinsics3.m34267g(post, "$this$post");
            post.m10192e(PlusManagerBackendSupporterImpl.this.links.mo1635Y());
            post.m10196i(this.f7151i);
            post.m10190c(this.f7151i);
            post.m10194g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo14248I4());
            PackageInfo packageInfoM11484e = PackageManagerWrapper.f9981a.m11484e(PlusManagerBackendSupporterImpl.this.context);
            post.m10194g("app_version", packageInfoM11484e != null ? packageInfoM11484e.versionName : null);
            post.m10194g("license_key", this.f7152j);
            post.m10194g("locale", PlusManagerBackendSupporterImpl.this.localization.m3187a().m3185c());
            post.m10194g("purchase_token", (String) this.f7153k);
            post.m10194g("store_name", (String) this.f7154l);
            post.m10194g("webmaster_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo14279jb());
            Integer numMo14264Z1 = PlusManagerBackendSupporterImpl.this.settingsManager.mo14264Z1();
            post.m10194g("coupon_id", numMo14264Z1 != null ? numMo14264Z1.toString() : null);
            post.m10194g("device_name", AndroidUtils.f12364a.m13788a());
            post.m10194g("send_tech_interaction_data", String.valueOf(PlusManagerBackendSupporterImpl.this.settingsManager.mo14255N()));
            post.m10194g("send_crash_reports", String.valueOf(PlusManagerBackendSupporterImpl.this.settingsManager.mo14274f()));
            Boolean isEnabled = PlusManagerBackendSupporterImpl.this.activeProtectionState.getIsEnabled();
            if (isEnabled != null) {
                post.m10194g("active_protection_enabled", String.valueOf(isEnabled.booleanValue()));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m8294a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.h$e */
    /* JADX INFO: compiled from: PlusManagerBackendSupporterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m8295a(HttpRequestBuilder post) {
            Intrinsics3.m34267g(post, "$this$post");
            post.m10194g("app_id", PlusManagerBackendSupporterImpl.this.settingsManager.mo14248I4());
            post.m10192e(PlusManagerBackendSupporterImpl.this.links.mo1635Y());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m8295a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    public PlusManagerBackendSupporterImpl(Links links, SettingsManager settingsManager, Context context, Localization localization, ActiveProtectionState activeProtectionState, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(activeProtectionState, "activeProtectionState");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.links = links;
        this.settingsManager = settingsManager;
        this.context = context;
        this.localization = localization;
        this.activeProtectionState = activeProtectionState;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p131N0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: Y1 */
    public LicenseActivationState mo8272Y1(String licenseKey) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        HttpResponse httpResponseMo10158b = this.httpClient.mo10158b(this.links.mo1651h(), new c(2000, licenseKey));
        HttpResponseExtensions.m39822a(httpResponseMo10158b, f7135i);
        MobileStatusResponse mobileStatusResponse = (MobileStatusResponse) HttpResponseJsonResult.m10219a(httpResponseMo10158b, MobileStatusResponse.INSTANCE, this.jsonSerializer);
        if (mobileStatusResponse == null) {
            return LicenseActivationState.f.f7133a;
        }
        MobileStatus status = mobileStatusResponse.getStatus();
        int i10 = status == null ? -1 : b.f7143a[status.ordinal()];
        if (i10 == -1) {
            return LicenseActivationState.f.f7133a;
        }
        if (i10 == 1) {
            return new LicenseActivationState.LicenseExpired(licenseKey);
        }
        if (i10 == 2) {
            return new LicenseActivationState.Success(ActivationStrategy.Trial);
        }
        if (i10 == 3) {
            return new LicenseActivationState.Success(mobileStatusResponse.getTrial() ? ActivationStrategy.Trial : ActivationStrategy.License);
        }
        LicenseKeyStatus licenseKeyStatus = mobileStatusResponse.getLicenseKeyStatus();
        int i11 = licenseKeyStatus != null ? b.f7144b[licenseKeyStatus.ordinal()] : -1;
        if (i11 == 1) {
            return new LicenseActivationState.LicenseBlocked(licenseKey);
        }
        if (i11 == 2) {
            return LicenseActivationState.d.f7131a;
        }
        if (i11 != 3) {
            return i11 != 4 ? LicenseActivationState.f.f7133a : new LicenseActivationState.LicenseMaxedOut(licenseKey);
        }
        return new LicenseActivationState.LicenseExpired(licenseKey);
    }

    @Override // p131N0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: a */
    public PlusState mo8273a(String licenseKey) {
        MobileStatusResponse mobileStatusResponseM8289q = m8289q(licenseKey);
        if (mobileStatusResponseM8289q == null) {
            PlusState.t tVar = PlusState.t.f7274e;
            f7135i.debug("The Backend response is null, let's provide the Unknown Plus state");
            return tVar;
        }
        if (mobileStatusResponseM8289q.getStatus() == MobileStatus.Error || mobileStatusResponseM8289q.getLicenseKeyStatus() == LicenseKeyStatus.Blocked) {
            PlusState plusStateM8283k = m8283k(mobileStatusResponseM8289q);
            if (plusStateM8283k != null) {
                return plusStateM8283k;
            }
            PlusState plusStateM8284l = m8284l(mobileStatusResponseM8289q);
            return plusStateM8284l == null ? m8285m(mobileStatusResponseM8289q) : plusStateM8284l;
        }
        PlusState plusStateM8288p = m8288p(mobileStatusResponseM8289q);
        if (plusStateM8288p != null) {
            return plusStateM8288p;
        }
        PlusState plusStateM8287o = m8287o(mobileStatusResponseM8289q);
        if (plusStateM8287o != null) {
            return plusStateM8287o;
        }
        PlusState plusStateM8286n = m8286n(mobileStatusResponseM8289q, licenseKey);
        if (plusStateM8286n != null) {
            return plusStateM8286n;
        }
        if (mobileStatusResponseM8289q.getStatus() == MobileStatus.Trial || mobileStatusResponseM8289q.getTrial()) {
            return new PlusState.Trial(mobileStatusResponseM8289q.getLicenseKey(), mobileStatusResponseM8289q.getExpirationDate(), mobileStatusResponseM8289q.getLicenseKeyOwner(), mobileStatusResponseM8289q.getExtTrialInfo(), mobileStatusResponseM8289q.getLicenseDevicesCount(), mobileStatusResponseM8289q.getLicenseMaxDevicesCount());
        }
        if (mobileStatusResponseM8289q.getStatus() != MobileStatus.Premium) {
            return new PlusState.Free(mobileStatusResponseM8289q.getLicenseKey(), mobileStatusResponseM8289q.getExtTrialInfo());
        }
        PlusState plusStateM8281i = m8281i(mobileStatusResponseM8289q);
        return plusStateM8281i == null ? m8280h(mobileStatusResponseM8289q) : plusStateM8281i;
    }

    @Override // p131N0.PlusManagerBackendSupporter
    /* JADX INFO: renamed from: b */
    public boolean mo8274b() {
        Integer numValueOf = Integer.valueOf(this.httpClient.mo10158b(this.links.mo1627Q(), new e()).getStatusCode());
        if (numValueOf.intValue() != 200) {
            numValueOf = null;
        }
        return numValueOf != null;
    }

    /* JADX INFO: renamed from: h */
    public final PlusState m8280h(MobileStatusResponse response) {
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PaidLicense(licenseKey, m8290r(response.getLicenseType()), m8282j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive the license key and can't inflate the 'Paid license' plus state. Let's provide a 'Free' plus state");
        return free;
    }

    /* JADX INFO: renamed from: i */
    public final PlusState m8281i(MobileStatusResponse response) {
        SubscriptionStatusResponse.b duration;
        Date expirationDate;
        if (response.getLifetime() || response.getSubscriptionStatusResponse() == null || response.getSubscriptionStatusResponse().getStatus() != SubscriptionStatusResponse.c.Active || (duration = response.getSubscriptionStatusResponse().getDuration()) == null || (expirationDate = response.getExpirationDate()) == null) {
            return null;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PaidSubscription(licenseKey, m8292t(response.getLicenseType()), m8291s(duration), m8282j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), expirationDate, response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive the license key and can't inflate the 'Paid Subscription' plus state. Let's provide a 'Free' plus state");
        return free;
    }

    /* JADX INFO: renamed from: j */
    public final PlusState.l m8282j(MobileStatusResponse mobileStatusResponse) {
        PlusState.l withExpirationDate;
        if (mobileStatusResponse.getLifetime()) {
            return PlusState.l.a.f7238e;
        }
        SubscriptionStatusResponse subscriptionStatusResponse = mobileStatusResponse.getSubscriptionStatusResponse();
        if ((subscriptionStatusResponse != null ? subscriptionStatusResponse.getNextBillDate() : null) != null) {
            withExpirationDate = new PlusState.l.WithNextBillingDate(mobileStatusResponse.getSubscriptionStatusResponse().getNextBillDate());
        } else {
            if (mobileStatusResponse.getExpirationDate() == null) {
                PlusState.l.b bVar = PlusState.l.b.f7240e;
                f7135i.warn("We received a license without expiration. Let's call it 'Unknown'");
                return bVar;
            }
            withExpirationDate = new PlusState.l.WithExpirationDate(mobileStatusResponse.getExpirationDate());
        }
        return withExpirationDate;
    }

    /* JADX INFO: renamed from: k */
    public final PlusState m8283k(MobileStatusResponse response) {
        if (response.getStatus() == MobileStatus.Error && response.getLicenseKeyStatus() == LicenseKeyStatus.Blocked && response.getLicenseKey() == null) {
            return PlusState.a.f7200e;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final PlusState m8284l(MobileStatusResponse response) {
        if (response.getStatus() != MobileStatus.Error || response.getLicenseKeyStatus() != LicenseKeyStatus.Blocked || response.getLicenseKey() == null || response.getTrial()) {
            return null;
        }
        MobileLicenseType licenseType = response.getLicenseType();
        if (licenseType != null) {
            return new PlusState.BlockedLicense(response.getLicenseKey(), m8290r(licenseType), m8282j(response), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), response.getLicenseKeyOwner());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive license type and can't inflate 'Blocked license' plus state. Let's provide a 'Free' state");
        return free;
    }

    /* JADX INFO: renamed from: m */
    public final PlusState m8285m(MobileStatusResponse response) {
        if (response.getStatus() != MobileStatus.Error || response.getLicenseKeyStatus() != LicenseKeyStatus.Blocked || !response.getTrial()) {
            return null;
        }
        if (response.getLicenseType() != null) {
            return new PlusState.BlockedTrial(response.getLicenseKey(), response.getExpirationDate(), response.getLicenseKeyOwner(), response.getExtTrialInfo(), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount());
        }
        PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive license type and can't inflate 'Blocked trial' plus state. Let's provide a 'Free' state");
        return free;
    }

    /* JADX INFO: renamed from: n */
    public final PlusState m8286n(MobileStatusResponse response, String currentLicenseKey) {
        if (response.getStatus() != MobileStatus.Expired && response.getStatus() != MobileStatus.Error) {
            return null;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            currentLicenseKey = licenseKey;
        } else if (currentLicenseKey == null) {
            PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
            f7135i.warn("We didn't receive the license key and can't inflate the 'Expired license' plus state. Let's provide a 'Free' plus state");
            return free;
        }
        if (response.getExpirationDate() != null) {
            return new PlusState.ExpiredLicense(currentLicenseKey, m8290r(response.getLicenseType()), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), m8282j(response), response.getLicenseKeyOwner());
        }
        PlusState.Free free2 = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive the expiration date and can't inflate the 'Expired license' plus state. Let's provide a 'Free' plus state");
        return free2;
    }

    /* JADX INFO: renamed from: o */
    public final PlusState m8287o(MobileStatusResponse response) {
        if (response.getStatus() == MobileStatus.Expired && response.getTrial()) {
            return new PlusState.ExpiredTrial(response.getLicenseKey(), response.getExpirationDate(), response.getLicenseKeyOwner(), response.getExtTrialInfo(), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount());
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final PlusState m8288p(MobileStatusResponse response) {
        SubscriptionStatusResponse subscriptionStatusResponse = response.getSubscriptionStatusResponse();
        if ((subscriptionStatusResponse != null ? subscriptionStatusResponse.getStatus() : null) != SubscriptionStatusResponse.c.PastDue) {
            return null;
        }
        SubscriptionStatusResponse.b duration = response.getSubscriptionStatusResponse().getDuration();
        if (duration == null) {
            PlusState.Free free = new PlusState.Free(null, response.getExtTrialInfo());
            f7135i.warn("We didn't receive the subscription duration and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
            return free;
        }
        Date nextBillDate = response.getSubscriptionStatusResponse().getNextBillDate();
        if (nextBillDate == null) {
            PlusState.Free free2 = new PlusState.Free(null, response.getExtTrialInfo());
            f7135i.warn("We didn't receive the subscription's expiration date and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
            return free2;
        }
        String licenseKey = response.getLicenseKey();
        if (licenseKey != null) {
            return new PlusState.PastDueSubscription(licenseKey, m8292t(response.getLicenseType()), response.getLicenseDevicesCount(), response.getLicenseMaxDevicesCount(), nextBillDate, m8291s(duration), m8282j(response), response.getLicenseKeyOwner());
        }
        PlusState.Free free3 = new PlusState.Free(null, response.getExtTrialInfo());
        f7135i.warn("We didn't receive the license key and can't inflate the 'Past Due Subscription' plus state. Let's provide a 'Free' plus state");
        return free3;
    }

    /* JADX INFO: renamed from: q */
    public final MobileStatusResponse m8289q(String licenseKey) {
        HttpResponse httpResponseMo10158b = this.httpClient.mo10158b(this.links.mo1666w(), new d(2000, licenseKey, null, null));
        HttpResponseExtensions.m39822a(httpResponseMo10158b, f7135i);
        return (MobileStatusResponse) HttpResponseJsonResult.m10219a(httpResponseMo10158b, MobileStatusResponse.INSTANCE, this.jsonSerializer);
    }

    /* JADX INFO: renamed from: r */
    public final PlusState.m m8290r(MobileLicenseType mobileLicenseType) {
        int i10 = mobileLicenseType == null ? -1 : b.f7145c[mobileLicenseType.ordinal()];
        if (i10 == 1) {
            return PlusState.m.Personal;
        }
        if (i10 == 2) {
            return PlusState.m.Family;
        }
        if (i10 == 3) {
            return PlusState.m.Standard;
        }
        if (i10 != 4) {
            return i10 != 5 ? PlusState.m.Custom : PlusState.m.Bonus;
        }
        return PlusState.m.Beta;
    }

    /* JADX INFO: renamed from: s */
    public final PlusState.q m8291s(SubscriptionStatusResponse.b bVar) {
        int i10 = b.f7146d[bVar.ordinal()];
        if (i10 == 1) {
            return PlusState.q.Monthly;
        }
        if (i10 == 2) {
            return PlusState.q.Yearly;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final PlusState.r m8292t(MobileLicenseType mobileLicenseType) {
        int i10 = mobileLicenseType == null ? -1 : b.f7145c[mobileLicenseType.ordinal()];
        if (i10 == 1) {
            return PlusState.r.Personal;
        }
        if (i10 == 2) {
            return PlusState.r.Family;
        }
        if (i10 == 3) {
            return PlusState.r.Standard;
        }
        if (i10 != 4) {
            return i10 != 5 ? PlusState.r.Custom : PlusState.r.Bonus;
        }
        return PlusState.r.Beta;
    }
}
