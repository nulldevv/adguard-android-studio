package lowered.androidx.core.content.pm;

/** PackageInfoCompat.java (androidx.core.content.pm.PackageInfoCompat) */
public final class PackageInfoCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** byteArrayContains([[B[B)Z */
    public static int byteArrayContains(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = api.java.util.Arrays.$equals$4(arg2, o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** computeSHA256Digest([B)[B */
    public static Object computeSHA256Digest(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "SHA256";
                        o0 = api.java.security.MessageDigest.getInstance(o0);
                        arg1 = ((api.java.security.MessageDigest) o0).digest(arg1);
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Device doesn\'t support SHA256 cert checking";
                    ((api.java.lang.RuntimeException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getLongVersionCode(Landroid/content/pm/PackageInfo;)J */
    public static long getLongVersionCode(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.androidx.core.content.pm.PackageInfoCompat$Api28Impl.getLongVersionCode(arg1);
        return l0;
    }

    /** getSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/util/List; */
    public static Object getSignatures(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x8000000;
                    arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, i0);
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).signingInfo;
                    iA1 = api.androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasMultipleSigners(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.pm.PackageInfoCompat$Api28Impl.getApkContentsSigners(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.content.pm.PackageInfoCompat$Api28Impl.getSigningCertificateHistory(arg1);
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 5:
                    arg1 = api.java.util.Arrays.asList(arg1);
                    return arg1;
            }
        }
    }

    /** hasSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;Ljava/util/Map;Z)Z */
    public static int hasSignatures(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg3).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.java.util.Map) arg3).keySet();
                    o2 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    o4 = "Unsupported certificate type ";
                    i5 = 1;
                    if (i3 == 0) { block = 12; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, byte[].class);
                    if (o3 == null) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.Map) arg3).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    if (o3 == null) { block = 10; continue; }
                case 6:
                    i6 = ((api.java.lang.Integer) o3).intValue();
                    if (i6 == 0) { block = 3; continue; }
                case 7:
                    if (i6 != i5) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o4);
                    ((api.java.lang.StringBuilder) arg3).append$2(o3);
                    oA3 = " when verifying ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "Type must be specified for cert when verifying ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "Cert byte array cannot be null when verifying ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    o2 = api.androidx.core.content.pm.PackageInfoCompat.getSignatures(arg1, arg2);
                    if (arg4 != 0) { block = 18; continue; }
                case 13:
                    oA3 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) oA3).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) oA3).next();
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    o2 = ((api.java.util.Map) arg3).get(o0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i0 = api.androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasSigningCertificate(arg1, arg2, o0, i2);
                    if (i0 != 0) { block = 14; continue; }
                case 16:
                    return i1;
                case 17:
                    return i5;
                case 18:
                    iA0 = ((api.java.util.List) o2).size();
                    if (iA0 == 0) { block = 37; continue; }
                case 19:
                    iA0 = ((api.java.util.Map) arg3).size();
                    iA1 = ((api.java.util.List) o2).size();
                    if (iA0 > iA1) { block = 37; continue; }
                case 20:
                    if (arg4 == 0) { block = 23; continue; }
                case 21:
                    iA0 = ((api.java.util.Map) arg3).size();
                    iA1 = ((api.java.util.List) o2).size();
                    if (iA0 == iA1) { block = 23; continue; }
                case 22:
                    block = 37; continue;
                case 23:
                    arg1 = api.java.lang.Integer.valueOf(i5);
                    iA0 = ((api.java.util.Map) arg3).containsValue(arg1);
                    if (iA0 == 0) { block = 27; continue; }
                case 24:
                    iA0 = ((api.java.util.List) o2).size();
                    arg1 = new byte[iA0][];
                    iA1 = i1;
                case 25:
                    arg4 = ((api.java.util.List) o2).size();
                    if (iA1 >= arg4) { block = 28; continue; }
                case 26:
                    oA3 = ((api.java.util.List) o2).get(iA1);
                    oA3 = bridge.Runtime.cast(oA3, api.android.content.pm.Signature.class);
                    oA3 = ((api.android.content.pm.Signature) oA3).toByteArray();
                    oA3 = api.androidx.core.content.pm.PackageInfoCompat.computeSHA256Digest(oA3);
                    ((Object[]) arg1)[iA1] = oA3;
                    iA1 = iA1 + 1;
                    block = 25; continue;
                case 27:
                    iA0 = 0;
                    arg1 = null;
                case 28:
                    arg2 = ((api.java.util.Set) o0).iterator();
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 37; continue; }
                case 29:
                    arg2 = ((api.java.util.Iterator) arg2).next();
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    arg3 = ((api.java.util.Map) arg3).get(arg2);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    arg4 = ((api.java.lang.Integer) arg3).intValue();
                    if (arg4 == 0) { block = 34; continue; }
                case 30:
                    if (arg4 != i5) { block = 33; continue; }
                case 31:
                    iA0 = api.androidx.core.content.pm.PackageInfoCompat.byteArrayContains(arg1, arg2);
                    if (iA0 != 0) { block = 36; continue; }
                case 32:
                    return i1;
                case 33:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(o4);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 34:
                    arg1 = api.android.content.pm.Signature.$allocate();
                    ((api.android.content.pm.Signature) arg1).$init(arg2);
                    iA0 = ((api.java.util.List) o2).contains(arg1);
                    if (iA0 != 0) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    return i5;
                case 37:
                    return i1;
            }
        }
    }
}
