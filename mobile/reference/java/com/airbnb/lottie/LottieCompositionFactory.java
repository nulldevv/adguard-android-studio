package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p176R5.LottieCompositionCache;
import p226W5.LottieCompositionMoshiParser;
import p236X5.JsonReader;
import p246Y5.Logger3;
import p246Y5.Utils2;
import p259Z8.BufferedSource;
import p259Z8.C2707g;

/* JADX INFO: renamed from: com.airbnb.lottie.p, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieCompositionFactory {

    /* JADX INFO: renamed from: a */
    public static final Map<String, LottieTask<LottieComposition>> f25890a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final byte[] f25891b = {80, 75, 3, 4};

    @WorkerThread
    /* JADX INFO: renamed from: A */
    public static LottieResult<LottieComposition> m24640A(ZipInputStream zipInputStream, @Nullable String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieCompositionM24567b = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieCompositionM24567b = m24668r(JsonReader.m13530D(C2707g.m14185b(C2707g.m14188e(zipInputStream))), null, false).m24567b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieCompositionM24567b == null) {
                return new LottieResult<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                LottieImageAsset lottieImageAssetM24659i = m24659i(lottieCompositionM24567b, (String) entry.getKey());
                if (lottieImageAssetM24659i != null) {
                    lottieImageAssetM24659i.m24564f(Utils2.m13872l((Bitmap) entry.getValue(), lottieImageAssetM24659i.m24563e(), lottieImageAssetM24659i.m24561c()));
                }
            }
            for (Map.Entry<String, LottieImageAsset> entry2 : lottieCompositionM24567b.m24627j().entrySet()) {
                if (entry2.getValue().m24559a() == null) {
                    return new LottieResult<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().m24560b()));
                }
            }
            if (str != null) {
                LottieCompositionCache.m10359b().m10361c(str, lottieCompositionM24567b);
            }
            return new LottieResult<>(lottieCompositionM24567b);
        } catch (IOException e10) {
            return new LottieResult<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: B */
    public static boolean m24641B(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: C */
    public static Boolean m24642C(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b10 : f25891b) {
                if (bufferedSourcePeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            Logger3.m13823b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m24643D(String str, AtomicBoolean atomicBoolean, Throwable th) {
        f25890a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ LottieResult m24644E(LottieComposition lottieComposition) {
        return new LottieResult(lottieComposition);
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m24645F(String str, AtomicBoolean atomicBoolean, LottieComposition lottieComposition) {
        f25890a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ LottieResult m24648I(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m24673w(context, i10, str);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ LottieResult m24649J(Context context, String str, String str2) {
        LottieResult<LottieComposition> lottieResultM12700c = L2.m24617d(context).m12700c(str, str2);
        if (str2 != null && lottieResultM12700c.m24567b() != null) {
            LottieCompositionCache.m10359b().m10361c(str2, lottieResultM12700c.m24567b());
        }
        return lottieResultM12700c;
    }

    /* JADX INFO: renamed from: K */
    public static String m24650K(Context context, @RawRes int i10) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m24641B(context) ? "_night_" : "_day_");
        sb.append(i10);
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static LottieTask<LottieComposition> m24658h(@Nullable final String str, Callable<LottieResult<LottieComposition>> callable) {
        final LottieComposition lottieCompositionM10360a = str == null ? null : LottieCompositionCache.m10359b().m10360a(str);
        if (lottieCompositionM10360a != null) {
            return new LottieTask<>(new Callable() { // from class: com.airbnb.lottie.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieCompositionFactory.m24644E(lottieCompositionM10360a);
                }
            });
        }
        if (str != null) {
            Map<String, LottieTask<LottieComposition>> map = f25890a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        LottieTask<LottieComposition> lottieTask = new LottieTask<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            lottieTask.m24571d(new LottieListener() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m24645F(str, atomicBoolean, (LottieComposition) obj);
                }
            });
            lottieTask.m24570c(new LottieListener() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m24643D(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f25890a.put(str, lottieTask);
            }
        }
        return lottieTask;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static LottieImageAsset m24659i(LottieComposition lottieComposition, String str) {
        for (LottieImageAsset lottieImageAsset : lottieComposition.m24627j().values()) {
            if (lottieImageAsset.m24560b().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static LottieTask<LottieComposition> m24660j(Context context, String str) {
        return m24661k(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: k */
    public static LottieTask<LottieComposition> m24661k(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m24658h(str2, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m24663m(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: l */
    public static LottieResult<LottieComposition> m24662l(Context context, String str) {
        return m24663m(context, str, "asset_" + str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: m */
    public static LottieResult<LottieComposition> m24663m(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m24665o(context.getAssets().open(str), str2);
            }
            return m24676z(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new LottieResult<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static LottieTask<LottieComposition> m24664n(final InputStream inputStream, @Nullable final String str) {
        return m24658h(str, new Callable() { // from class: com.airbnb.lottie.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m24665o(inputStream, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: o */
    public static LottieResult<LottieComposition> m24665o(InputStream inputStream, @Nullable String str) {
        return m24666p(inputStream, str, true);
    }

    @WorkerThread
    /* JADX INFO: renamed from: p */
    public static LottieResult<LottieComposition> m24666p(InputStream inputStream, @Nullable String str, boolean z9) {
        try {
            return m24667q(JsonReader.m13530D(C2707g.m14185b(C2707g.m14188e(inputStream))), str);
        } finally {
            if (z9) {
                Utils2.m13863c(inputStream);
            }
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: q */
    public static LottieResult<LottieComposition> m24667q(JsonReader jsonReader, @Nullable String str) {
        return m24668r(jsonReader, str, true);
    }

    /* JADX INFO: renamed from: r */
    public static LottieResult<LottieComposition> m24668r(JsonReader jsonReader, @Nullable String str, boolean z9) {
        try {
            LottieComposition lottieCompositionM13116a = LottieCompositionMoshiParser.m13116a(jsonReader);
            if (str != null) {
                LottieCompositionCache.m10359b().m10361c(str, lottieCompositionM13116a);
            }
            return new LottieResult<>(lottieCompositionM13116a);
        } catch (Exception e10) {
            return new LottieResult<>((Throwable) e10);
        } finally {
            if (z9) {
                Utils2.m13863c(jsonReader);
            }
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: s */
    public static LottieResult<LottieComposition> m24669s(String str, @Nullable String str2) {
        return m24667q(JsonReader.m13530D(C2707g.m14185b(C2707g.m14188e(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    /* JADX INFO: renamed from: t */
    public static LottieTask<LottieComposition> m24670t(Context context, @RawRes int i10) {
        return m24671u(context, i10, m24650K(context, i10));
    }

    /* JADX INFO: renamed from: u */
    public static LottieTask<LottieComposition> m24671u(Context context, @RawRes final int i10, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m24658h(str, new Callable() { // from class: com.airbnb.lottie.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m24648I(weakReference, applicationContext, i10, str);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: v */
    public static LottieResult<LottieComposition> m24672v(Context context, @RawRes int i10) {
        return m24673w(context, i10, m24650K(context, i10));
    }

    @WorkerThread
    /* JADX INFO: renamed from: w */
    public static LottieResult<LottieComposition> m24673w(Context context, @RawRes int i10, @Nullable String str) {
        try {
            BufferedSource bufferedSourceM14185b = C2707g.m14185b(C2707g.m14188e(context.getResources().openRawResource(i10)));
            return m24642C(bufferedSourceM14185b).booleanValue() ? m24676z(new ZipInputStream(bufferedSourceM14185b.mo14150o()), str) : m24665o(bufferedSourceM14185b.mo14150o(), str);
        } catch (Resources.NotFoundException e10) {
            return new LottieResult<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: x */
    public static LottieTask<LottieComposition> m24674x(Context context, String str) {
        return m24675y(context, str, "url_" + str);
    }

    /* JADX INFO: renamed from: y */
    public static LottieTask<LottieComposition> m24675y(final Context context, final String str, @Nullable final String str2) {
        return m24658h(str2, new Callable() { // from class: com.airbnb.lottie.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m24649J(context, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: z */
    public static LottieResult<LottieComposition> m24676z(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return m24640A(zipInputStream, str);
        } finally {
            Utils2.m13863c(zipInputStream);
        }
    }
}
