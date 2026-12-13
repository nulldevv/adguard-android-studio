package p090J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p042E1.HttpsFilteringSettingsStorage;
import p086I5.RootState;
import p086I5.Scp343;
import p139N8.Charsets;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p455q7.FileReadWrite2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PrimitiveCompanionObjects;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J.e, reason: use source file name */
/* JADX INFO: compiled from: HttpCertificateAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 \u000b2\u00020\u0001:\u0002`bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J3\u00104\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"2\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00106\u001a\u00020'H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u0001012\u0006\u0010<\u001a\u000201H\u0002¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJM\u0010K\u001a\u00020\b2\u0006\u0010E\u001a\u00020\"2\u0006\u0010G\u001a\u00020F2\b\u0010+\u001a\u0004\u0018\u00010\u00162\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\"0H2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\"0H2\u0006\u0010\u0019\u001a\u00020\"H\u0002¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bO\u0010NJ?\u0010T\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\"2\b\u0010P\u001a\u0004\u0018\u00010\"2\u0006\u0010Q\u001a\u00020\"2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b0RH\u0002¢\u0006\u0004\bT\u0010UJ%\u0010X\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00162\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\b0VH\u0002¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\"2\u0006\u0010[\u001a\u00020\"H\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\b2\u0006\u0010^\u001a\u00020\"H\u0002¢\u0006\u0004\b_\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020?0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010eR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010eR\u0013\u0010j\u001a\u0004\u0018\u00010?8F¢\u0006\u0006\u001a\u0004\bi\u0010AR\u0013\u0010l\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\bk\u0010NR\u0013\u0010n\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\bm\u0010NR(\u0010s\u001a\u0004\u0018\u00010\"2\b\u0010o\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010;R(\u0010v\u001a\u0004\u0018\u00010\"2\b\u0010o\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010q\"\u0004\bu\u0010;¨\u0006w"}, m34209d2 = {"LJ/e;", "", "LE1/B;", "storage", "LD1/a;", "configurations", "<init>", "(LE1/B;LD1/a;)V", "Le7/E;", "F", "()V", "f", "e", "LJ/q;", "certificateType", "LJ/g;", "C", "(LJ/q;)LJ/g;", "LJ/f;", "h", "()LJ/f;", "Lj3/a;", "LJ/a;", "m", "(LJ/q;)Lj3/a;", "certType", "G", "(LJ/q;)V", "LI5/b$b;", "rootType", "D", "(LI5/b$b;LJ/q;)LJ/g;", IntegerTokenConverter.CONVERTER_KEY, "(LI5/b$b;)LJ/f;", "", "x", "(LI5/b$b;)Ljava/lang/String;", "w", "dirPath", "", "y", "(Ljava/lang/String;)Z", "systemStorePath", "certKeyPair", "Ljava/io/File;", "j", "(Ljava/lang/String;LJ/a;)Ljava/io/File;", "storePath", "hashHex", "", "rootDer", "rootPem", "l", "(Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;)Ljava/io/File;", "readOnly", "A", "(LI5/b$b;Z)Z", "certificatePath", "E", "(Ljava/lang/String;)V", "bytes", "z", "([B)[B", "LJ/b;", "p", "()LJ/b;", "LJ/c;", "k", "()LJ/c;", "alias", "Ljava/security/cert/X509Certificate;", "x509Certificate", "LC5/b;", "systemAliasOptionalHolder", "userAliasOptionalHolder", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V", "u", "()LJ/a;", "t", "keyPair", "rootCaName", "Lkotlin/Function1;", "saveCertKeyPair", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a;", "Lkotlin/Function0;", "clearCertKeyPair", "J", "(LJ/a;Lt7/a;)Z", "src", "dest", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "targetCertFileName", "B", "a", "LE1/B;", "b", "LD1/a;", "c", "Lj3/a;", "certificateInfoBox", "personalCertKeyPairBox", "intermediateCertKeyPairBox", "o", "certificateInfo", "v", "personalCertKeyPair", "q", "intermediateCertKeyPair", "value", "n", "()Ljava/lang/String;", "H", "certKeyPairInPem", "r", "I", "intermediateCertKeyPairInPem", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpCertificateAssistant {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f5538g = LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpCertificateAssistant.class));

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

    /* JADX INFO: renamed from: J.e$a, reason: from toString */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m34209d2 = {"LJ/e$a;", "", "", "personalInUserAlias", "intermediateInUserAlias", "personalInSystemAlias", "intermediateInSystemAlias", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPersonalInUserAlias", "getIntermediateInUserAlias", "getPersonalInSystemAlias", "getIntermediateInSystemAlias", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            return Intrinsics3.m34262b(this.personalInUserAlias, certificatesStorageState.personalInUserAlias) && Intrinsics3.m34262b(this.intermediateInUserAlias, certificatesStorageState.intermediateInUserAlias) && Intrinsics3.m34262b(this.personalInSystemAlias, certificatesStorageState.personalInSystemAlias) && Intrinsics3.m34262b(this.intermediateInSystemAlias, certificatesStorageState.intermediateInSystemAlias);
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

    /* JADX INFO: renamed from: J.e$c */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5548a;

        static {
            int[] iArr = new int[SecurityCertificateType.values().length];
            try {
                iArr[SecurityCertificateType.Personal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SecurityCertificateType.Intermediate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5548a = iArr;
        }
    }

    /* JADX INFO: renamed from: J.e$d */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements InterfaceC10177a<CertificateInfo> {
        public d(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getCertificateInfoPrivate", "getCertificateInfoPrivate()Lcom/adguard/android/management/https/CertificateInfo;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CertificateInfo invoke() {
            return ((HttpCertificateAssistant) this.receiver).m6518p();
        }
    }

    /* JADX INFO: renamed from: J.e$e */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public e(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "clearPersonalCertKeyPair", "clearPersonalCertKeyPair()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HttpCertificateAssistant) this.receiver).m6508f();
        }
    }

    /* JADX INFO: renamed from: J.e$f */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public f(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "clearIntermediateCertKeyPair", "clearIntermediateCertKeyPair()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HttpCertificateAssistant) this.receiver).m6507e();
        }
    }

    /* JADX INFO: renamed from: J.e$g */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "intermediateCertKeyPair", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m6534a(String intermediateCertKeyPair) {
            Intrinsics3.m34267g(intermediateCertKeyPair, "intermediateCertKeyPair");
            HttpCertificateAssistant.this.m6504I(intermediateCertKeyPair);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m6534a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J.e$h */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "personalCertKeyPair", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, Unit> {
        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m6535a(String personalCertKeyPair) {
            Intrinsics3.m34267g(personalCertKeyPair, "personalCertKeyPair");
            HttpCertificateAssistant.this.m6503H(personalCertKeyPair);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m6535a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J.e$i */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements InterfaceC10177a<CertKeyPair> {
        public i(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getOrCreateIntermediateCertKeyPair", "getOrCreateIntermediateCertKeyPair()Lcom/adguard/android/management/https/CertKeyPair;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CertKeyPair invoke() {
            return ((HttpCertificateAssistant) this.receiver).m6522t();
        }
    }

    /* JADX INFO: renamed from: J.e$j */
    /* JADX INFO: compiled from: HttpCertificateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements InterfaceC10177a<CertKeyPair> {
        public j(Object obj) {
            super(0, obj, HttpCertificateAssistant.class, "getOrCreatePersonalCertKeyPair", "getOrCreatePersonalCertKeyPair()Lcom/adguard/android/management/https/CertKeyPair;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CertKeyPair invoke() {
            return ((HttpCertificateAssistant) this.receiver).m6523u();
        }
    }

    public HttpCertificateAssistant(HttpsFilteringSettingsStorage storage, Configurations configurations) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(configurations, "configurations");
        this.storage = storage;
        this.configurations = configurations;
        this.certificateInfoBox = new CacheBox<>(new CacheExpire.a(5000L), false, false, new d(this), 4, null);
        CacheExpire.b bVar = CacheExpire.b.f36033b;
        this.personalCertKeyPairBox = new CacheBox<>(bVar, false, false, new j(this), 6, null);
        this.intermediateCertKeyPairBox = new CacheBox<>(bVar, false, false, new i(this), 6, null);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m6496A(RootState.b rootType, boolean readOnly) {
        String strM6525w = m6525w(rootType);
        try {
            Logger2 logger2 = f5538g;
            logger2.info("Mount directory " + strM6525w + ", readonly " + readOnly);
            List<String> listM6353b = Scp343.f5406a.m6353b("mount -o " + (readOnly ? "ro,remount" : "rw,remount") + " " + strM6525w);
            logger2.debug("Mount directory " + strM6525w + " result: " + _Collections.m28223u0(listM6353b, "\n", null, null, 0, null, null, 62, null));
            return listM6353b.isEmpty();
        } catch (Exception e10) {
            f5538g.error("Error mount directory " + strM6525w + ", readOnly " + readOnly, e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m6497B(String targetCertFileName) {
        File file = new File("/data/misc/user/0/cacerts-removed", targetCertFileName);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            f5538g.info("Remove certificate " + absolutePath + " from black list");
            Intrinsics3.m34264d(absolutePath);
            m6500E(absolutePath);
        }
    }

    /* JADX INFO: renamed from: C */
    public final HttpsCertificateRemoveResult m6498C(SecurityCertificateType certificateType) {
        Intrinsics3.m34267g(certificateType, "certificateType");
        Logger2 logger2 = f5538g;
        logger2.info("Request 'remove certificate' received");
        RootState rootStateM6357f = Scp343.f5406a.m6357f();
        if (Intrinsics3.m34262b(rootStateM6357f, RootState.a.f5401a)) {
            logger2.warn("Can't remove certificate, device is not rooted");
            return HttpsCertificateRemoveResult.c.f5560b;
        }
        if (rootStateM6357f instanceof RootState.c) {
            return m6499D(((RootState.c) rootStateM6357f).getRootType(), certificateType);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: D */
    public final HttpsCertificateRemoveResult m6499D(RootState.b rootType, SecurityCertificateType certType) {
        HttpsCertificateRemoveResult dVar;
        CertKeyPair certKeyPairM33053b = m6515m(certType).m33053b();
        if (certKeyPairM33053b == null) {
            HttpsCertificateRemoveResult.a aVar = HttpsCertificateRemoveResult.a.f5558b;
            f5538g.error("Certificate " + certType.name() + " missing in cache");
            return aVar;
        }
        String strM6526x = m6526x(rootType);
        File fileM6512j = m6512j(strM6526x, certKeyPairM33053b);
        if (fileM6512j == null) {
            HttpsCertificateRemoveResult.b bVar = new HttpsCertificateRemoveResult.b(strM6526x);
            f5538g.warn("Can't find a certificate " + certType.name() + " in the system storage with path: " + strM6526x);
            return bVar;
        }
        Logger2 logger2 = f5538g;
        logger2.info("The certificate file path: " + fileM6512j);
        if (!m6496A(rootType, false)) {
            logger2.error("Cannot mount system directory on read-write mode");
            return HttpsCertificateRemoveResult.e.f5562b;
        }
        try {
            try {
                String absolutePath = fileM6512j.getAbsolutePath();
                Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
                m6500E(absolutePath);
                m6502G(certType);
                dVar = HttpsCertificateRemoveResult.f.f5563b;
            } catch (Exception e10) {
                f5538g.error("Error occurred while removing " + certType.name() + " certificate:\n", e10);
                dVar = new HttpsCertificateRemoveResult.d(e10);
            }
            return dVar;
        } finally {
            m6496A(rootType, true);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m6500E(String certificatePath) {
        Logger2 logger2 = f5538g;
        logger2.info("Remove certificate " + certificatePath);
        logger2.debug("Remove certificate result: " + _Collections.m28223u0(Scp343.f5406a.m6354c(new String[]{"rm " + certificatePath}, 2L), "\n", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: renamed from: F */
    public final void m6501F() {
        this.certificateInfoBox.m33058g();
    }

    /* JADX INFO: renamed from: G */
    public final void m6502G(SecurityCertificateType certType) {
        m6515m(certType).m33058g();
        int i10 = c.f5548a[certType.ordinal()];
        if (i10 == 1) {
            this.storage.mo2202H3(null);
        } else {
            if (i10 != 2) {
                return;
            }
            this.storage.mo2213R3(null);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m6503H(String str) {
        this.storage.mo2202H3(str);
    }

    /* JADX INFO: renamed from: I */
    public final void m6504I(String str) {
        this.storage.mo2213R3(str);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m6505J(CertKeyPair certKeyPair, InterfaceC10177a<Unit> clearCertKeyPair) {
        boolean z9 = ProxyUtils.validateCertKeyPair(certKeyPair.m6483a(), certKeyPair.m6485c()) == ProxyUtils.CAValidationStatus.OK;
        if (!z9) {
            clearCertKeyPair.invoke();
        }
        return z9;
    }

    /* JADX INFO: renamed from: d */
    public final void m6506d(String alias, X509Certificate x509Certificate, CertKeyPair certKeyPair, OptionalHolder<String> systemAliasOptionalHolder, OptionalHolder<String> userAliasOptionalHolder, String certType) throws CertificateEncodingException {
        if (!Arrays.equals(certKeyPair != null ? certKeyPair.m6483a() : null, x509Certificate.getEncoded())) {
            f5538g.debug("The encoded forms doesn't equals for " + certType + " certificate " + x509Certificate.getSubjectDN().getName());
            return;
        }
        Logger2 logger2 = f5538g;
        logger2.debug("The AdGuard " + certType + " certificate is stored by alias: " + alias);
        if (StringsJVM.m8988K(alias, "system", false, 2, null)) {
            if (systemAliasOptionalHolder.m1363a() != null) {
                logger2.debug("The " + certType + " certificate has already been stored in system certificates");
            }
            systemAliasOptionalHolder.m1367e(alias);
            return;
        }
        if (userAliasOptionalHolder.m1363a() != null) {
            logger2.debug("The " + certType + " certificate has already been stored in user certificates");
        }
        userAliasOptionalHolder.m1367e(alias);
    }

    /* JADX INFO: renamed from: e */
    public final void m6507e() {
        this.intermediateCertKeyPairBox.m33058g();
        this.certificateInfoBox.m33058g();
        this.storage.mo2213R3(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m6508f() {
        this.personalCertKeyPairBox.m33058g();
        this.certificateInfoBox.m33058g();
        this.storage.mo2202H3(null);
    }

    /* JADX INFO: renamed from: g */
    public final void m6509g(String src, String dest) throws Exception {
        f5538g.info("Copy certificate " + src + " to " + dest);
        PrimitiveCompanionObjects primitiveCompanionObjects = PrimitiveCompanionObjects.f36711a;
        String str = String.format("cp -f %s %s", Arrays.copyOf(new Object[]{src, dest}, 2));
        Intrinsics3.m34266f(str, "format(...)");
        String str2 = String.format("chmod 644 %s", Arrays.copyOf(new Object[]{dest}, 1));
        Intrinsics3.m34266f(str2, "format(...)");
        List<String> listM6354c = Scp343.f5406a.m6354c(new String[]{str, str2}, 2L);
        if (!listM6354c.isEmpty()) {
            throw new Exception("Error while copy a certificate: \n" + listM6354c);
        }
    }

    /* JADX INFO: renamed from: h */
    public final HttpsCertificateMoveResult m6510h() {
        HttpsCertificateMoveResult httpsCertificateMoveResultM6511i;
        Logger2 logger2 = f5538g;
        logger2.info("Copying certificate to the system store");
        RootState rootStateM6357f = Scp343.f5406a.m6357f();
        if (rootStateM6357f instanceof RootState.a) {
            httpsCertificateMoveResultM6511i = HttpsCertificateMoveResult.c.f5554b;
        } else {
            if (!(rootStateM6357f instanceof RootState.c)) {
                throw new NoWhenBranchMatchedException();
            }
            httpsCertificateMoveResultM6511i = m6511i(((RootState.c) rootStateM6357f).getRootType());
        }
        logger2.debug("Copy CA to system store result: " + httpsCertificateMoveResultM6511i.getMessageForLog());
        return httpsCertificateMoveResultM6511i;
    }

    /* JADX INFO: renamed from: i */
    public final HttpsCertificateMoveResult m6511i(RootState.b rootType) {
        CertKeyPair certKeyPairM6524v = m6524v();
        if (certKeyPairM6524v == null) {
            return HttpsCertificateMoveResult.a.f5552b;
        }
        File fileM6512j = m6512j("/data/misc/user/0/cacerts-added", certKeyPairM6524v);
        if (fileM6512j == null) {
            return HttpsCertificateMoveResult.b.f5553b;
        }
        Logger2 logger2 = f5538g;
        logger2.info("The certificate file path: " + fileM6512j.getPath());
        if (!m6496A(rootType, false)) {
            return HttpsCertificateMoveResult.f.f5556b;
        }
        String name = fileM6512j.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        String strM8982E = StringsJVM.m8982E(name, "\\.[0-9a-z]{1,2}$", ".0", false, 4, null);
        String str = m6526x(rootType) + File.separator + strM8982E;
        try {
            String absolutePath = fileM6512j.getAbsolutePath();
            Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
            m6509g(absolutePath, str);
            m6497B(strM8982E);
            HttpsCertificateMoveResult.e eVar = HttpsCertificateMoveResult.e.f5555b;
            logger2.info("The certificate has been copied");
            m6496A(rootType, true);
            return eVar;
        } catch (Throwable th) {
            try {
                f5538g.error("Error while copying certificate to the system store", th);
                return new HttpsCertificateMoveResult.d(th);
            } finally {
                m6496A(rootType, true);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final File m6512j(String systemStorePath, CertKeyPair certKeyPair) {
        String strSubstring;
        String strCertKeyPairToPEM = ProxyUtils.certKeyPairToPEM(certKeyPair.getPair());
        Intrinsics3.m34264d(strCertKeyPairToPEM);
        int iM9044c0 = Strings2.m9044c0(strCertKeyPairToPEM, "-----BEGIN PRIVATE KEY-----", 0, false, 6, null);
        if (iM9044c0 > 0) {
            Intrinsics3.m34264d(strCertKeyPairToPEM);
            strSubstring = strCertKeyPairToPEM.substring(0, iM9044c0);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        Certificate certificate = ProxyUtils.certKeyPairToKeyStoreEntry(certKeyPair.getPair()).getCertificate();
        X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
        if (x509Certificate == null) {
            f5538g.info("Can't cast to X509Certificate");
            return null;
        }
        byte[] encoded = x509Certificate.getIssuerX500Principal().getEncoded();
        Intrinsics3.m34266f(encoded, "getEncoded(...)");
        byte[] bArrM6528z = m6528z(encoded);
        if (bArrM6528z == null) {
            f5538g.error("Can't get md5 from certificate");
            return null;
        }
        PrimitiveCompanionObjects primitiveCompanionObjects = PrimitiveCompanionObjects.f36711a;
        String str = String.format("%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrM6528z[3]), Byte.valueOf(bArrM6528z[2]), Byte.valueOf(bArrM6528z[1]), Byte.valueOf(bArrM6528z[0])}, 4));
        Intrinsics3.m34266f(str, "format(...)");
        try {
            return m6514l(systemStorePath, str, certKeyPair.m6483a(), strSubstring);
        } catch (Throwable th) {
            f5538g.error("Failed to get certificate file", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final CertificateState m6513k() {
        OptionalHolder<String> optionalHolder;
        OptionalHolder<String> optionalHolder2;
        Logger2 logger2 = f5538g;
        logger2.info("Request 'find a CA certificate in the Key store' received");
        CertKeyPair certKeyPairM33053b = this.personalCertKeyPairBox.m33053b();
        CertKeyPair certKeyPairM33053b2 = this.intermediateCertKeyPairBox.m33053b();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null);
            Enumeration<String> enumerationAliases = keyStore.aliases();
            Intrinsics3.m34266f(enumerationAliases, "aliases(...)");
            Intrinsics3.m34264d(keyStore);
            logger2.info("Let's find system and user certificates");
            OptionalHolder<String> optionalHolder3 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder4 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder5 = new OptionalHolder<>(null, 1, null);
            OptionalHolder<String> optionalHolder6 = new OptionalHolder<>(null, 1, null);
            while (enumerationAliases.hasMoreElements() && (optionalHolder3.m1363a() == null || optionalHolder4.m1363a() == null || optionalHolder5.m1363a() == null || optionalHolder6.m1363a() == null)) {
                String strNextElement = enumerationAliases.nextElement();
                Certificate certificate = keyStore.getCertificate(strNextElement);
                X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
                if (x509Certificate != null) {
                    String name = x509Certificate.getSubjectDN().getName();
                    Intrinsics3.m34264d(name);
                    if (Strings2.m9014N(name, this.configurations.getRootCaName(), true)) {
                        Intrinsics3.m34264d(strNextElement);
                        optionalHolder = optionalHolder6;
                        optionalHolder2 = optionalHolder5;
                        m6506d(strNextElement, x509Certificate, certKeyPairM33053b, optionalHolder4, optionalHolder3, "personal");
                    } else {
                        optionalHolder = optionalHolder6;
                        optionalHolder2 = optionalHolder5;
                        if (Strings2.m9014N(name, this.configurations.getIntermediateRootCaName(), true)) {
                            Intrinsics3.m34264d(strNextElement);
                            m6506d(strNextElement, x509Certificate, certKeyPairM33053b2, optionalHolder, optionalHolder2, "intermediate");
                        }
                    }
                    optionalHolder6 = optionalHolder;
                    optionalHolder5 = optionalHolder2;
                }
            }
            CertificatesStorageState certificatesStorageState = new CertificatesStorageState(optionalHolder3.m1363a(), optionalHolder5.m1363a(), optionalHolder4.m1363a(), optionalHolder6.m1363a());
            String personalInUserAlias = certificatesStorageState.getPersonalInUserAlias();
            String intermediateInUserAlias = certificatesStorageState.getIntermediateInUserAlias();
            String personalInSystemAlias = certificatesStorageState.getPersonalInSystemAlias();
            String intermediateInSystemAlias = certificatesStorageState.getIntermediateInSystemAlias();
            f5538g.info("Found certificate aliases: personalUser=[" + personalInUserAlias + "] intermediateUser=[" + intermediateInUserAlias + "] personalSystem=[" + personalInSystemAlias + "] intermediateSystem=[" + intermediateInSystemAlias + "]");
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
            f5538g.error("The error occurred while finding a certificate store type", th);
        }
    }

    /* JADX INFO: renamed from: l */
    public final File m6514l(String storePath, String hashHex, byte[] rootDer, String rootPem) throws IOException {
        Collection<File> collectionM28624m;
        File[] fileArrListFiles = new File(storePath).listFiles();
        if (fileArrListFiles != null) {
            collectionM28624m = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    if (StringsJVM.m8988K(name, hashHex, false, 2, null)) {
                        collectionM28624m.add(file);
                    }
                }
            }
        } else {
            collectionM28624m = Collections4.m28624m();
        }
        for (File file2 : collectionM28624m) {
            Intrinsics3.m34264d(file2);
            if (Arrays.equals(rootDer, FileReadWrite2.m37605b(file2))) {
                return file2;
            }
            String strM37608e = FileReadWrite2.m37608e(file2, Charsets.UTF_8);
            if (rootPem != null && StringsJVM.m8988K(strM37608e, rootPem, false, 2, null)) {
                return file2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final CacheBox<CertKeyPair> m6515m(SecurityCertificateType securityCertificateType) {
        int i10 = c.f5548a[securityCertificateType.ordinal()];
        if (i10 == 1) {
            return this.personalCertKeyPairBox;
        }
        if (i10 == 2) {
            return this.intermediateCertKeyPairBox;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: n */
    public final String m6516n() {
        return this.storage.mo2208M3();
    }

    /* JADX INFO: renamed from: o */
    public final CertificateInfo m6517o() {
        return this.certificateInfoBox.m33053b();
    }

    /* JADX INFO: renamed from: p */
    public final CertificateInfo m6518p() throws Throwable {
        CertKeyPair certKeyPairM33053b;
        CertKeyPair certKeyPairM33053b2;
        CertificateState certificateStateM6513k = m6513k();
        if (certificateStateM6513k == CertificateState.PersonalNotInstalledIntermediateNotInstalled || (certKeyPairM33053b = this.personalCertKeyPairBox.m33053b()) == null || (certKeyPairM33053b2 = this.intermediateCertKeyPairBox.m33053b()) == null || !m6505J(certKeyPairM33053b, new e(this)) || !m6505J(certKeyPairM33053b2, new f(this))) {
            return null;
        }
        KeyStore.PrivateKeyEntry privateKeyEntryCertKeyPairToKeyStoreEntry = ProxyUtils.certKeyPairToKeyStoreEntry(certKeyPairM33053b.getPair());
        Certificate certificate = privateKeyEntryCertKeyPairToKeyStoreEntry != null ? privateKeyEntryCertKeyPairToKeyStoreEntry.getCertificate() : null;
        X509Certificate x509Certificate = certificate instanceof X509Certificate ? (X509Certificate) certificate : null;
        if (x509Certificate == null) {
            return null;
        }
        KeyStore.PrivateKeyEntry privateKeyEntryCertKeyPairToKeyStoreEntry2 = ProxyUtils.certKeyPairToKeyStoreEntry(certKeyPairM33053b2.getPair());
        Certificate certificate2 = privateKeyEntryCertKeyPairToKeyStoreEntry2 != null ? privateKeyEntryCertKeyPairToKeyStoreEntry2.getCertificate() : null;
        X509Certificate x509Certificate2 = certificate2 instanceof X509Certificate ? (X509Certificate) certificate2 : null;
        if (x509Certificate2 == null) {
            return null;
        }
        return new CertificateInfo(certificateStateM6513k, this.configurations.getRootCaName(), this.configurations.getIntermediateRootCaName(), certKeyPairM33053b, x509Certificate.getNotAfter(), certKeyPairM33053b2, x509Certificate2.getNotAfter());
    }

    /* JADX INFO: renamed from: q */
    public final CertKeyPair m6519q() {
        return this.intermediateCertKeyPairBox.m33053b();
    }

    /* JADX INFO: renamed from: r */
    public final String m6520r() {
        return this.storage.mo2198E3();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003d A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:2:0x0000, B:5:0x001f, B:9:0x0064, B:8:0x003d), top: B:13:0x0000 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003d, please report this as an issue */
    /* JADX INFO: renamed from: s */
    public final CertKeyPair m6521s(String certType, String keyPair, String rootCaName, Function1<? super String, Unit> saveCertKeyPair) {
        byte[][] bArrGenerateCACertKeyPair;
        try {
            Logger2 logger2 = f5538g;
            logger2.info("Let's get a " + certType + " CertKey pair from PEM");
            if (keyPair != null) {
                logger2.info("The " + certType + " CertKey pair is found in Storage, let's reuse it");
                bArrGenerateCACertKeyPair = ProxyUtils.certKeyPairFromPEM(keyPair);
                if (bArrGenerateCACertKeyPair == null) {
                    logger2.info("The " + certType + " CertKey pair not found in Storage, let's generate it and use to extract date from PEM");
                    bArrGenerateCACertKeyPair = ProxyUtils.generateCACertKeyPair(rootCaName);
                    String strCertKeyPairToPEM = ProxyUtils.certKeyPairToPEM(bArrGenerateCACertKeyPair);
                    Intrinsics3.m34266f(strCertKeyPairToPEM, "certKeyPairToPEM(...)");
                    saveCertKeyPair.invoke(strCertKeyPairToPEM);
                }
            } else {
                logger2.info("The " + certType + " CertKey pair not found in Storage, let's generate it and use to extract date from PEM");
                bArrGenerateCACertKeyPair = ProxyUtils.generateCACertKeyPair(rootCaName);
                String strCertKeyPairToPEM2 = ProxyUtils.certKeyPairToPEM(bArrGenerateCACertKeyPair);
                Intrinsics3.m34266f(strCertKeyPairToPEM2, "certKeyPairToPEM(...)");
                saveCertKeyPair.invoke(strCertKeyPairToPEM2);
            }
            Intrinsics3.m34264d(bArrGenerateCACertKeyPair);
            return new CertKeyPair(bArrGenerateCACertKeyPair);
        } catch (Throwable unused) {
            f5538g.error("The error occurred while generate " + certType + " CA certificate and private key");
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final CertKeyPair m6522t() {
        return m6521s("intermediate", m6520r(), this.configurations.getIntermediateRootCaName(), new g());
    }

    /* JADX INFO: renamed from: u */
    public final CertKeyPair m6523u() {
        return m6521s("personal", m6516n(), this.configurations.getRootCaName(), new h());
    }

    /* JADX INFO: renamed from: v */
    public final CertKeyPair m6524v() {
        return this.personalCertKeyPairBox.m33053b();
    }

    /* JADX INFO: renamed from: w */
    public final String m6525w(RootState.b rootType) {
        if (Intrinsics3.m34262b(rootType, RootState.b.a.C10931b.f5403a)) {
            if (m6527y("/sbin/.magisk/mirror/system_root")) {
                return "/sbin/.magisk/mirror/system_root";
            }
            return m6527y("/sbin/.magisk/mirror/system") ? "/sbin/.magisk/mirror/system" : "/dev/cQnUR/.magisk/block/system_root";
        }
        if (Intrinsics3.m34262b(rootType, RootState.b.a.C10930a.f5402a) || Intrinsics3.m34262b(rootType, RootState.b.C10932b.f5404a)) {
            return "/system";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: x */
    public final String m6526x(RootState.b rootType) {
        String strM6525w = m6525w(rootType);
        if (strM6525w.equals("/sbin/.magisk/mirror/system_root")) {
            strM6525w = strM6525w + "/system";
        }
        return strM6525w + "/etc/security/cacerts";
    }

    /* JADX INFO: renamed from: y */
    public final boolean m6527y(String dirPath) {
        try {
            return Strings2.m9018P(FileReadWrite2.m37608e(new File("/proc/mounts"), Charsets.UTF_8), dirPath, false, 2, null);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m6528z(byte[] bytes) {
        try {
            return MessageDigest.getInstance("MD5").digest(bytes);
        } catch (NoSuchAlgorithmException e10) {
            f5538g.error("Error occurred while getting md5: " + e10);
            return null;
        }
    }
}
