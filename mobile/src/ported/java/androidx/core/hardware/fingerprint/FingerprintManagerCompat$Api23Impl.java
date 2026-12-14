package androidx.core.hardware.fingerprint;

/** FingerprintManagerCompat.java */
class FingerprintManagerCompat$Api23Impl {
    private FingerprintManagerCompat$Api23Impl() {}

    public static void authenticate(Object object, Object object2, android.os.CancellationSignal cancellationSignal, int value, Object object3, android.os.Handler handler) {
        android.hardware.fingerprint.FingerprintManager fingerprintManager = (android.hardware.fingerprint.FingerprintManager) object;
        android.hardware.fingerprint.FingerprintManager.CryptoObject cryptoObject = (android.hardware.fingerprint.FingerprintManager.CryptoObject) object2;
        android.hardware.fingerprint.FingerprintManager.AuthenticationCallback authenticationCallback = (android.hardware.fingerprint.FingerprintManager.AuthenticationCallback) object3;
        fingerprintManager.authenticate(cryptoObject, cancellationSignal, value, authenticationCallback, handler);
    }

    public static android.hardware.fingerprint.FingerprintManager.CryptoObject getCryptoObject(Object object) {
        android.hardware.fingerprint.FingerprintManager.AuthenticationResult authenticationResult = (android.hardware.fingerprint.FingerprintManager.AuthenticationResult) object;
        return authenticationResult.getCryptoObject();
    }

    public static android.hardware.fingerprint.FingerprintManager getFingerprintManagerOrNull(android.content.Context context) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        boolean flag = packageManager.hasSystemFeature("android.hardware.fingerprint");
        if (!flag) {
            return null;
        }
        Class type = android.hardware.fingerprint.FingerprintManager.class;
        Object object = context.getSystemService(type);
        return (android.hardware.fingerprint.FingerprintManager) object;
    }

    public static boolean hasEnrolledFingerprints(Object object) {
        android.hardware.fingerprint.FingerprintManager fingerprintManager = (android.hardware.fingerprint.FingerprintManager) object;
        return fingerprintManager.hasEnrolledFingerprints();
    }

    public static boolean isHardwareDetected(Object object) {
        android.hardware.fingerprint.FingerprintManager fingerprintManager = (android.hardware.fingerprint.FingerprintManager) object;
        return fingerprintManager.isHardwareDetected();
    }

    public static androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject unwrapCryptoObject(Object object) {
        android.hardware.fingerprint.FingerprintManager.CryptoObject cryptoObject = (android.hardware.fingerprint.FingerprintManager.CryptoObject) object;
        if (cryptoObject != null) {
            javax.crypto.Cipher cipher = cryptoObject.getCipher();
            if (cipher == null) {
                java.security.Signature signature = cryptoObject.getSignature();
                if (signature == null) {
                    javax.crypto.Mac mac = cryptoObject.getMac();
                    if (mac == null) {
                        return null;
                    }
                    javax.crypto.Mac mac2 = cryptoObject.getMac();
                    return new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(mac2);
                }
                java.security.Signature signature2 = cryptoObject.getSignature();
                return new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(signature2);
            }
            javax.crypto.Cipher cipher2 = cryptoObject.getCipher();
            return new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(cipher2);
        }
        return null;
    }

    public static android.hardware.fingerprint.FingerprintManager.CryptoObject wrapCryptoObject(androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject cryptoObject) {
        if (cryptoObject != null) {
            javax.crypto.Cipher cipher = cryptoObject.getCipher();
            if (cipher == null) {
                java.security.Signature signature = cryptoObject.getSignature();
                if (signature == null) {
                    javax.crypto.Mac mac = cryptoObject.getMac();
                    if (mac == null) {
                        return null;
                    }
                    javax.crypto.Mac mac2 = cryptoObject.getMac();
                    return new android.hardware.fingerprint.FingerprintManager.CryptoObject(mac2);
                }
                java.security.Signature signature2 = cryptoObject.getSignature();
                return new android.hardware.fingerprint.FingerprintManager.CryptoObject(signature2);
            }
            javax.crypto.Cipher cipher2 = cryptoObject.getCipher();
            return new android.hardware.fingerprint.FingerprintManager.CryptoObject(cipher2);
        }
        return null;
    }
}
