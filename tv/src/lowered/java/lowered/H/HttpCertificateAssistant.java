package lowered.H;

/** HttpCertificateAssistant.kt (H.e) */
public final class HttpCertificateAssistant {
    /** LH/e$b; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Lt1/B; */
    public Object storage;
    /** Ls1/a; */
    public Object configurations;
    /** Lm2/a; */
    public Object certificateInfoBox;
    /** Lm2/a; */
    public Object personalCertKeyPairBox;
    /** Lm2/a; */
    public Object intermediateCertKeyPairBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H.HttpCertificateAssistant$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H.HttpCertificateAssistant$b) o0).$init(o1);
        api.H.HttpCertificateAssistant.f = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.H.HttpCertificateAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.H.HttpCertificateAssistant.g = o0;
        return;
    }

    /** <init>(Lt1/B;Ls1/a;)V */
    public static void initialize(Object self, Object storage, Object configurations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0;
        long l2 = 0L;
        o0 = self;
        o1 = storage;
        o2 = configurations;
        o3 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
        o3 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        ((api.java.lang.Object) self).$init();
        ((api.H.HttpCertificateAssistant) o0).storage = o1;
        ((api.H.HttpCertificateAssistant) o0).configurations = o2;
        o1 = api.m2.CacheBox.$allocate();
        o5 = api.m2.CacheExpire$a.$allocate();
        l2 = 5000L;
        ((api.m2.CacheExpire$a) o5).$init(l2);
        o8 = api.H.HttpCertificateAssistant$c.$allocate();
        ((api.H.HttpCertificateAssistant$c) o8).$init(o0);
        i9 = 4;
        i10 = 0;
        o10 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o4 = o1;
        ((api.m2.CacheBox) o4).$init(o5, i6, i7, o8, i9, o10);
        ((api.H.HttpCertificateAssistant) o0).certificateInfoBox = o1;
        o1 = api.m2.CacheBox.$allocate();
        o3 = api.m2.CacheExpire$b.b;
        o15 = api.H.HttpCertificateAssistant$i.$allocate();
        ((api.H.HttpCertificateAssistant$i) o15).$init(o0);
        i16 = 6;
        i17 = 0;
        o17 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o11 = o1;
        o12 = o3;
        ((api.m2.CacheBox) o11).$init(o12, i13, i14, o15, i16, o17);
        ((api.H.HttpCertificateAssistant) o0).personalCertKeyPairBox = o1;
        o1 = api.m2.CacheBox.$allocate();
        o6 = api.H.HttpCertificateAssistant$h.$allocate();
        ((api.H.HttpCertificateAssistant$h) o6).$init(o0);
        i7 = 6;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = o1;
        ((api.m2.CacheBox) o2).$init(o3, i4, i5, o6, i7, o8);
        ((api.H.HttpCertificateAssistant) o0).intermediateCertKeyPairBox = o1;
        return;
    }

    /** a(LH/e;)LH/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.H.HttpCertificateAssistant) arg1).j();
        return arg1;
    }

    /** b(LH/e;)LH/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.H.HttpCertificateAssistant) arg1).m();
        return arg1;
    }

    /** c(LH/e;)LH/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.H.HttpCertificateAssistant) arg1).n();
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V */
    public static void d(Object self, Object arg1, Object x509Certificate, Object certKeyPair, Object systemAliasOptionalHolder, Object userAliasOptionalHolder, Object certType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.security.cert.Certificate) x509Certificate).getEncoded();
                    i1 = 0;
                    o1 = null;
                    if (certKeyPair == null) { block = 2; continue; }
                case 1:
                    certKeyPair = ((api.H.CertKeyPair) certKeyPair).a();
                    block = 3; continue;
                case 2:
                    certKeyPair = o1;
                case 3:
                    iA3 = api.java.util.Arrays.$equals(certKeyPair, o0);
                    if (iA3 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.H.HttpCertificateAssistant.g;
                    x509Certificate = ((api.java.security.cert.X509Certificate) x509Certificate).getSubjectDN();
                    x509Certificate = ((api.java.security.Principal) x509Certificate).getName();
                    certKeyPair = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) certKeyPair).$init();
                    systemAliasOptionalHolder = "The encoded forms doesn\'t equals for ";
                    ((api.java.lang.StringBuilder) certKeyPair).append(systemAliasOptionalHolder);
                    ((api.java.lang.StringBuilder) certKeyPair).append(certType);
                    systemAliasOptionalHolder = " certificate ";
                    ((api.java.lang.StringBuilder) certKeyPair).append(systemAliasOptionalHolder);
                    ((api.java.lang.StringBuilder) certKeyPair).append(x509Certificate);
                    x509Certificate = ((api.java.lang.StringBuilder) certKeyPair).$toString();
                    ((api.F2.Logger) arg1).debug(x509Certificate);
                    block = 12; continue;
                case 5:
                    x509Certificate = api.H.HttpCertificateAssistant.g;
                    certKeyPair = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) certKeyPair).$init();
                    o0 = "The AdGuard ";
                    ((api.java.lang.StringBuilder) certKeyPair).append(o0);
                    ((api.java.lang.StringBuilder) certKeyPair).append(certType);
                    o0 = " certificate is stored by alias: ";
                    ((api.java.lang.StringBuilder) certKeyPair).append(o0);
                    ((api.java.lang.StringBuilder) certKeyPair).append(arg1);
                    certKeyPair = ((api.java.lang.StringBuilder) certKeyPair).$toString();
                    ((api.F2.Logger) x509Certificate).debug(certKeyPair);
                    iA3 = 0;
                    certKeyPair = null;
                    i0 = 2;
                    o2 = "system";
                    iA3 = api.V7.o.K(arg1, o2, iA3, i0, o1);
                    o0 = "The ";
                    if (iA3 == 0) { block = 9; continue; }
                case 6:
                    certKeyPair = ((api.y4.OptionalHolder) systemAliasOptionalHolder).a();
                    if (certKeyPair == null) { block = 8; continue; }
                case 7:
                    certKeyPair = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) certKeyPair).$init();
                    ((api.java.lang.StringBuilder) certKeyPair).append(o0);
                    ((api.java.lang.StringBuilder) certKeyPair).append(certType);
                    userAliasOptionalHolder = " certificate has already been stored in system certificates";
                    ((api.java.lang.StringBuilder) certKeyPair).append(userAliasOptionalHolder);
                    certKeyPair = ((api.java.lang.StringBuilder) certKeyPair).$toString();
                    ((api.F2.Logger) x509Certificate).debug(certKeyPair);
                case 8:
                    ((api.y4.OptionalHolder) systemAliasOptionalHolder).d(arg1);
                    block = 12; continue;
                case 9:
                    certKeyPair = ((api.y4.OptionalHolder) userAliasOptionalHolder).a();
                    if (certKeyPair == null) { block = 11; continue; }
                case 10:
                    certKeyPair = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) certKeyPair).$init();
                    ((api.java.lang.StringBuilder) certKeyPair).append(o0);
                    ((api.java.lang.StringBuilder) certKeyPair).append(certType);
                    systemAliasOptionalHolder = " certificate has already been stored in user certificates";
                    ((api.java.lang.StringBuilder) certKeyPair).append(systemAliasOptionalHolder);
                    certKeyPair = ((api.java.lang.StringBuilder) certKeyPair).$toString();
                    ((api.F2.Logger) x509Certificate).debug(certKeyPair);
                case 11:
                    ((api.y4.OptionalHolder) userAliasOptionalHolder).d(arg1);
                case 12:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.H.HttpCertificateAssistant) self).intermediateCertKeyPairBox;
        ((api.m2.CacheBox) o0).g();
        o0 = ((api.H.HttpCertificateAssistant) self).certificateInfoBox;
        ((api.m2.CacheBox) o0).g();
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        i1 = 0;
        o1 = null;
        ((api.t1.HttpsFilteringSettingsStorage) o0).i(o1);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.H.HttpCertificateAssistant) self).personalCertKeyPairBox;
        ((api.m2.CacheBox) o0).g();
        o0 = ((api.H.HttpCertificateAssistant) self).certificateInfoBox;
        ((api.m2.CacheBox) o0).g();
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        i1 = 0;
        o1 = null;
        ((api.t1.HttpsFilteringSettingsStorage) o0).d(o1);
        return;
    }

    /** g()LH/c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i3 = 0, i4 = 0, i12 = 0, i14 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o0 = api.H.HttpCertificateAssistant.g;
                    o1 = "Request \'find a CA certificate in the Key store\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o1 = ((api.H.HttpCertificateAssistant) o8).personalCertKeyPairBox;
                    o1 = ((api.m2.CacheBox) o1).b();
                    o9 = o1;
                    o9 = bridge.Runtime.cast(o9, api.H.CertKeyPair.class);
                    o1 = ((api.H.HttpCertificateAssistant) o8).intermediateCertKeyPairBox;
                    o1 = ((api.m2.CacheBox) o1).b();
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.H.CertKeyPair.class);
                case 1:
                    try {
                        o1 = "AndroidCAStore";
                        o11 = api.java.security.KeyStore.getInstance(o1);
                        i12 = 0;
                        o12 = null;
                        ((api.java.security.KeyStore) o11).load(o12);
                        o13 = ((api.java.security.KeyStore) o11).aliases();
                        o1 = "aliases(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o13, o1);
                        api.kotlin.jvm.internal.Intrinsics.c(o11);
                        o1 = "Let\'s find system and user certificates";
                        ((api.F2.Logger) o0).info(o1);
                        o0 = api.y4.OptionalHolder.$allocate();
                        i14 = 1;
                        ((api.y4.OptionalHolder) o0).$init(o12, i14, o12);
                        o15 = api.y4.OptionalHolder.$allocate();
                        ((api.y4.OptionalHolder) o15).$init(o12, i14, o12);
                        o7 = api.y4.OptionalHolder.$allocate();
                        ((api.y4.OptionalHolder) o7).$init(o12, i14, o12);
                        o6 = api.y4.OptionalHolder.$allocate();
                        ((api.y4.OptionalHolder) o6).$init(o12, i14, o12);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Enumeration) o13).hasMoreElements();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.y4.OptionalHolder) o0).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y4.OptionalHolder) o15).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.y4.OptionalHolder) o7).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.y4.OptionalHolder) o6).a();
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o17 = o6;
                        o18 = o7;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 68; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.java.util.Enumeration) o13).nextElement();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o1 = ((api.java.security.KeyStore) o11).getCertificate(o2);
                        i3 = (o1 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.java.security.cert.X509Certificate.class);
                        o3 = o1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o3 = o12;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        if (o3 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o1 = ((api.java.security.cert.X509Certificate) o3).getSubjectDN();
                        o1 = ((api.java.security.Principal) o1).getName();
                        api.kotlin.jvm.internal.Intrinsics.c(o1);
                        o4 = ((api.H.HttpCertificateAssistant) o8).configurations;
                        o4 = ((api.s1.Configurations) o4).f();
                        i4 = api.V7.o.N(o1, o4, i14);
                        if (i4 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        o16 = "personal";
                        o1 = self;
                        o4 = o9;
                        o5 = o15;
                        o17 = o6;
                        o6 = o0;
                        o18 = o7;
                        o7 = o16;
                        ((api.H.HttpCertificateAssistant) o1).d(o2, o3, o4, o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o6 = o17;
                        o7 = o18;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        o17 = o6;
                        o18 = o7;
                        o4 = ((api.H.HttpCertificateAssistant) o8).configurations;
                        o4 = ((api.s1.Configurations) o4).j();
                        i1 = api.V7.o.N(o1, o4, i14);
                        if (i1 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        o7 = "intermediate";
                        o1 = self;
                        o4 = o10;
                        o5 = o17;
                        o6 = o18;
                        ((api.H.HttpCertificateAssistant) o1).d(o2, o3, o4, o5, o6, o7);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        o1 = api.H.HttpCertificateAssistant$a.$allocate();
                        o0 = ((api.y4.OptionalHolder) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        o2 = ((api.y4.OptionalHolder) o18).a();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = ((api.y4.OptionalHolder) o15).a();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        o4 = ((api.y4.OptionalHolder) o17).a();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        ((api.H.HttpCertificateAssistant$a) o1).$init(o0, o2, o3, o4);
                        o0 = ((api.H.HttpCertificateAssistant$a) o1).a();
                        o2 = ((api.H.HttpCertificateAssistant$a) o1).b();
                        o3 = ((api.H.HttpCertificateAssistant$a) o1).c();
                        o1 = ((api.H.HttpCertificateAssistant$a) o1).d();
                        o4 = api.H.HttpCertificateAssistant.g;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Found certificate aliases: personalUser=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o6 = "] intermediateUser=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o6 = "] personalSystem=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o6 = "] intermediateSystem=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o1);
                        o6 = "]";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.F2.Logger) o4).info(o5);
                        if (o3 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        if (o0 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        if (o1 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        if (o3 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    try {
                        if (o1 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        if (o2 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    try {
                        if (o0 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    try {
                        if (o1 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 31:
                    try {
                        if (o2 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 32:
                    try {
                        o0 = api.H.CertificateState.PersonalInUserStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 33:
                    try {
                        if (o3 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 34:
                    try {
                        if (o0 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 35:
                    try {
                        if (o1 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 36:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemAndUserStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 37:
                    try {
                        if (o3 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 38:
                    try {
                        if (o0 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 39:
                    try {
                        if (o2 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 40:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemAndUserStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 41:
                    try {
                        if (o1 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 42:
                    try {
                        if (o2 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 43:
                    try {
                        o0 = api.H.CertificateState.PersonalNotInstalledIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 44:
                    try {
                        if (o3 == null) { block = 47; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 45:
                    try {
                        if (o1 == null) { block = 47; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 46:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 47:
                    try {
                        if (o0 == null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 48:
                    try {
                        if (o1 == null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 49:
                    try {
                        o0 = api.H.CertificateState.PersonalInUserStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 50:
                    try {
                        if (o3 == null) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 51:
                    try {
                        if (o2 == null) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 52:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 53:
                    try {
                        if (o0 == null) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 54:
                    try {
                        if (o2 == null) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 55:
                    try {
                        o0 = api.H.CertificateState.PersonalInUserStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 56:
                    try {
                        if (o3 == null) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 57:
                    try {
                        if (o0 == null) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 58:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemAndUserStorageIntermediateNotInstalled;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 59:
                    try {
                        if (o1 == null) { block = 61; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 60:
                    try {
                        o0 = api.H.CertificateState.PersonalNotInstalledIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 61:
                    try {
                        if (o2 == null) { block = 63; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 62:
                    try {
                        o0 = api.H.CertificateState.PersonalNotInstalledIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 63:
                    try {
                        if (o3 == null) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 64:
                    try {
                        o0 = api.H.CertificateState.PersonalInSystemStorageIntermediateNotInstalled;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 65:
                    try {
                        if (o0 == null) { block = 69; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 66:
                    try {
                        o0 = api.H.CertificateState.PersonalInUserStorageIntermediateNotInstalled;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 67:
                    return o0;
                case 68:
                    o1 = api.H.HttpCertificateAssistant.g;
                    o2 = "The error occurred while finding a certificate store type";
                    ((api.F2.Logger) o1).error(o2, o0);
                case 69:
                    o0 = api.H.CertificateState.PersonalNotInstalledIntermediateNotInstalled;
                    return o0;
            }
        }
    }

    /** h()Ljava/lang/String; */
    public static Object getCertKeyPairInPem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).f();
        return o0;
    }

    /** i()LH/b; */
    public static Object getCertificateInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).certificateInfoBox;
        o0 = ((api.m2.CacheBox) o0).b();
        o0 = bridge.Runtime.cast(o0, api.H.CertificateInfo.class);
        return o0;
    }

    /** j()LH/b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.H.HttpCertificateAssistant) self).g();
                    o0 = api.H.CertificateState.PersonalNotInstalledIntermediateNotInstalled;
                    i2 = 0;
                    o2 = null;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = ((api.H.HttpCertificateAssistant) self).personalCertKeyPairBox;
                    o0 = ((api.m2.CacheBox) o0).b();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.H.CertKeyPair.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o0 = ((api.H.HttpCertificateAssistant) self).intermediateCertKeyPairBox;
                    o0 = ((api.m2.CacheBox) o0).b();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.H.CertKeyPair.class);
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    o0 = api.H.HttpCertificateAssistant$d.$allocate();
                    ((api.H.HttpCertificateAssistant$d) o0).$init(self);
                    i0 = ((api.H.HttpCertificateAssistant) self).r(o4, o0);
                    if (i0 == 0) { block = 26; continue; }
                case 7:
                    o0 = api.H.HttpCertificateAssistant$e.$allocate();
                    ((api.H.HttpCertificateAssistant$e) o0).$init(self);
                    i0 = ((api.H.HttpCertificateAssistant) self).r(o6, o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 26; continue;
                case 9:
                    o0 = ((api.H.CertKeyPair) o4).b();
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToKeyStoreEntry(o0);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.security.KeyStore$PrivateKeyEntry) o0).getCertificate();
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    i3 = (o0 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.java.security.cert.X509Certificate.class);
                    block = 15; continue;
                case 14:
                    o0 = o2;
                case 15:
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return o2;
                case 17:
                    o3 = ((api.H.CertKeyPair) o6).b();
                    o3 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToKeyStoreEntry(o3);
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.security.KeyStore$PrivateKeyEntry) o3).getCertificate();
                    block = 20; continue;
                case 19:
                    o3 = o2;
                case 20:
                    i5 = (o3 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    o3 = bridge.Runtime.cast(o3, api.java.security.cert.X509Certificate.class);
                    block = 23; continue;
                case 22:
                    o3 = o2;
                case 23:
                    if (o3 != null) { block = 25; continue; }
                case 24:
                    return o2;
                case 25:
                    o8 = api.H.CertificateInfo.$allocate();
                    o2 = ((api.H.HttpCertificateAssistant) self).configurations;
                    o2 = ((api.s1.Configurations) o2).f();
                    o5 = ((api.H.HttpCertificateAssistant) self).configurations;
                    o5 = ((api.s1.Configurations) o5).j();
                    o7 = ((api.java.security.cert.X509Certificate) o0).getNotAfter();
                    o9 = ((api.java.security.cert.X509Certificate) o3).getNotAfter();
                    o0 = o8;
                    o3 = o5;
                    o5 = o7;
                    o7 = o9;
                    ((api.H.CertificateInfo) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
                case 26:
                    return o2;
            }
        }
    }

    /** k()Ljava/lang/String; */
    public static Object getIntermediateCertKeyPairInPem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).a();
        return o0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a; */
    public static Object l(Object self, Object certType, Object keyPair, Object rootCaName, Object saveCertKeyPair) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.H.HttpCertificateAssistant.g;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Let\'s get a ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(certType);
                        o2 = " CertKey pair from PEM";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.F2.Logger) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    o1 = "The ";
                    if (keyPair == null) { block = 4; continue; }
                case 2:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        ((api.java.lang.StringBuilder) o2).append(certType);
                        o3 = " CertKey pair is found in Storage, let\'s reuse it";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o0).info(o2);
                        keyPair = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairFromPEM(keyPair);
                        if (keyPair == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        keyPair = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) keyPair).$init();
                        ((api.java.lang.StringBuilder) keyPair).append(o1);
                        ((api.java.lang.StringBuilder) keyPair).append(certType);
                        o1 = " CertKey pair not found in Storage, let\'s generate it and use to extract date from PEM";
                        ((api.java.lang.StringBuilder) keyPair).append(o1);
                        keyPair = ((api.java.lang.StringBuilder) keyPair).$toString();
                        ((api.F2.Logger) o0).info(keyPair);
                        keyPair = api.com.adguard.corelibs.proxy.ProxyUtils.generateCACertKeyPair(rootCaName);
                        rootCaName = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToPEM(keyPair);
                        o0 = "certKeyPairToPEM(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(rootCaName, o0);
                        ((api.kotlin.jvm.functions.Function1) saveCertKeyPair).invoke(rootCaName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        rootCaName = api.H.CertKeyPair.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.c(keyPair);
                        ((api.H.CertKeyPair) rootCaName).$init(keyPair);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return rootCaName;
                case 7:
                    keyPair = api.H.HttpCertificateAssistant.g;
                    rootCaName = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) rootCaName).$init();
                    saveCertKeyPair = "The error occurred while generate ";
                    ((api.java.lang.StringBuilder) rootCaName).append(saveCertKeyPair);
                    ((api.java.lang.StringBuilder) rootCaName).append(certType);
                    certType = " CA certificate and private key";
                    ((api.java.lang.StringBuilder) rootCaName).append(certType);
                    certType = ((api.java.lang.StringBuilder) rootCaName).$toString();
                    ((api.F2.Logger) keyPair).error(certType);
                    iA1 = 0;
                    certType = null;
                    return certType;
            }
        }
    }

    /** m()LH/a; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).getIntermediateCertKeyPairInPem();
        o1 = ((api.H.HttpCertificateAssistant) self).configurations;
        o1 = ((api.s1.Configurations) o1).j();
        o2 = api.H.HttpCertificateAssistant$f.$allocate();
        ((api.H.HttpCertificateAssistant$f) o2).$init(self);
        o3 = "intermediate";
        o0 = ((api.H.HttpCertificateAssistant) self).l(o3, o0, o1, o2);
        return o0;
    }

    /** n()LH/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).getCertKeyPairInPem();
        o1 = ((api.H.HttpCertificateAssistant) self).configurations;
        o1 = ((api.s1.Configurations) o1).f();
        o2 = api.H.HttpCertificateAssistant$g.$allocate();
        ((api.H.HttpCertificateAssistant$g) o2).$init(self);
        o3 = "personal";
        o0 = ((api.H.HttpCertificateAssistant) self).l(o3, o0, o1, o2);
        return o0;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).certificateInfoBox;
        ((api.m2.CacheBox) o0).g();
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void setCertKeyPairInPem(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        ((api.t1.HttpsFilteringSettingsStorage) o0).d(arg1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void setIntermediateCertKeyPairInPem(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpCertificateAssistant) self).storage;
        ((api.t1.HttpsFilteringSettingsStorage) o0).i(arg1);
        return;
    }

    /** r(LH/a;LB6/a;)Z */
    public static int r(Object self, Object certKeyPair, Object clearCertKeyPair) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.CertKeyPair) certKeyPair).a();
                    certKeyPair = ((api.H.CertKeyPair) certKeyPair).c();
                    certKeyPair = api.com.adguard.corelibs.proxy.ProxyUtils.validateCertKeyPair(o0, certKeyPair);
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils$CAValidationStatus.OK;
                    if (certKeyPair != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    certKeyPair = null;
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.B6.Functions$a) clearCertKeyPair).invoke();
                case 5:
                    return iA1;
            }
        }
    }
}
