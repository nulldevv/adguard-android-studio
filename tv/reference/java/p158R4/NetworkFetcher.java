package p158R4;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import io.sentry.instrumentation.file.SentryFileInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p185U4.Logger3;

/* JADX INFO: renamed from: R4.h, reason: use source file name */
/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NetworkFetcher {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final NetworkCache f5062a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LottieNetworkFetcher f5063b;

    public NetworkFetcher(@NonNull NetworkCache networkCache, @NonNull LottieNetworkFetcher lottieNetworkFetcher) {
        this.f5062a = networkCache;
        this.f5063b = lottieNetworkFetcher;
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final LottieComposition m5741a(@NonNull String str, @Nullable String str2) {
        Pair<FileExtension, InputStream> pairM5736a;
        if (str2 == null || (pairM5736a = this.f5062a.m5736a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM5736a.first;
        InputStream inputStream = (InputStream) pairM5736a.second;
        LottieResult<LottieComposition> lottieResultM12696y = fileExtension == FileExtension.ZIP ? LottieCompositionFactory.m12696y(new ZipInputStream(inputStream), str) : LottieCompositionFactory.m12686o(inputStream, str);
        if (lottieResultM12696y.m12590b() != null) {
            return lottieResultM12696y.m12590b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final LottieResult<LottieComposition> m5742b(@NonNull String str, @Nullable String str2) {
        Logger3.m6531a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                LottieFetchResult lottieFetchResultMo5733a = this.f5063b.mo5733a(str);
                if (!lottieFetchResultMo5733a.mo5732u0()) {
                    LottieResult<LottieComposition> lottieResult = new LottieResult<>(new IllegalArgumentException(lottieFetchResultMo5733a.mo5729c0()));
                    try {
                        lottieFetchResultMo5733a.close();
                    } catch (IOException e9) {
                        Logger3.m6534d("LottieFetchResult close failed ", e9);
                    }
                    return lottieResult;
                }
                LottieResult<LottieComposition> lottieResultM5744d = m5744d(str, lottieFetchResultMo5733a.mo5731h0(), lottieFetchResultMo5733a.mo5728a0(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(lottieResultM5744d.m12590b() != null);
                Logger3.m6531a(sb.toString());
                try {
                    lottieFetchResultMo5733a.close();
                } catch (IOException e10) {
                    Logger3.m6534d("LottieFetchResult close failed ", e10);
                }
                return lottieResultM5744d;
            } catch (Exception e11) {
                LottieResult<LottieComposition> lottieResult2 = new LottieResult<>(e11);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e12) {
                        Logger3.m6534d("LottieFetchResult close failed ", e12);
                    }
                }
                return lottieResult2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e13) {
                    Logger3.m6534d("LottieFetchResult close failed ", e13);
                }
            }
            throw th;
        }
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public LottieResult<LottieComposition> m5743c(@NonNull String str, @Nullable String str2) {
        LottieComposition lottieCompositionM5741a = m5741a(str, str2);
        if (lottieCompositionM5741a != null) {
            return new LottieResult<>(lottieCompositionM5741a);
        }
        Logger3.m6531a("Animation for " + str + " not found in cache. Fetching from network.");
        return m5742b(str, str2);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final LottieResult<LottieComposition> m5744d(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        FileExtension fileExtension;
        LottieResult<LottieComposition> lottieResultM5746f;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            Logger3.m6531a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            lottieResultM5746f = m5746f(str, inputStream, str3);
        } else {
            Logger3.m6531a("Received json response.");
            fileExtension = FileExtension.JSON;
            lottieResultM5746f = m5745e(str, inputStream, str3);
        }
        if (str3 != null && lottieResultM5746f.m12590b() != null) {
            this.f5062a.m5739e(str, fileExtension);
        }
        return lottieResultM5746f;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final LottieResult<LottieComposition> m5745e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) {
        if (str2 == null) {
            return LottieCompositionFactory.m12686o(inputStream, null);
        }
        String absolutePath = this.f5062a.m5740f(str, inputStream, FileExtension.JSON).getAbsolutePath();
        return LottieCompositionFactory.m12686o(SentryFileInputStream.b.m17597c(new FileInputStream(absolutePath), absolutePath), str);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final LottieResult<LottieComposition> m5746f(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        if (str2 == null) {
            return LottieCompositionFactory.m12696y(new ZipInputStream(inputStream), null);
        }
        File fileM5740f = this.f5062a.m5740f(str, inputStream, FileExtension.ZIP);
        return LottieCompositionFactory.m12696y(new ZipInputStream(SentryFileInputStream.b.m17595a(new FileInputStream(fileM5740f), fileM5740f)), str);
    }
}
