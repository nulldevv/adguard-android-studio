package lowered.com.airbnb.lottie;

/** LottieCompositionFactory.java (com.airbnb.lottie.p) */
public final class LottieCompositionFactory {
    /** Ljava/util/Map; */
    public static Object a;
    /** [B */
    public static byte[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.com.airbnb.lottie.LottieCompositionFactory.a = o0;
        i0 = 4;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 80;
        ((byte[]) o0)[1] = (byte) 75;
        ((byte[]) o0)[2] = (byte) 3;
        ((byte[]) o0)[3] = (byte) 4;
        api.com.airbnb.lottie.LottieCompositionFactory.b = o0;
        return;
    }

    /** A(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                case 1:
                    try {
                        o1 = ((api.java.util.zip.ZipInputStream) arg1).getNextEntry();
                        i2 = 0;
                        o2 = null;
                        o3 = o2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (o1 == null) { block = 19; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.zip.ZipEntry) o1).getName();
                        o5 = "__MACOSX";
                        i5 = ((api.java.lang.String) o4).contains(o5);
                        if (i5 == 0) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.zip.ZipInputStream) arg1).closeEntry();
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 32; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.java.util.zip.ZipEntry) o1).getName();
                        o6 = "manifest.json";
                        i5 = ((api.java.lang.String) o5).equalsIgnoreCase(o6);
                        if (i5 == 0) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.zip.ZipInputStream) arg1).closeEntry();
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.java.util.zip.ZipEntry) o1).getName();
                        o5 = ".json";
                        i1 = ((api.java.lang.String) o1).contains(o5);
                        if (i1 == 0) { block = 10; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o1 = api.Z8.g.e(arg1);
                        o1 = api.Z8.g.b(o1);
                        o1 = api.X5.JsonReader.D(o1);
                        i3 = 0;
                        o3 = null;
                        o1 = api.com.airbnb.lottie.LottieCompositionFactory.r(o1, o2, i3);
                        o1 = ((api.com.airbnb.lottie.LottieResult) o1).b();
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.com.airbnb.lottie.LottieComposition.class);
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o1 = ".png";
                        i1 = ((api.java.lang.String) o4).contains(o1);
                        if (i1 != 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = ".webp";
                        i1 = ((api.java.lang.String) o4).contains(o1);
                        if (i1 != 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o1 = ".jpg";
                        i1 = ((api.java.lang.String) o4).contains(o1);
                        if (i1 != 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        o1 = ".jpeg";
                        i1 = ((api.java.lang.String) o4).contains(o1);
                        if (i1 == 0) { block = 15; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        ((api.java.util.zip.ZipInputStream) arg1).closeEntry();
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        o1 = "/";
                        o1 = ((api.java.lang.String) o4).split(o1);
                        i4 = java.lang.reflect.Array.getLength(o1);
                        i4 = i4 + -1;
                        o1 = ((Object[]) o1)[i4];
                        o4 = api.android.graphics.BitmapFactory.decodeStream(arg1);
                        ((api.java.util.Map) o0).put(o1, o4);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        o1 = ((api.java.util.zip.ZipInputStream) arg1).getNextEntry();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    block = 2; continue;
                case 19:
                    if (o3 != null) { block = 21; continue; }
                case 20:
                    arg1 = api.com.airbnb.lottie.LottieResult.$allocate();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unable to parse composition";
                    ((api.java.lang.IllegalArgumentException) arg2).$init(o0);
                    ((api.com.airbnb.lottie.LottieResult) arg1).$init(arg2);
                    return arg1;
                case 21:
                    arg1 = ((api.java.util.Map) o0).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 22:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.com.airbnb.lottie.LottieCompositionFactory.i(o3, o1);
                    if (o1 == null) { block = 22; continue; }
                case 24:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
                    i2 = ((api.com.airbnb.lottie.LottieImageAsset) o1).e();
                    i4 = ((api.com.airbnb.lottie.LottieImageAsset) o1).c();
                    o0 = api.Y5.Utils.l(o0, i2, i4);
                    ((api.com.airbnb.lottie.LottieImageAsset) o1).f(o0);
                    block = 22; continue;
                case 25:
                    arg1 = ((api.com.airbnb.lottie.LottieComposition) o3).j();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 26:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.airbnb.lottie.LottieImageAsset.class);
                    o1 = ((api.com.airbnb.lottie.LottieImageAsset) o1).a();
                    if (o1 != null) { block = 26; continue; }
                case 28:
                    arg1 = api.com.airbnb.lottie.LottieResult.$allocate();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "There is no image for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieImageAsset.class);
                    o0 = ((api.com.airbnb.lottie.LottieImageAsset) o0).b();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(o0);
                    ((api.com.airbnb.lottie.LottieResult) arg1).$init(arg2);
                    return arg1;
                case 29:
                    if (arg2 == null) { block = 31; continue; }
                case 30:
                    arg1 = api.R5.LottieCompositionCache.b();
                    ((api.R5.LottieCompositionCache) arg1).c(arg2, o3);
                case 31:
                    arg1 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) arg1).$init$2(o3);
                    return arg1;
                case 32:
                    arg2 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** B(Landroid/content/Context;)Z */
    public static int B(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    iA0 = ((api.android.content.res.Configuration) arg1).uiMode;
                    iA0 = iA0 & 48;
                    i0 = 32;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** C(LZ8/d;)Ljava/lang/Boolean; */
    public static Object C(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.Z8.BufferedSource) arg1).peek();
                        o0 = api.com.airbnb.lottie.LottieCompositionFactory.b;
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        if (i2 >= i1) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i3 = ((byte[]) o0)[i2];
                        i4 = ((api.Z8.BufferedSource) arg1).readByte();
                        if (i4 == i3) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.java.lang.Boolean.FALSE;
                        return arg1;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i2 = i2 + 1;
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.Z8.Source) arg1).close();
                        arg1 = api.java.lang.Boolean.TRUE;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    o0 = "Failed to check zip file header";
                    api.Y5.Logger.b(o0, arg1);
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 9:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
            }
        }
    }

    /** D(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/Throwable;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg3 = api.com.airbnb.lottie.LottieCompositionFactory.a;
        ((api.java.util.Map) arg3).remove(arg1);
        iA0 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).set(iA0);
        return;
    }

    /** E(Lcom/airbnb/lottie/h;)Lcom/airbnb/lottie/J; */
    public static Object E(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieResult.$allocate();
        ((api.com.airbnb.lottie.LottieResult) o0).$init$2(arg1);
        return o0;
    }

    /** F(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/airbnb/lottie/h;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg3 = api.com.airbnb.lottie.LottieCompositionFactory.a;
        ((api.java.util.Map) arg3).remove(arg1);
        iA0 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).set(iA0);
        return;
    }

    /** G(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.m(arg1, arg2, arg3);
        return arg1;
    }

    /** H(Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg1, arg2);
        return arg1;
    }

    /** I(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object I(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = arg1;
                case 2:
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.w(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** J(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.airbnb.lottie.c.d(arg1);
                    arg1 = ((api.V5.NetworkFetcher) arg1).c(arg2, arg3);
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.airbnb.lottie.LottieResult) arg1).b();
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = api.R5.LottieCompositionCache.b();
                    o0 = ((api.com.airbnb.lottie.LottieResult) arg1).b();
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieComposition.class);
                    ((api.R5.LottieCompositionCache) arg2).c(arg3, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** K(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object K(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "rawRes";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA0 = api.com.airbnb.lottie.LottieCompositionFactory.B(arg1);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "_night_";
                    block = 3; continue;
                case 2:
                    arg1 = "_day_";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.I(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.J(arg1, arg2, arg3);
        return arg1;
    }

    /** c(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/Throwable;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.airbnb.lottie.LottieCompositionFactory.D(arg1, arg2, arg3);
        return;
    }

    /** d(Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.H(arg1, arg2);
        return arg1;
    }

    /** e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.G(arg1, arg2, arg3);
        return arg1;
    }

    /** f(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/airbnb/lottie/h;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.airbnb.lottie.LottieCompositionFactory.F(arg1, arg2, arg3);
        return;
    }

    /** g(Lcom/airbnb/lottie/h;)Lcom/airbnb/lottie/J; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.E(arg1);
        return arg1;
    }

    /** h(Ljava/lang/String;Ljava/util/concurrent/Callable;)Lcom/airbnb/lottie/L; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.R5.LottieCompositionCache.b();
                    o0 = ((api.R5.LottieCompositionCache) o0).a(arg1);
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.airbnb.lottie.LottieTask.$allocate();
                    arg2 = api.com.airbnb.lottie.l.$allocate();
                    ((api.com.airbnb.lottie.l) arg2).$init(o0);
                    ((api.com.airbnb.lottie.LottieTask) arg1).$init(arg2);
                    return arg1;
                case 5:
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    o0 = api.com.airbnb.lottie.LottieCompositionFactory.a;
                    i1 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieTask.class);
                    return arg1;
                case 8:
                    o0 = api.com.airbnb.lottie.LottieTask.$allocate();
                    ((api.com.airbnb.lottie.LottieTask) o0).$init(arg2);
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    arg2 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).$init(i1);
                    o1 = api.com.airbnb.lottie.m.$allocate();
                    ((api.com.airbnb.lottie.m) o1).$init(arg1, arg2);
                    ((api.com.airbnb.lottie.LottieTask) o0).d(o1);
                    o1 = api.com.airbnb.lottie.n.$allocate();
                    ((api.com.airbnb.lottie.n) o1).$init(arg1, arg2);
                    ((api.com.airbnb.lottie.LottieTask) o0).c(o1);
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).get();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    arg2 = api.com.airbnb.lottie.LottieCompositionFactory.a;
                    ((api.java.util.Map) arg2).put(arg1, o0);
                case 11:
                    return o0;
            }
        }
    }

    /** i(Lcom/airbnb/lottie/h;Ljava/lang/String;)Lcom/airbnb/lottie/E; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.airbnb.lottie.LottieComposition) arg1).j();
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieImageAsset.class);
                    o1 = ((api.com.airbnb.lottie.LottieImageAsset) o0).b();
                    i1 = ((api.java.lang.String) o1).$equals(arg2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    return o0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j(Landroid/content/Context;Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "asset_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.k(arg1, arg2, o0);
        return arg1;
    }

    /** k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        o0 = api.com.airbnb.lottie.k.$allocate();
        ((api.com.airbnb.lottie.k) o0).$init(arg1, arg2, arg3);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.h(arg3, o0);
        return arg1;
    }

    /** l(Landroid/content/Context;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "asset_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.m(arg1, arg2, o0);
        return arg1;
    }

    /** m(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object m(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ".zip";
                        i0 = ((api.java.lang.String) arg2).endsWith(o0);
                        if (i0 != 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ".lottie";
                        i0 = ((api.java.lang.String) arg2).endsWith(o0);
                        if (i0 == 0) { block = 3; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getAssets();
                        arg1 = ((api.android.content.res.AssetManager) arg1).open(arg2);
                        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg1, arg3);
                        return arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.util.zip.ZipInputStream.$allocate();
                        arg1 = ((api.android.content.Context) arg1).getAssets();
                        arg1 = ((api.android.content.res.AssetManager) arg1).open(arg2);
                        ((api.java.util.zip.ZipInputStream) o0).$init(arg1);
                        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.z(o0, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    arg2 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** n(Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.j.$allocate();
        ((api.com.airbnb.lottie.j) o0).$init(arg1, arg2);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.h(arg2, o0);
        return arg1;
    }

    /** o(Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.p(arg1, arg2, i0);
        return arg1;
    }

    /** p(Ljava/io/InputStream;Ljava/lang/String;Z)Lcom/airbnb/lottie/J; */
    public static Object p(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.Z8.g.e(arg1);
                        o0 = api.Z8.g.b(o0);
                        o0 = api.X5.JsonReader.D(o0);
                        arg2 = api.com.airbnb.lottie.LottieCompositionFactory.q(o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    api.Y5.Utils.c(arg1);
                case 3:
                    return arg2;
                case 4:
                    arg2 = caughtError;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    api.Y5.Utils.c(arg1);
                case 6:
                    throw (Throwable) arg2;
            }
        }
    }

    /** q(LX5/c;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.r(arg1, arg2, i0);
        return arg1;
    }

    /** r(LX5/c;Ljava/lang/String;Z)Lcom/airbnb/lottie/J; */
    public static Object r(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.W5.LottieCompositionMoshiParser.a(arg1);
                        if (arg2 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o1 = api.R5.LottieCompositionCache.b();
                        ((api.R5.LottieCompositionCache) o1).c(arg2, o0);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg2 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        arg2 = api.com.airbnb.lottie.LottieResult.$allocate();
                        ((api.com.airbnb.lottie.LottieResult) arg2).$init$2(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    api.Y5.Utils.c(arg1);
                case 7:
                    return arg2;
                case 8:
                    try {
                        o0 = api.com.airbnb.lottie.LottieResult.$allocate();
                        ((api.com.airbnb.lottie.LottieResult) o0).$init(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    api.Y5.Utils.c(arg1);
                case 11:
                    return o0;
                case 12:
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    api.Y5.Utils.c(arg1);
                case 14:
                    throw (Throwable) arg2;
            }
        }
    }

    /** s(Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.io.ByteArrayInputStream.$allocate();
        arg1 = ((api.java.lang.String) arg1).getBytes();
        ((api.java.io.ByteArrayInputStream) o0).$init(arg1);
        arg1 = api.Z8.g.e(o0);
        arg1 = api.Z8.g.b(arg1);
        arg1 = api.X5.JsonReader.D(arg1);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.q(arg1, arg2);
        return arg1;
    }

    /** t(Landroid/content/Context;I)Lcom/airbnb/lottie/L; */
    public static Object t(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieCompositionFactory.K(arg1, arg2);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.u(arg1, arg2, o0);
        return arg1;
    }

    /** u(Landroid/content/Context;ILjava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object u(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        o1 = api.com.airbnb.lottie.o.$allocate();
        ((api.com.airbnb.lottie.o) o1).$init(o0, arg1, arg2, arg3);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.h(arg3, o1);
        return arg1;
    }

    /** v(Landroid/content/Context;I)Lcom/airbnb/lottie/J; */
    public static Object v(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieCompositionFactory.K(arg1, arg2);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.w(arg1, arg2, o0);
        return arg1;
    }

    /** w(Landroid/content/Context;ILjava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object w(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).openRawResource(arg2);
                        arg1 = api.Z8.g.e(arg1);
                        arg1 = api.Z8.g.b(arg1);
                        oA1 = api.com.airbnb.lottie.LottieCompositionFactory.C(arg1);
                        arg2 = ((api.java.lang.Boolean) oA1).booleanValue();
                        if (arg2 == 0) { block = 3; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        oA1 = api.java.util.zip.ZipInputStream.$allocate();
                        arg1 = ((api.Z8.BufferedSource) arg1).o();
                        ((api.java.util.zip.ZipInputStream) oA1).$init(arg1);
                        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.z(oA1, arg3);
                        return arg1;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.Z8.BufferedSource) arg1).o();
                        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg1, arg3);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    oA1 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) oA1).$init(arg1);
                    return oA1;
            }
        }
    }

    /** x(Landroid/content/Context;Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "url_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.y(arg1, arg2, o0);
        return arg1;
    }

    /** y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object y(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.i.$allocate();
        ((api.com.airbnb.lottie.i) o0).$init(arg1, arg2, arg3);
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.h(arg3, o0);
        return arg1;
    }

    /** z(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = api.com.airbnb.lottie.LottieCompositionFactory.A(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.Y5.Utils.c(arg1);
                    return arg2;
                case 2:
                    arg2 = caughtError;
                    api.Y5.Utils.c(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
