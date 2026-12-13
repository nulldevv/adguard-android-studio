package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import java.io.File;
import p216V5.DefaultLottieNetworkFetcher;
import p216V5.LottieNetworkCacheProvider;
import p216V5.LottieNetworkFetcher;
import p216V5.NetworkCache;
import p216V5.NetworkFetcher;

/* JADX INFO: renamed from: com.airbnb.lottie.c, reason: use source file name */
/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class L2 {

    /* JADX INFO: renamed from: a */
    public static boolean f25842a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f25843b = false;

    /* JADX INFO: renamed from: c */
    public static String[] f25844c;

    /* JADX INFO: renamed from: d */
    public static long[] f25845d;

    /* JADX INFO: renamed from: e */
    public static int f25846e;

    /* JADX INFO: renamed from: f */
    public static int f25847f;

    /* JADX INFO: renamed from: g */
    public static LottieNetworkFetcher f25848g;

    /* JADX INFO: renamed from: h */
    public static LottieNetworkCacheProvider f25849h;

    /* JADX INFO: renamed from: i */
    public static volatile NetworkFetcher f25850i;

    /* JADX INFO: renamed from: j */
    public static volatile NetworkCache f25851j;

    /* JADX INFO: renamed from: com.airbnb.lottie.c$a */
    /* JADX INFO: compiled from: L.java */
    public class a implements LottieNetworkCacheProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f25852a;

        public a(Context context) {
            this.f25852a = context;
        }

        @Override // p216V5.LottieNetworkCacheProvider
        @NonNull
        /* JADX INFO: renamed from: b */
        public File mo12691b() {
            return new File(this.f25852a.getCacheDir(), "lottie_network_cache");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24614a(String str) {
        if (f25843b) {
            int i10 = f25846e;
            if (i10 == 20) {
                f25847f++;
                return;
            }
            f25844c[i10] = str;
            f25845d[i10] = System.nanoTime();
            TraceCompat.beginSection(str);
            f25846e++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m24615b(String str) {
        int i10 = f25847f;
        if (i10 > 0) {
            f25847f = i10 - 1;
            return 0.0f;
        }
        if (!f25843b) {
            return 0.0f;
        }
        int i11 = f25846e - 1;
        f25846e = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f25844c[i11])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f25845d[f25846e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f25844c[f25846e] + ".");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static NetworkCache m24616c(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache = f25851j;
        if (networkCache == null) {
            synchronized (NetworkCache.class) {
                try {
                    networkCache = f25851j;
                    if (networkCache == null) {
                        LottieNetworkCacheProvider aVar = f25849h;
                        if (aVar == null) {
                            aVar = new a(applicationContext);
                        }
                        networkCache = new NetworkCache(aVar);
                        f25851j = networkCache;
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
    public static NetworkFetcher m24617d(@NonNull Context context) {
        NetworkFetcher networkFetcher = f25850i;
        if (networkFetcher == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    networkFetcher = f25850i;
                    if (networkFetcher == null) {
                        NetworkCache networkCacheM24616c = m24616c(context);
                        LottieNetworkFetcher defaultLottieNetworkFetcher = f25848g;
                        if (defaultLottieNetworkFetcher == null) {
                            defaultLottieNetworkFetcher = new DefaultLottieNetworkFetcher();
                        }
                        networkFetcher = new NetworkFetcher(networkCacheM24616c, defaultLottieNetworkFetcher);
                        f25850i = networkFetcher;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkFetcher;
    }
}
