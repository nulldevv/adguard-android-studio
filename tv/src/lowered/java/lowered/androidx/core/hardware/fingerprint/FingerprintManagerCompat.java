package lowered.androidx.core.hardware.fingerprint;

/** FingerprintManagerCompat.java (androidx.core.hardware.fingerprint.FingerprintManagerCompat) */
public final class FingerprintManagerCompat {
    /** Landroid/content/Context; */
    public Object mContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) self).mContext = arg1;
        return;
    }

    /** from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.$allocate();
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) o0).$init(arg1);
        return o0;
    }

    /** getFingerprintManagerOrNull(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager; */
    public static Object getFingerprintManagerOrNull(Object arg1) throws Throwable {
        arg1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(arg1);
        return arg1;
    }

    /** unwrapCryptoObject(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject; */
    public static Object unwrapCryptoObject(Object arg1) throws Throwable {
        arg1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.unwrapCryptoObject(arg1);
        return arg1;
    }

    /** wrapCallback(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback; */
    public static Object wrapCallback(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1.$allocate();
        ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$1) o0).$init(arg1);
        return o0;
    }

    /** wrapCryptoObject(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject; */
    public static Object wrapCryptoObject(Object arg1) throws Throwable {
        arg1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.wrapCryptoObject(arg1);
        return arg1;
    }

    /** authenticate(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;ILandroid/os/CancellationSignal;Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;Landroid/os/Handler;)V */
    public static void authenticate(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) self).mContext;
                    o1 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(o0);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCryptoObject(arg1);
                    o5 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCallback(arg4);
                    o3 = arg3;
                    i4 = arg2;
                    o6 = arg5;
                    api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.authenticate(o1, o2, o3, i4, o5, o6);
                case 2:
                    return;
            }
        }
    }

    /** authenticate(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;ILandroidx/core/os/CancellationSignal;Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;Landroid/os/Handler;)V */
    public static void authenticate$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    arg3 = ((api.androidx.core.os.CancellationSignal) arg3).getCancellationSignalObject();
                    arg3 = bridge.Runtime.cast(arg3, api.android.os.CancellationSignal.class);
                case 2:
                    o3 = arg3;
                    block = 4; continue;
                case 3:
                    iA3 = 0;
                    arg3 = null;
                    block = 2; continue;
                case 4:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) o0).authenticate(o1, i2, o3, o4, o5);
                    return;
            }
        }
    }

    /** hasEnrolledFingerprints()Z */
    public static int hasEnrolledFingerprints(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) self).mContext;
                    o0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.hasEnrolledFingerprints(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isHardwareDetected()Z */
    public static int isHardwareDetected(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.hardware.fingerprint.FingerprintManagerCompat) self).mContext;
                    o0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl.isHardwareDetected(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
