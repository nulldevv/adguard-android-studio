package lowered.m0;

/** BundledFlmPresetMaterializer.kt (m0.d) */
public final class BundledFlmPresetMaterializer {
    /** Lm0/d$a; */
    public static Object b;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m0.BundledFlmPresetMaterializer$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m0.BundledFlmPresetMaterializer$a) o0).$init(o1);
        api.m0.BundledFlmPresetMaterializer.b = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m0.BundledFlmPresetMaterializer) self).context = context;
        return;
    }

    /** a(Lm0/f;Lo3/a;Lo3/c;)Lm0/e; */
    public static Object a(Object self, Object preset, Object fs, Object root) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "preset";
                    api.kotlin.jvm.internal.Intrinsics.f(preset, o0);
                    o0 = "fs";
                    api.kotlin.jvm.internal.Intrinsics.f(fs, o0);
                    o0 = "root";
                    api.kotlin.jvm.internal.Intrinsics.f(root, o0);
                    o0 = "files";
                    root = ((api.o3.Url) root).b(o0);
                    o0 = "flm_preset";
                    root = ((api.o3.Url) root).b(o0);
                    ((api.o3.FileSystemAdapter) fs).n(root);
                    o0 = api.m0.BundledFlmPresetMaterializer$b.a;
                    iA1 = ((api.java.lang.Enum) preset).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    preset = ((api.m0.BundledFlmPresetMaterializer) self).c(fs, root);
                    block = 5; continue;
                case 3:
                    preset = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) preset).$init();
                    throw (Throwable) preset;
                case 4:
                    preset = ((api.m0.BundledFlmPresetMaterializer) self).d(fs, root);
                case 5:
                    return preset;
            }
        }
    }

    /** b(Lo3/a;Ljava/lang/String;Lo3/c;)Lo3/c; */
    public static Object b(Object self, Object fs, Object assetPath, Object target) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.BundledFlmPresetMaterializer) self).context;
                    o0 = ((api.android.content.Context) o0).getAssets();
                    o0 = ((api.android.content.res.AssetManager) o0).open(assetPath);
                case 1:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                        o1 = api.y6.IOStreams.c(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                    api.y6.Closeable.a(o0, o2);
                    iA1 = ((api.o3.FileSystemAdapter) fs).o(target, o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return target;
                case 4:
                    fs = ((api.o3.Url) target).a();
                    target = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) target).$init();
                    o0 = "The bundled ";
                    ((api.java.lang.StringBuilder) target).append(o0);
                    ((api.java.lang.StringBuilder) target).append(assetPath);
                    assetPath = " could not be written to ";
                    ((api.java.lang.StringBuilder) target).append(assetPath);
                    ((api.java.lang.StringBuilder) target).append(fs);
                    fs = ((api.java.lang.StringBuilder) target).$toString();
                    assetPath = api.java.lang.IllegalStateException.$allocate();
                    fs = ((api.java.lang.Object) fs).$toString();
                    ((api.java.lang.IllegalStateException) assetPath).$init(fs);
                    throw (Throwable) assetPath;
                case 5:
                    fs = caughtError;
                case 6:
                    try {
                        throw (Throwable) fs;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    assetPath = caughtError;
                    api.y6.Closeable.a(o0, fs);
                    throw (Throwable) assetPath;
            }
        }
    }

    /** c(Lo3/a;Lo3/c;)Lm0/e; */
    public static Object c(Object self, Object fs, Object presetDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "dns_filter_1.txt";
        o0 = ((api.o3.Url) presetDir).b(o0);
        o1 = "preset/dns_filter_1.txt";
        o0 = ((api.m0.BundledFlmPresetMaterializer) self).b(fs, o1, o0);
        o1 = "dns_filters_i18n.json";
        o1 = ((api.o3.Url) presetDir).b(o1);
        o2 = "preset/dns_filters_i18n.json";
        o1 = ((api.m0.BundledFlmPresetMaterializer) self).b(fs, o2, o1);
        o2 = "dns_filters.json";
        o2 = ((api.o3.Url) presetDir).b(o2);
        o3 = "preset/dns_filters.json";
        o2 = ((api.m0.BundledFlmPresetMaterializer) self).b(fs, o3, o2);
        o3 = api.m0.FlmCatalogue.$allocate();
        o4 = "dns_filters_preset.json";
        presetDir = ((api.o3.Url) presetDir).b(o4);
        fs = ((api.m0.BundledFlmPresetMaterializer) self).e(fs, o2, o0, presetDir);
        ((api.m0.FlmCatalogue) o3).$init(fs, o1);
        return o3;
    }

    /** d(Lo3/a;Lo3/c;)Lm0/e; */
    public static Object d(Object self, Object fs, Object presetDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.m0.FlmCatalogue.$allocate();
        o1 = "filters.json";
        o1 = ((api.o3.Url) presetDir).b(o1);
        o2 = "preset/filters.json";
        o1 = ((api.m0.BundledFlmPresetMaterializer) self).b(fs, o2, o1);
        o2 = "filters_i18n.json";
        presetDir = ((api.o3.Url) presetDir).b(o2);
        o2 = "preset/filters_i18n.json";
        fs = ((api.m0.BundledFlmPresetMaterializer) self).b(fs, o2, presetDir);
        ((api.m0.FlmCatalogue) o0).$init(o1, fs);
        return o0;
    }

    /** e(Lo3/a;Lo3/c;Lo3/c;Lo3/c;)Lo3/c; */
    public static Object e(Object self, Object fs, Object source, Object rules, Object target) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.FileSystemAdapter) fs).g(source);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    source = api.org.json.JSONObject.$allocate();
                    ((api.org.json.JSONObject) source).$init(o0);
                    o0 = "filters";
                    o0 = ((api.org.json.JSONObject) source).getJSONArray(o0);
                    i1 = ((api.org.json.JSONArray) o0).length();
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((api.org.json.JSONArray) o0).getJSONObject(i2);
                    o4 = "filterId";
                    i4 = ((api.org.json.JSONObject) o3).getInt(o4);
                    i5 = 1;
                    if (i4 != i5) { block = 5; continue; }
                case 4:
                    rules = ((api.o3.Url) rules).a();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(rules);
                    rules = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "downloadUrl";
                    ((api.org.json.JSONObject) o3).put(o0, rules);
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    source = ((api.org.json.JSONObject) source).$toString();
                    rules = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(source, rules);
                    iA1 = ((api.o3.FileSystemAdapter) fs).l(target, source);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return target;
                case 8:
                    fs = ((api.o3.Url) target).a();
                    source = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) source).$init();
                    rules = "The DNS catalogue could not be written to ";
                    ((api.java.lang.StringBuilder) source).append(rules);
                    ((api.java.lang.StringBuilder) source).append(fs);
                    fs = ((api.java.lang.StringBuilder) source).$toString();
                    source = api.java.lang.IllegalStateException.$allocate();
                    fs = ((api.java.lang.Object) fs).$toString();
                    ((api.java.lang.IllegalStateException) source).$init(fs);
                    throw (Throwable) source;
                case 9:
                    fs = ((api.o3.Url) source).a();
                    source = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) source).$init();
                    rules = "The DNS catalogue could not be read back from ";
                    ((api.java.lang.StringBuilder) source).append(rules);
                    ((api.java.lang.StringBuilder) source).append(fs);
                    fs = ((api.java.lang.StringBuilder) source).$toString();
                    source = api.java.lang.IllegalArgumentException.$allocate();
                    fs = ((api.java.lang.Object) fs).$toString();
                    ((api.java.lang.IllegalArgumentException) source).$init(fs);
                    throw (Throwable) source;
            }
        }
    }
}
