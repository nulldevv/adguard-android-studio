package androidx.core.hardware.fingerprint;

/** FingerprintManagerCompat.java */
public class FingerprintManagerCompat$CryptoObject {
    private final javax.crypto.Cipher mCipher;
    private final javax.crypto.Mac mMac;
    private final java.security.Signature mSignature;

    public FingerprintManagerCompat$CryptoObject(java.security.Signature signature) {
        this.mSignature = signature;
        this.mCipher = null;
        this.mMac = null;
    }

    public FingerprintManagerCompat$CryptoObject(javax.crypto.Cipher cipher) {
        this.mCipher = cipher;
        this.mSignature = null;
        this.mMac = null;
    }

    public FingerprintManagerCompat$CryptoObject(javax.crypto.Mac mac) {
        this.mMac = mac;
        this.mCipher = null;
        this.mSignature = null;
    }

    public javax.crypto.Cipher getCipher() {
        return this.mCipher;
    }

    public javax.crypto.Mac getMac() {
        return this.mMac;
    }

    public java.security.Signature getSignature() {
        return this.mSignature;
    }
}
