package p416n1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7._Arrays;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n1.a, reason: use source file name */
/* JADX INFO: compiled from: CertificateInfoConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Ln1/a;", "", "<init>", "()V", "", "bytes", "", "c", "([B)Ljava/lang/String;", "algorithm", "b", "([BLjava/lang/String;)Ljava/lang/String;", "Ljava/security/cert/X509Certificate;", "x509", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/security/cert/X509Certificate;)Ljava/util/List;", "separator", "a", "LC3/n;", "LC3/n;", "LOG", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CertificateInfoConverter {

    /* JADX INFO: renamed from: a */
    public static final CertificateInfoConverter f37533a = new CertificateInfoConverter();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(CertificateInfoConverter.class));

    /* JADX INFO: renamed from: n1.a$a */
    /* JADX INFO: compiled from: CertificateInfoConverter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "byte", "", "a", "(B)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f37535e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m35364a(byte b10) {
            String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            Intrinsics3.m34266f(str, "format(...)");
            return str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b10) {
            return m35364a(b10.byteValue());
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m35360b(byte[] bytes, String algorithm) {
        Intrinsics3.m34267g(bytes, "bytes");
        Intrinsics3.m34267g(algorithm, "algorithm");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            messageDigest.update(bytes);
            return f37533a.m35363a(messageDigest.digest(), " ");
        } catch (Throwable th) {
            LOG.mo1130n("Cannot get SHA-fingerprint, caught an " + th.getMessage());
            return null;
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: c */
    public static final String m35361c(byte[] bytes) {
        return f37533a.m35363a(bytes, ":");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final List<String> m35362d(X509Certificate x509) {
        Collection<List<?>> subjectAlternativeNames;
        String str;
        ArrayList arrayList = null;
        if (x509 != null && (subjectAlternativeNames = x509.getSubjectAlternativeNames()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = subjectAlternativeNames.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                if (list.size() == 2) {
                    Object obj = list.get(0);
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    Object obj2 = list.get(1);
                    Tuples tuplesM27680a = Tuples3.m27680a(num, obj2 instanceof String ? (String) obj2 : null);
                    Integer num2 = (Integer) tuplesM27680a.m27664a();
                    str = (String) tuplesM27680a.m27665b();
                    if ((num2 == null || num2.intValue() != 2) && (num2 == null || num2.intValue() != 7)) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? Collections4.m28624m() : arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final String m35363a(byte[] bytes, String separator) {
        String strM28495c0;
        return (bytes == null || (strM28495c0 = _Arrays.m28495c0(bytes, separator, null, null, 0, null, a.f37535e, 30, null)) == null) ? "" : strM28495c0;
    }
}
