package com.adguard.corelibs.proxy;

import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.network.FakeDns;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.utils.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyUtils {
    private static DefaultFilteringSettings DEFAULT_FILTERING_SETTINGS = null;
    private static final String ISRG_Root_X1 = "-----BEGIN CERTIFICATE-----\nMIIFazCCA1OgAwIBAgIRAIIQz7DSQONZRGPgu2OCiwAwDQYJKoZIhvcNAQELBQAw\nTzELMAkGA1UEBhMCVVMxKTAnBgNVBAoTIEludGVybmV0IFNlY3VyaXR5IFJlc2Vh\ncmNoIEdyb3VwMRUwEwYDVQQDEwxJU1JHIFJvb3QgWDEwHhcNMTUwNjA0MTEwNDM4\nWhcNMzUwNjA0MTEwNDM4WjBPMQswCQYDVQQGEwJVUzEpMCcGA1UEChMgSW50ZXJu\nZXQgU2VjdXJpdHkgUmVzZWFyY2ggR3JvdXAxFTATBgNVBAMTDElTUkcgUm9vdCBY\nMTCCAiIwDQYJKoZIhvcNAQEBBQADggIPADCCAgoCggIBAK3oJHP0FDfzm54rVygc\nh77ct984kIxuPOZXoHj3dcKi/vVqbvYATyjb3miGbESTtrFj/RQSa78f0uoxmyF+\n0TM8ukj13Xnfs7j/EvEhmkvBioZxaUpmZmyPfjxwv60pIgbz5MDmgK7iS4+3mX6U\nA5/TR5d8mUgjU+g4rk8Kb4Mu0UlXjIB0ttov0DiNewNwIRt18jA8+o+u3dpjq+sW\nT8KOEUt+zwvo/7V3LvSye0rgTBIlDHCNAymg4VMk7BPZ7hm/ELNKjD+Jo2FR3qyH\nB5T0Y3HsLuJvW5iB4YlcNHlsdu87kGJ55tukmi8mxdAQ4Q7e2RCOFvu396j3x+UC\nB5iPNgiV5+I3lg02dZ77DnKxHZu8A/lJBdiB3QW0KtZB6awBdpUKD9jf1b0SHzUv\nKBds0pjBqAlkd25HN7rOrFleaJ1/ctaJxQZBKT5ZPt0m9STJEadao0xAH0ahmbWn\nOlFuhjuefXKnEgV4We0+UXgVCwOPjdAvBbI+e0ocS3MFEvzG6uBQE3xDk3SzynTn\njh8BCNAw1FtxNrQHusEwMFxIt4I7mKZ9YIqioymCzLq9gwQbooMDQaHWBfEbwrbw\nqHyGO0aoSCqI3Haadr8faqU9GY/rOPNk3sgrDQoo//fb4hVC1CLQJ13hef4Y53CI\nrU7m2Ys6xt0nUW7/vGT1M0NPAgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNV\nHRMBAf8EBTADAQH/MB0GA1UdDgQWBBR5tFnme7bl5AFzgAiIyBpY9umbbjANBgkq\nhkiG9w0BAQsFAAOCAgEAVR9YqbyyqFDQDLHYGmkgJykIrGF1XIpu+ILlaS/V9lZL\nubhzEFnTIZd+50xx+7LSYK05qAvqFyFWhfFQDlnrzuBZ6brJFe+GnY+EgPbk6ZGQ\n3BebYhtF8GaV0nxvwuo77x/Py9auJ/GpsMiu/X1+mvoiBOv/2X/qkSsisRcOj/KK\nNFtY2PwByVS5uCbMiogziUwthDyC3+6WVwW6LLv3xLfHTjuCvjHIInNzktHCgKQ5\nORAzI4JMPJ+GslWYHb4phowim57iaztXOoJwTdwJx4nLCgdNbOhdjsnvzqvHu7Ur\nTkXWStAmzOVyyghqpZXjFaH3pO3JLF+l+/+sKAIuvtd7u+Nxe5AW0wdeRlN8NwdC\njNPElpzVmbUq4JUagEiuTDkHzsxHpFKVK7q4+63SM1N95R1NbdWhscdCb+ZAJzVc\noyi3B43njTOQ5yOf+1CceWxG1bQVs5ZufpsMljq4Ui0/1lvh+wjChP4kqKOJ2qxq\n4RgqsahDYVvTH9w7jXbyLeiNdd8XM2w9U/t7y0Ff/9yi0GE44Za4rF2LN9d11TPA\nmRGunUHBcnWEvgJBQl9nJEiU0Zsnvgc/ubhPgXRR4Xq37Z0j4r7g1SgEEzwxA57d\nemyPxgcYxn/eR44/KJ4EBs+lVDR3veyJm+kXQ99b21/+jh5Xos1AnX5iItreGCc=\n-----END CERTIFICATE-----\n";
    private static final NativeLogger.Facade LOG;

    public enum CAValidationStatus {
        OK,
        INVALID_CERT,
        INVALID_KEY,
        EXPIRED,
        KEY_DOES_NOT_MATCH_CERT
    }

    public interface ProxySocketProtector {
        boolean protect(int i10);
    }

    public enum TestProxyStatus {
        SUCCESS(0),
        TCP_FAILED(1),
        UDP_FAILED(2);

        private static final Map<Integer, TestProxyStatus> map = new HashMap();
        private final int code;

        static {
            for (TestProxyStatus testProxyStatus : values()) {
                map.put(Integer.valueOf(testProxyStatus.code), testProxyStatus);
            }
        }

        TestProxyStatus(int i10) {
            this.code = i10;
        }

        public static TestProxyStatus getByCode(int i10) {
            TestProxyStatus testProxyStatus = map.get(Integer.valueOf(i10));
            if (testProxyStatus != null) {
                return testProxyStatus;
            }
            throw new IllegalArgumentException("Invalid test proxy status code " + i10);
        }

        public int getCode() {
            return this.code;
        }
    }

    static {
        CoreLibs.load();
        LOG = NativeLogger.getFacade(ProxyUtils.class);
        DEFAULT_FILTERING_SETTINGS = null;
    }

    public static native byte[][] certKeyPairFromPEM(String str);

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x003f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:64), block:B:11:0x003f */
    public static KeyStore.PrivateKeyEntry certKeyPairToKeyStoreEntry(byte[][] bArr) throws Throwable {
        Closeable closeable;
        ByteArrayInputStream byteArrayInputStream;
        Closeable closeable2 = null;
        try {
            if (bArr == null) {
                LOG.warn("Can't generate certificate", new Object[0]);
                return null;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                byteArrayInputStream = new ByteArrayInputStream(bArr[0]);
                try {
                    KeyStore.PrivateKeyEntry privateKeyEntry = new KeyStore.PrivateKeyEntry(KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArr[1])), new Certificate[]{certificateFactory.generateCertificate(byteArrayInputStream)});
                    IOUtils.closeQuietly(byteArrayInputStream);
                    return privateKeyEntry;
                } catch (NoSuchAlgorithmException e10) {
                    e = e10;
                    LOG.warn("Can't read generated cert-key pair", e);
                    IOUtils.closeQuietly(byteArrayInputStream);
                    return null;
                } catch (CertificateException e11) {
                    e = e11;
                    LOG.warn("Can't read generated cert-key pair", e);
                    IOUtils.closeQuietly(byteArrayInputStream);
                    return null;
                } catch (InvalidKeySpecException e12) {
                    e = e12;
                    LOG.warn("Can't read generated cert-key pair", e);
                    IOUtils.closeQuietly(byteArrayInputStream);
                    return null;
                }
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                byteArrayInputStream = null;
                LOG.warn("Can't read generated cert-key pair", e);
                IOUtils.closeQuietly(byteArrayInputStream);
                return null;
            } catch (CertificateException e14) {
                e = e14;
                byteArrayInputStream = null;
                LOG.warn("Can't read generated cert-key pair", e);
                IOUtils.closeQuietly(byteArrayInputStream);
                return null;
            } catch (InvalidKeySpecException e15) {
                e = e15;
                byteArrayInputStream = null;
                LOG.warn("Can't read generated cert-key pair", e);
                IOUtils.closeQuietly(byteArrayInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                IOUtils.closeQuietly(closeable2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    public static native String certKeyPairToPEM(byte[][] bArr);

    public static native void crash();

    public static native void dnsChangedNotify();

    public static native void flushReachabilityCache();

    public static native byte[][] generateCACertKeyPair(String str);

    public static byte[][] getCertificates() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore == null) {
                return null;
            }
            keyStore.load(null, null);
            ArrayList<X509Certificate> arrayList = new ArrayList();
            Enumeration<String> enumerationAliases = keyStore.aliases();
            while (enumerationAliases.hasMoreElements()) {
                arrayList.add((X509Certificate) keyStore.getCertificate(enumerationAliases.nextElement()));
            }
            arrayList.add(pemToX509(ISRG_Root_X1));
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Date date = new Date();
            for (X509Certificate x509Certificate : arrayList) {
                if (x509Certificate.getNotAfter().after(date)) {
                    arrayList2.add(x509Certificate.getEncoded());
                }
            }
            return (byte[][]) arrayList2.toArray(new byte[0][]);
        } catch (Exception e10) {
            LOG.error(e10.toString(), new Object[0]);
            e10.printStackTrace();
            return null;
        }
    }

    public static Integer getConnectionUIDBySourceAddress(InetSocketAddress inetSocketAddress) {
        int connectionUIDBySourceAddress0 = getConnectionUIDBySourceAddress0(inetSocketAddress.getAddress().getAddress(), inetSocketAddress.getPort());
        if (connectionUIDBySourceAddress0 != -1) {
            return Integer.valueOf(connectionUIDBySourceAddress0);
        }
        return null;
    }

    private static native int getConnectionUIDBySourceAddress0(byte[] bArr, int i10);

    public static synchronized DefaultFilteringSettings getDefaultFilteringSettings() {
        try {
            if (DEFAULT_FILTERING_SETTINGS == null) {
                DEFAULT_FILTERING_SETTINGS = getDefaultFilteringSettings0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return DEFAULT_FILTERING_SETTINGS;
    }

    private static native DefaultFilteringSettings getDefaultFilteringSettings0();

    public static InetSocketAddress getSocketLocalAddress(int i10) {
        Object[] socketLocalAddress0 = getSocketLocalAddress0(i10);
        return new InetSocketAddress(InetAddress.getByAddress((byte[]) socketLocalAddress0[0]), ((int[]) socketLocalAddress0[1])[0]);
    }

    private static native Object[] getSocketLocalAddress0(int i10);

    public static native boolean isRuleValid(String str);

    private static X509Certificate pemToX509(String str) {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(str.getBytes()));
    }

    public static native void setFakeDnsForOutboundProxy(FakeDns fakeDns);

    public static TestProxyStatus testProxy(OutboundProxyConfig outboundProxyConfig, int i10, ProxySocketProtector proxySocketProtector) {
        return TestProxyStatus.getByCode(testProxy0(outboundProxyConfig, i10, proxySocketProtector, getCertificates()));
    }

    private static native int testProxy0(OutboundProxyConfig outboundProxyConfig, int i10, ProxySocketProtector proxySocketProtector, byte[][] bArr);

    public static native String tlsVersionCodeToString(int i10);

    public static CAValidationStatus validateCertKeyPair(byte[] bArr, byte[] bArr2) {
        return CAValidationStatus.values()[validateCertKeyPair0(bArr, bArr2)];
    }

    public static native int validateCertKeyPair0(byte[] bArr, byte[] bArr2);
}
