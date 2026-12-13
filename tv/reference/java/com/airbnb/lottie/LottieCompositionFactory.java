package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p122N4.LottieCompositionCache;
import p167S4.LottieCompositionMoshiParser;
import p176T4.JsonReader;
import p185U4.Logger3;
import p185U4.Utils2;
import p328h8.BufferedSource;
import p328h8.C5556g;

/* JADX INFO: renamed from: com.airbnb.lottie.p, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieCompositionFactory {

    /* JADX INFO: renamed from: a */
    public static final Map<String, LottieTask<LottieComposition>> f11503a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final byte[] f11504b = {80, 75, 3, 4};

    /* JADX INFO: renamed from: A */
    public static boolean m12662A(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: B */
    public static Boolean m12663B(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b9 : f11504b) {
                if (bufferedSourcePeek.readByte() != b9) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e9) {
            Logger3.m6532b("Failed to check zip file header", e9);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m12664C(String str, AtomicBoolean atomicBoolean, Throwable th) {
        f11503a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ LottieResult m12665D(LottieComposition lottieComposition) {
        return new LottieResult(lottieComposition);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m12666E(String str, AtomicBoolean atomicBoolean, LottieComposition lottieComposition) {
        f11503a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ LottieResult m12669H(WeakReference weakReference, Context context, int i9, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m12693v(context, i9, str);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ LottieResult m12670I(Context context, String str, String str2) {
        LottieResult<LottieComposition> lottieResultM5743c = L2.m12639d(context).m5743c(str, str2);
        if (str2 != null && lottieResultM5743c.m12590b() != null) {
            LottieCompositionCache.m4563b().m4565c(str2, lottieResultM5743c.m12590b());
        }
        return lottieResultM5743c;
    }

    /* JADX INFO: renamed from: J */
    public static String m12671J(Context context, @RawRes int i9) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m12662A(context) ? "_night_" : "_day_");
        sb.append(i9);
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static LottieTask<LottieComposition> m12679h(@Nullable final String str, Callable<LottieResult<LottieComposition>> callable) {
        final LottieComposition lottieCompositionM4564a = str == null ? null : LottieCompositionCache.m4563b().m4564a(str);
        if (lottieCompositionM4564a != null) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieCompositionFactory.m12665D(lottieCompositionM4564a);
                }
            });
        }
        if (str != null) {
            Map<String, LottieTask<LottieComposition>> map = f11503a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        LottieTask<LottieComposition> lottieTask = new LottieTask<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            lottieTask.m12594d(new LottieListener() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m12666E(str, atomicBoolean, (LottieComposition) obj);
                }
            });
            lottieTask.m12593c(new LottieListener() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m12664C(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f11503a.put(str, lottieTask);
            }
        }
        return lottieTask;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static LottieImageAsset m12680i(LottieComposition lottieComposition, String str) {
        for (LottieImageAsset lottieImageAsset : lottieComposition.m12649j().values()) {
            if (lottieImageAsset.m12583b().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static LottieTask<LottieComposition> m12681j(Context context, String str) {
        return m12682k(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: k */
    public static LottieTask<LottieComposition> m12682k(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m12679h(str2, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m12684m(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: l */
    public static LottieResult<LottieComposition> m12683l(Context context, String str) {
        return m12684m(context, str, "asset_" + str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: m */
    public static LottieResult<LottieComposition> m12684m(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m12686o(context.getAssets().open(str), str2);
            }
            return m12696y(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e9) {
            return new LottieResult<>((Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: n */
    public static LottieTask<LottieComposition> m12685n(final InputStream inputStream, @Nullable final String str) {
        return m12679h(str, new Callable() { // from class: com.airbnb.lottie.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m12686o(inputStream, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: o */
    public static LottieResult<LottieComposition> m12686o(InputStream inputStream, @Nullable String str) {
        return m12687p(inputStream, str, true);
    }

    @WorkerThread
    /* JADX INFO: renamed from: p */
    public static LottieResult<LottieComposition> m12687p(InputStream inputStream, @Nullable String str, boolean z9) {
        try {
            return m12688q(JsonReader.m6347B(C5556g.m15465b(C5556g.m15468e(inputStream))), str);
        } finally {
            if (z9) {
                Utils2.m6572c(inputStream);
            }
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: q */
    public static LottieResult<LottieComposition> m12688q(JsonReader jsonReader, @Nullable String str) {
        return m12689r(jsonReader, str, true);
    }

    /* JADX INFO: renamed from: r */
    public static LottieResult<LottieComposition> m12689r(JsonReader jsonReader, @Nullable String str, boolean z9) {
        try {
            LottieComposition lottieCompositionM6124a = LottieCompositionMoshiParser.m6124a(jsonReader);
            if (str != null) {
                LottieCompositionCache.m4563b().m4565c(str, lottieCompositionM6124a);
            }
            return new LottieResult<>(lottieCompositionM6124a);
        } catch (Exception e9) {
            return new LottieResult<>((Throwable) e9);
        } finally {
            if (z9) {
                Utils2.m6572c(jsonReader);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static LottieTask<LottieComposition> m12690s(Context context, @RawRes int i9) {
        return m12691t(context, i9, m12671J(context, i9));
    }

    /* JADX INFO: renamed from: t */
    public static LottieTask<LottieComposition> m12691t(Context context, @RawRes final int i9, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m12679h(str, new Callable() { // from class: com.airbnb.lottie.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m12669H(weakReference, applicationContext, i9, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: u */
    public static LottieResult<LottieComposition> m12692u(Context context, @RawRes int i9) {
        return m12693v(context, i9, m12671J(context, i9));
    }

    @WorkerThread
    /* JADX INFO: renamed from: v */
    public static LottieResult<LottieComposition> m12693v(Context context, @RawRes int i9, @Nullable String str) {
        try {
            BufferedSource bufferedSourceM15465b = C5556g.m15465b(C5556g.m15468e(context.getResources().openRawResource(i9)));
            return m12663B(bufferedSourceM15465b).booleanValue() ? m12696y(new ZipInputStream(bufferedSourceM15465b.mo15398I0()), str) : m12686o(bufferedSourceM15465b.mo15398I0(), str);
        } catch (Resources.NotFoundException e9) {
            return new LottieResult<>((Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: w */
    public static LottieTask<LottieComposition> m12694w(Context context, String str) {
        return m12695x(context, str, "url_" + str);
    }

    /* JADX INFO: renamed from: x */
    public static LottieTask<LottieComposition> m12695x(final Context context, final String str, @Nullable final String str2) {
        return m12679h(str2, new Callable() { // from class: com.airbnb.lottie.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m12670I(context, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: y */
    public static LottieResult<LottieComposition> m12696y(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return m12697z(zipInputStream, str);
        } finally {
            Utils2.m6572c(zipInputStream);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: z */
    public static LottieResult<LottieComposition> m12697z(ZipInputStream zipInputStream, @Nullable String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieCompositionM12590b = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieCompositionM12590b = m12689r(JsonReader.m6347B(C5556g.m15465b(C5556g.m15468e(zipInputStream))), null, false).m12590b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieCompositionM12590b == null) {
                return new LottieResult<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                LottieImageAsset lottieImageAssetM12680i = m12680i(lottieCompositionM12590b, (String) entry.getKey());
                if (lottieImageAssetM12680i != null) {
                    lottieImageAssetM12680i.m12587f(Utils2.m6581l((Bitmap) entry.getValue(), lottieImageAssetM12680i.m12586e(), lottieImageAssetM12680i.m12584c()));
                }
            }
            for (Map.Entry<String, LottieImageAsset> entry2 : lottieCompositionM12590b.m12649j().entrySet()) {
                if (entry2.getValue().m12582a() == null) {
                    return new LottieResult<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().m12583b()));
                }
            }
            if (str != null) {
                LottieCompositionCache.m4563b().m4565c(str, lottieCompositionM12590b);
            }
            return new LottieResult<>(lottieCompositionM12590b);
        } catch (IOException e9) {
            return new LottieResult<>((Throwable) e9);
        }
    }
}
