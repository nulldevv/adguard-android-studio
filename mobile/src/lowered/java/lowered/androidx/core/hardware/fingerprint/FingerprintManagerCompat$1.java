package lowered.androidx.core.hardware.fingerprint;

/** androidx.core.hardware.fingerprint.FingerprintManagerCompat$1 */
public final class FingerprintManagerCompat$1 {
    /** Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback; */
    public Object val$callback;

    /** <init>(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) self).val$callback = arg1;
        ((api.android.hardware.fingerprint.FingerprintManager$AuthenticationCallback) self).$init();
        return;
    }

    /** onAuthenticationError(ILjava/lang/CharSequence;)V */
    public static void onAuthenticationError(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) self).val$callback;
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback) o0).onAuthenticationError(arg1, arg2);
        return;
    }

    /** onAuthenticationFailed()V */
    public static void onAuthenticationFailed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) self).val$callback;
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback) o0).onAuthenticationFailed();
        return;
    }

    /** onAuthenticationHelp(ILjava/lang/CharSequence;)V */
    public static void onAuthenticationHelp(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) self).val$callback;
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback) o0).onAuthenticationHelp(arg1, arg2);
        return;
    }

    /** onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V */
    public static void onAuthenticationSucceeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) self).val$callback;
        o1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationResult.$allocate();
        arg1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.getCryptoObject(arg1);
        arg1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.unwrapCryptoObject(arg1);
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationResult) o1).$init(arg1);
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback) o0).onAuthenticationSucceeded(o1);
        return;
    }
}
