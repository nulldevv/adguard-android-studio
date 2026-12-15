package lowered.K;

/** IconsProvider.kt (K.a) */
public final class IconsProvider {
    /** LK/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** Landroid/content/Context; */
    public Object context;
    /** Lx5/n; */
    public Object iconCache;
    /** LQ3/a; */
    public Object httpClient;
    /** Lm3/N; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K.IconsProvider$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K.IconsProvider$a) o0).$init(o1);
        api.K.IconsProvider.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.K.IconsProvider.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.K.IconsProvider.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lx5/n;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object iconCache, Object httpClient, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "iconCache";
        api.kotlin.jvm.internal.Intrinsics.g(iconCache, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K.IconsProvider) self).context = context;
        ((api.K.IconsProvider) self).iconCache = iconCache;
        ((api.K.IconsProvider) self).httpClient = httpClient;
        ((api.K.IconsProvider) self).threading = threading;
        return;
    }

    /** a(LK/a;Ljava/lang/String;)Lk5/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K.IconsProvider) arg1).e(arg2);
        return arg1;
    }

    /** b(LK/a;)Lx5/n; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.K.IconsProvider) arg1).iconCache;
        return arg1;
    }

    /** c(LK/a;)Lm3/N; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.K.IconsProvider) arg1).threading;
        return arg1;
    }

    /** d(LK/a;Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K.IconsProvider) arg1).g(arg2);
        return arg1;
    }

    /** e(Ljava/lang/String;)Lk5/e; */
    public static Object e(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = api.k5.CircleLetterDrawable.$allocate();
        iA1 = api.N8.o.j1(name);
        iA1 = api.java.lang.Character.toUpperCase(iA1);
        o1 = ((api.K.IconsProvider) self).context;
        o1 = ((api.android.content.Context) o1).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        i3 = api.e.b.z;
        i1 = api.y3.ColorExtensions.a(o1, i3);
        o3 = ((api.K.IconsProvider) self).context;
        o3 = ((api.android.content.Context) o3).getApplicationContext();
        api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
        i4 = api.e.b.B;
        i3 = api.y3.ColorExtensions.a(o3, i4);
        o4 = ((api.K.IconsProvider) self).context;
        o4 = ((api.android.content.Context) o4).getApplicationContext();
        api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
        i2 = api.e.b.u;
        i2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(o4, i2));
        ((api.k5.CircleLetterDrawable) o0).$init(iA1, i1, i3, Float.intBitsToFloat(i2));
        return o0;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object companyName, Object url, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.K.IconsProvider$d.$allocate();
        ((api.K.IconsProvider$d) o0).$init(self, companyName, arg3);
        o1 = ((api.K.IconsProvider) self).iconCache;
        arg3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg3).$init();
        o2 = "statistics-company-";
        ((api.java.lang.StringBuilder) arg3).append(o2);
        ((api.java.lang.StringBuilder) arg3).append(companyName);
        o2 = ((api.java.lang.StringBuilder) arg3).$toString();
        o3 = api.K.IconsProvider$b.$allocate();
        ((api.K.IconsProvider$b) o3).$init(self, url);
        o4 = api.K.IconsProvider$c.$allocate();
        ((api.K.IconsProvider$c) o4).$init(o0);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        api.x5.MemCache.m(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** g(Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object g(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (url != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    o2 = ((api.K.IconsProvider) self).httpClient;
                    o4 = api.Q3.OutputStreamHttpResponseSink.$allocate();
                    ((api.Q3.OutputStreamHttpResponseSink) o4).$init(o1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = url;
                    o2 = api.Q3.HttpClient$a.d(o2, o3, o4, o5, i6, o7);
                    i3 = ((api.Q3.HttpResponse) o2).e();
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o3 = ((api.Q3.HttpResponse) o2).b();
                    if (o3 != null) { block = 7; continue; }
                case 4:
                    i3 = ((api.Q3.HttpResponse) o2).c();
                    i4 = 204;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    url = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    o0 = ((api.K.IconsProvider) self).context;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o2 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                    i3 = 0;
                    o3 = null;
                    i1 = ((api.java.io.ByteArrayOutputStream) o1).size();
                    o1 = api.android.graphics.BitmapFactory.decodeByteArray(o2, i3, i1);
                    ((api.android.graphics.drawable.BitmapDrawable) url).$init(o0, o1);
                    return url;
                case 7:
                    o1 = api.K.IconsProvider.f;
                    o3 = api.K.IconsProvider$e.$allocate();
                    ((api.K.IconsProvider$e) o3).$init(url, o2);
                    ((api.C3.Logger) o1).e(o3);
                    return o0;
            }
        }
    }
}
