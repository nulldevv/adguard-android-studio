package p063H;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Enumeration;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p431s1.Configurations;
import p441t1.HttpsFilteringSettingsStorage;
import p494y4.OptionalHolder;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H.e, reason: use source file name */
/* JADX INFO: compiled from: HttpCertificateAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 +2\u00020\u0001:\u0002-/B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJM\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ?\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00180 H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$H\u0002¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0018¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0018¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0018¢\u0006\u0004\b,\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\b018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00103R\u0013\u00108\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b7\u0010\nR(\u0010>\u001a\u0004\u0018\u00010\u000e2\b\u00109\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010A\u001a\u0004\u0018\u00010\u000e2\b\u00109\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=¨\u0006B"}, m19802d2 = {"LH/e;", "", "Lt1/B;", "storage", "Ls1/a;", "configurations", "<init>", "(Lt1/B;Ls1/a;)V", "LH/b;", "j", "()LH/b;", "LH/c;", "g", "()LH/c;", "", "alias", "Ljava/security/cert/X509Certificate;", "x509Certificate", "LH/a;", "certKeyPair", "Ly4/b;", "systemAliasOptionalHolder", "userAliasOptionalHolder", "certType", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V", "n", "()LH/a;", "m", "keyPair", "rootCaName", "Lkotlin/Function1;", "saveCertKeyPair", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a;", "Lkotlin/Function0;", "clearCertKeyPair", "", "r", "(LH/a;LB6/a;)Z", "o", "()V", "f", "e", "a", "Lt1/B;", "b", "Ls1/a;", "Lm2/a;", "c", "Lm2/a;", "certificateInfoBox", "personalCertKeyPairBox", "intermediateCertKeyPairBox", IntegerTokenConverter.CONVERTER_KEY, "certificateInfo", "value", "h", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "certKeyPairInPem", "k", "q", "intermediateCertKeyPairInPem", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HttpCertificateAssistant {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f1650g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(HttpCertificateAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpsFilteringSettingsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CacheBox<CertificateInfo> certificateInfoBox;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CacheBox<CertKeyPair> personalCertKeyPairBox;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CacheBox<CertKeyPair> intermediateCertKeyPairBox;

    /* JADX INFO: renamed from: H.e$a, reason: from toString */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m19802d2 = {"LH/e$a;", "", "", "personalInUserAlias", "intermediateInUserAlias", "personalInSystemAlias", "intermediateInSystemAlias", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPersonalInUserAlias", "getIntermediateInUserAlias", "getPersonalInSystemAlias", "getIntermediateInSystemAlias", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class CertificatesStorageState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String personalInUserAlias;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String intermediateInUserAlias;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String personalInSystemAlias;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String intermediateInSystemAlias;

        public CertificatesStorageState(String str, String str2, String str3, String str4) {
            this.personalInUserAlias = str;
            this.intermediateInUserAlias = str2;
            this.personalInSystemAlias = str3;
            this.intermediateInSystemAlias = str4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPersonalInUserAlias() {
            return this.personalInUserAlias;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getIntermediateInUserAlias() {
            return this.intermediateInUserAlias;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPersonalInSystemAlias() {
            return this.personalInSystemAlias;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getIntermediateInSystemAlias() {
            return this.intermediateInSystemAlias;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CertificatesStorageState)) {
                return false;
            }
            CertificatesStorageState certificatesStorageState = (CertificatesStorageState) other;
            return Intrinsics.m19854a(this.personalInUserAlias, certificatesStorageState.personalInUserAlias) && Intrinsics.m19854a(this.intermediateInUserAlias, certificatesStorageState.intermediateInUserAlias) && Intrinsics.m19854a(this.personalInSystemAlias, certificatesStorageState.personalInSystemAlias) && Intrinsics.m19854a(this.intermediateInSystemAlias, certificatesStorageState.intermediateInSystemAlias);
        }

        public int hashCode() {
            String str = this.personalInUserAlias;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.intermediateInUserAlias;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.personalInSystemAlias;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.intermediateInSystemAlias;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "CertificatesStorageState(personalInUserAlias=" + this.personalInUserAlias + ", intermediateInUserAlias=" + this.intermediateInUserAlias + ", personalInSystemAlias=" + this.personalInSystemAlias + ", intermediateInSystemAlias=" + this.intermediateInSystemAlias + ")";
        }
    }

    /* JADX INFO: renamed from: H.e$c */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC0107a<CertificateInfo> {
        public c(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getCertificateInfoPrivate", "getCertificateInfoPrivate()Lcom/adguard/android/management/https/CertificateInfo;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final CertificateInfo invoke() {
            return ((HttpCertificateAssistant) this.receiver).m1962j();
        }
    }

    /* JADX INFO: renamed from: H.e$d */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public d(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "clearPersonalCertKeyPair", "clearPersonalCertKeyPair()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HttpCertificateAssistant) this.receiver).m1958f();
        }
    }

    /* JADX INFO: renamed from: H.e$e */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public e(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "clearIntermediateCertKeyPair", "clearIntermediateCertKeyPair()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HttpCertificateAssistant) this.receiver).m1957e();
        }
    }

    /* JADX INFO: renamed from: H.e$f */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "intermediateCertKeyPair", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, Unit> {
        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1976a(String intermediateCertKeyPair) {
            Intrinsics.m19859f(intermediateCertKeyPair, "intermediateCertKeyPair");
            HttpCertificateAssistant.this.m1969q(intermediateCertKeyPair);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1976a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H.e$g */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "personalCertKeyPair", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1977a(String personalCertKeyPair) {
            Intrinsics.m19859f(personalCertKeyPair, "personalCertKeyPair");
            HttpCertificateAssistant.this.m1968p(personalCertKeyPair);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1977a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H.e$h */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements InterfaceC0107a<CertKeyPair> {
        public h(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getOrCreateIntermediateCertKeyPair", "getOrCreateIntermediateCertKeyPair()Lcom/adguard/android/management/https/CertKeyPair;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final CertKeyPair invoke() {
            return ((HttpCertificateAssistant) this.receiver).m1965m();
        }
    }

    /* JADX INFO: renamed from: H.e$i */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements InterfaceC0107a<CertKeyPair> {
        public i(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getOrCreatePersonalCertKeyPair", "getOrCreatePersonalCertKeyPair()Lcom/adguard/android/management/https/CertKeyPair;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final CertKeyPair invoke() {
            return ((HttpCertificateAssistant) this.receiver).m1966n();
        }
    }

    public HttpCertificateAssistant(HttpsFilteringSettingsStorage storage, Configurations configurations) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(configurations, "configurations");
        this.storage = storage;
        this.configurations = configurations;
        this.certificateInfoBox = new CacheBox<>(new CacheExpire.a(5000L), false, false, new c(this), 4, null);
        CacheExpire.b bVar = CacheExpire.b.f18368b;
        this.personalCertKeyPairBox = new CacheBox<>(bVar, false, false, new i(this), 6, null);
        this.intermediateCertKeyPairBox = new CacheBox<>(bVar, false, false, new h(this), 6, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m1956d(String alias, X509Certificate x509Certificate, CertKeyPair certKeyPair, OptionalHolder<String> systemAliasOptionalHolder, OptionalHolder<String> userAliasOptionalHolder, String certType) throws CertificateEncodingException {
        if (!Arrays.equals(certKeyPair != null ? certKeyPair.m1943a() : null, x509Certificate.getEncoded())) {
            f1650g.debug("The encoded forms doesn't equals for " + certType + " certificate " + x509Certificate.getSubjectDN().getName());
            return;
        }
        Logger2 logger2 = f1650g;
        logger2.debug("The AdGuard " + certType + " certificate is stored by alias: " + alias);
        if (StringsJVM.m7134K(alias, "system", false, 2, null)) {
            if (systemAliasOptionalHolder.m26196a() != null) {
                logger2.debug("The " + certType + " certificate has already been stored in system certificates");
            }
            systemAliasOptionalHolder.m26199d(alias);
            return;
        }
        if (userAliasOptionalHolder.m26196a() != null) {
            logger2.debug("The " + certType + " certificate has already been stored in user certificates");
        }
        userAliasOptionalHolder.m26199d(alias);
    }

    /* JADX INFO: renamed from: e */
    public final void m1957e() {
        this.intermediateCertKeyPairBox.m21429g();
        this.certificateInfoBox.m21429g();
        this.storage.mo24280i(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m1958f() {
        this.personalCertKeyPairBox.m21429g();
        this.certificateInfoBox.m21429g();
        this.storage.mo24275d(null);
    }

    /* JADX INFO: renamed from: g */
    public final CertificateState m1959g() {
        OptionalHolder<String> optionalHolder;
        OptionalHolder<String> optionalHolder2;
        Logger2 logger2 = f1650g;
        logger2.info("Request 'find a CA certificate in the Key store' received");
        CertKeyPair certKeyPairM21424b = this.personalCertKeyPairBox.m21424b();
        CertKeyPair certKeyPairM21424b2 = this.intermediateCertKeyPairBox.m21424b();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null);
            Enumeration<String> enumerationAliases = keyStore.aliases();
            Intrinsics.m19858e(enumerationAliases, "aliases(...)");
            Intrinsics.m19856c(keyStore);
            logger2.info("Let's find system and user certificates");
            OptionalHolder<String> optionalHolder3 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder4 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder5 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder6 = new OptionalHolder<>(null, 1, null);
            while (enumerationAliases.hasMoreElements() && (optionalHolder3.m26196a() == null || optionalHolder4.m26196a() == null || optionalHolder5.m26196a() == null || optionalHolder6.m26196a() == null)) {
                String strNextElement = enumerationAliases.nextElement();
                Certificate certificate = keyStore.getCertificate(strNextElement);
                X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
                if (x509Certificate != null) {
                    String name = x509Certificate.getSubjectDN().getName();
                    Intrinsics.m19856c(name);
                    if (Strings2.m7160N(name, this.configurations.getRootCaName(), true)) {
                        Intrinsics.m19856c(strNextElement);
                        optionalHolder = optionalHolder6;
                        optionalHolder2 = optionalHolder5;
                        m1956d(strNextElement, x509Certificate, certKeyPairM21424b, optionalHolder4, optionalHolder3, "personal");
                    } else {
                        optionalHolder = optionalHolder6;
                        optionalHolder2 = optionalHolder5;
                        if (Strings2.m7160N(name, this.configurations.getIntermediateRootCaName(), true)) {
                            Intrinsics.m19856c(strNextElement);
                            m1956d(strNextElement, x509Certificate, certKeyPairM21424b2, optionalHolder, optionalHolder2, "intermediate");
                        }
                    }
                    optionalHolder6 = optionalHolder;
                    optionalHolder5 = optionalHolder2;
                }
            }
            CertificatesStorageState certificatesStorageState = new CertificatesStorageState(optionalHolder3.m26196a(), optionalHolder5.m26196a(), optionalHolder4.m26196a(), optionalHolder6.m26196a());
            String personalInUserAlias = certificatesStorageState.getPersonalInUserAlias();
            String intermediateInUserAlias = certificatesStorageState.getIntermediateInUserAlias();
            String personalInSystemAlias = certificatesStorageState.getPersonalInSystemAlias();
            String intermediateInSystemAlias = certificatesStorageState.getIntermediateInSystemAlias();
            f1650g.info("Found certificate aliases: personalUser=[" + personalInUserAlias + "] intermediateUser=[" + intermediateInUserAlias + "] personalSystem=[" + personalInSystemAlias + "] intermediateSystem=[" + intermediateInSystemAlias + "]");
            if (personalInSystemAlias != null && personalInUserAlias != null && intermediateInSystemAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage;
            }
            if (personalInSystemAlias != null && intermediateInSystemAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInSystemStorageIntermediateInSystemAndUserStorage;
            }
            if (personalInUserAlias != null && intermediateInSystemAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInUserStorageIntermediateInSystemAndUserStorage;
            }
            if (personalInSystemAlias != null && personalInUserAlias != null && intermediateInSystemAlias != null) {
                return CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemStorage;
            }
            if (personalInSystemAlias != null && personalInUserAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInSystemAndUserStorageIntermediateInUserStorage;
            }
            if (intermediateInSystemAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalNotInstalledIntermediateInSystemAndUserStorage;
            }
            if (personalInSystemAlias != null && intermediateInSystemAlias != null) {
                return CertificateState.PersonalInSystemStorageIntermediateInSystemStorage;
            }
            if (personalInUserAlias != null && intermediateInSystemAlias != null) {
                return CertificateState.PersonalInUserStorageIntermediateInSystemStorage;
            }
            if (personalInSystemAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInSystemStorageIntermediateInUserStorage;
            }
            if (personalInUserAlias != null && intermediateInUserAlias != null) {
                return CertificateState.PersonalInUserStorageIntermediateInUserStorage;
            }
            if (personalInSystemAlias != null && personalInUserAlias != null) {
                return CertificateState.PersonalInSystemAndUserStorageIntermediateNotInstalled;
            }
            if (intermediateInSystemAlias != null) {
                return CertificateState.PersonalNotInstalledIntermediateInSystemStorage;
            }
            if (intermediateInUserAlias != null) {
                return CertificateState.PersonalNotInstalledIntermediateInUserStorage;
            }
            if (personalInSystemAlias != null) {
                return CertificateState.PersonalInSystemStorageIntermediateNotInstalled;
            }
            if (personalInUserAlias != null) {
                return CertificateState.PersonalInUserStorageIntermediateNotInstalled;
            }
            return CertificateState.PersonalNotInstalledIntermediateNotInstalled;
        } catch (Throwable th) {
            f1650g.error("The error occurred while finding a certificate store type", th);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m1960h() {
        return this.storage.mo24277f();
    }

    /* JADX INFO: renamed from: i */
    public final CertificateInfo m1961i() {
        return this.certificateInfoBox.m21424b();
    }

    /* JADX INFO: renamed from: j */
    public final CertificateInfo m1962j() throws Throwable {
        CertKeyPair certKeyPairM21424b;
        CertKeyPair certKeyPairM21424b2;
        CertificateState certificateStateM1959g = m1959g();
        if (certificateStateM1959g == CertificateState.PersonalNotInstalledIntermediateNotInstalled || (certKeyPairM21424b = this.personalCertKeyPairBox.m21424b()) == null || (certKeyPairM21424b2 = this.intermediateCertKeyPairBox.m21424b()) == null || !m1970r(certKeyPairM21424b, new d(this)) || !m1970r(certKeyPairM21424b2, new e(this))) {
            return null;
        }
        KeyStore.PrivateKeyEntry privateKeyEntryCertKeyPairToKeyStoreEntry = ProxyUtils.certKeyPairToKeyStoreEntry(certKeyPairM21424b.getPair());
        Certificate certificate = privateKeyEntryCertKeyPairToKeyStoreEntry != null ? privateKeyEntryCertKeyPairToKeyStoreEntry.getCertificate() : null;
        X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
        if (x509Certificate == null) {
            return null;
        }
        KeyStore.PrivateKeyEntry privateKeyEntryCertKeyPairToKeyStoreEntry2 = ProxyUtils.certKeyPairToKeyStoreEntry(certKeyPairM21424b2.getPair());
        Certificate certificate2 = privateKeyEntryCertKeyPairToKeyStoreEntry2 != null ? privateKeyEntryCertKeyPairToKeyStoreEntry2.getCertificate() : null;
        X509Certificate x509Certificate2 = certificate2 instanceof X509Certificate ? (X509Certificate) certificate2 : null;
        if (x509Certificate2 == null) {
            return null;
        }
        return new CertificateInfo(certificateStateM1959g, this.configurations.getRootCaName(), this.configurations.getIntermediateRootCaName(), certKeyPairM21424b, x509Certificate.getNotAfter(), certKeyPairM21424b2, x509Certificate2.getNotAfter());
    }

    /* JADX INFO: renamed from: k */
    public final String m1963k() {
        return this.storage.mo24272a();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003d A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:2:0x0000, B:5:0x001f, B:9:0x0064, B:8:0x003d), top: B:13:0x0000 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003d, please report this as an issue */
    /* JADX INFO: renamed from: l */
    public final CertKeyPair m1964l(String certType, String keyPair, String rootCaName, Function1<? super String, Unit> saveCertKeyPair) {
        byte[][] bArrGenerateCACertKeyPair;
        try {
            Logger2 logger2 = f1650g;
            logger2.info("Let's get a " + certType + " CertKey pair from PEM");
            if (keyPair != null) {
                logger2.info("The " + certType + " CertKey pair is found in Storage, let's reuse it");
                bArrGenerateCACertKeyPair = ProxyUtils.certKeyPairFromPEM(keyPair);
                if (bArrGenerateCACertKeyPair == null) {
                    logger2.info("The " + certType + " CertKey pair not found in Storage, let's generate it and use to extract date from PEM");
                    bArrGenerateCACertKeyPair = ProxyUtils.generateCACertKeyPair(rootCaName);
                    String strCertKeyPairToPEM = ProxyUtils.certKeyPairToPEM(bArrGenerateCACertKeyPair);
                    Intrinsics.m19858e(strCertKeyPairToPEM, "certKeyPairToPEM(...)");
                    saveCertKeyPair.invoke(strCertKeyPairToPEM);
                }
            } else {
                logger2.info("The " + certType + " CertKey pair not found in Storage, let's generate it and use to extract date from PEM");
                bArrGenerateCACertKeyPair = ProxyUtils.generateCACertKeyPair(rootCaName);
                String strCertKeyPairToPEM2 = ProxyUtils.certKeyPairToPEM(bArrGenerateCACertKeyPair);
                Intrinsics.m19858e(strCertKeyPairToPEM2, "certKeyPairToPEM(...)");
                saveCertKeyPair.invoke(strCertKeyPairToPEM2);
            }
            Intrinsics.m19856c(bArrGenerateCACertKeyPair);
            return new CertKeyPair(bArrGenerateCACertKeyPair);
        } catch (Throwable unused) {
            f1650g.error("The error occurred while generate " + certType + " CA certificate and private key");
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final CertKeyPair m1965m() {
        return m1964l("intermediate", m1963k(), this.configurations.getIntermediateRootCaName(), new f());
    }

    /* JADX INFO: renamed from: n */
    public final CertKeyPair m1966n() {
        return m1964l("personal", m1960h(), this.configurations.getRootCaName(), new g());
    }

    /* JADX INFO: renamed from: o */
    public final void m1967o() {
        this.certificateInfoBox.m21429g();
    }

    /* JADX INFO: renamed from: p */
    public final void m1968p(String str) {
        this.storage.mo24275d(str);
    }

    /* JADX INFO: renamed from: q */
    public final void m1969q(String str) {
        this.storage.mo24280i(str);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m1970r(CertKeyPair certKeyPair, InterfaceC0107a<Unit> clearCertKeyPair) {
        boolean z9 = ProxyUtils.validateCertKeyPair(certKeyPair.m1943a(), certKeyPair.m1945c()) == ProxyUtils.CAValidationStatus.OK;
        if (!z9) {
            clearCertKeyPair.invoke();
        }
        return z9;
    }
}
