package androidx.core.hardware.fingerprint;

import android.hardware.fingerprint.FingerprintManager.AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager.AuthenticationResult;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl;

/** FingerprintManagerCompat.java */
class FingerprintManagerCompat$1 extends AuthenticationCallback {
    final androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback val$callback;

    public FingerprintManagerCompat$1(androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback val$callback) {
        this.val$callback = val$callback;
    }

    public void onAuthenticationError(int number, CharSequence charSequence) {
        this.val$callback.onAuthenticationError(number, charSequence);
    }

    public void onAuthenticationFailed() {
        this.val$callback.onAuthenticationFailed();
    }

    public void onAuthenticationHelp(int number, CharSequence charSequence) {
        this.val$callback.onAuthenticationHelp(number, charSequence);
    }

    public void onAuthenticationSucceeded(AuthenticationResult authenticationResult) {
        this.val$callback
            .onAuthenticationSucceeded(
                new androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationResult(
                    FingerprintManagerCompat.unwrapCryptoObject(FingerprintManagerCompat$Api23Impl.getCryptoObject(authenticationResult))
                )
            );
    }
}
