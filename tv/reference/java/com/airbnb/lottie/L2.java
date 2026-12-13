package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import java.io.File;
import p158R4.DefaultLottieNetworkFetcher;
import p158R4.LottieNetworkCacheProvider;
import p158R4.LottieNetworkFetcher;
import p158R4.NetworkCache;
import p158R4.NetworkFetcher;

/* JADX INFO: renamed from: com.airbnb.lottie.c, reason: use source file name */
/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class L2 {

    /* JADX INFO: renamed from: a */
    public static boolean f11455a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f11456b = false;

    /* JADX INFO: renamed from: c */
    public static String[] f11457c;

    /* JADX INFO: renamed from: d */
    public static long[] f11458d;

    /* JADX INFO: renamed from: e */
    public static int f11459e;

    /* JADX INFO: renamed from: f */
    public static int f11460f;

    /* JADX INFO: renamed from: g */
    public static LottieNetworkFetcher f11461g;

    /* JADX INFO: renamed from: h */
    public static LottieNetworkCacheProvider f11462h;

    /* JADX INFO: renamed from: i */
    public static volatile NetworkFetcher f11463i;

    /* JADX INFO: renamed from: j */
    public static volatile NetworkCache f11464j;

    /* JADX INFO: renamed from: com.airbnb.lottie.c$a */
    /* JADX INFO: compiled from: L.java */
    public class a implements LottieNetworkCacheProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f11465a;

        public a(Context context) {
            this.f11465a = context;
        }

        @Override // p158R4.LottieNetworkCacheProvider
        @NonNull
        /* JADX INFO: renamed from: b */
        public File mo5734b() {
            return new File(this.f11465a.getCacheDir(), "lottie_network_cache");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12636a(String str) {
        if (f11456b) {
            int i9 = f11459e;
            if (i9 == 20) {
                f11460f++;
                return;
            }
            f11457c[i9] = str;
            f11458d[i9] = System.nanoTime();
            TraceCompat.beginSection(str);
            f11459e++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m12637b(String str) {
        int i9 = f11460f;
        if (i9 > 0) {
            f11460f = i9 - 1;
            return 0.0f;
        }
        if (!f11456b) {
            return 0.0f;
        }
        int i10 = f11459e - 1;
        f11459e = i10;
        if (i10 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f11457c[i10])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f11458d[f11459e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f11457c[f11459e] + ".");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static NetworkCache m12638c(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache = f11464j;
        if (networkCache == null) {
            synchronized (NetworkCache.class) {
                try {
                    networkCache = f11464j;
                    if (networkCache == null) {
                        LottieNetworkCacheProvider aVar = f11462h;
                        if (aVar == null) {
                            aVar = new a(applicationContext);
                        }
                        networkCache = new NetworkCache(aVar);
                        f11464j = networkCache;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkCache;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static NetworkFetcher m12639d(@NonNull Context context) {
        NetworkFetcher networkFetcher = f11463i;
        if (networkFetcher == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    networkFetcher = f11463i;
                    if (networkFetcher == null) {
                        NetworkCache networkCacheM12638c = m12638c(context);
                        LottieNetworkFetcher defaultLottieNetworkFetcher = f11461g;
                        if (defaultLottieNetworkFetcher == null) {
                            defaultLottieNetworkFetcher = new DefaultLottieNetworkFetcher();
                        }
                        networkFetcher = new NetworkFetcher(networkCacheM12638c, defaultLottieNetworkFetcher);
                        f11463i = networkFetcher;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkFetcher;
    }
}
