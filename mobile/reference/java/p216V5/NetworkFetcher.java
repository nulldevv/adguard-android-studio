package p216V5;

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
import p246Y5.Logger3;

/* JADX INFO: renamed from: V5.h, reason: use source file name */
/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NetworkFetcher {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final NetworkCache f11243a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LottieNetworkFetcher f11244b;

    public NetworkFetcher(@NonNull NetworkCache networkCache, @NonNull LottieNetworkFetcher lottieNetworkFetcher) {
        this.f11243a = networkCache;
        this.f11244b = lottieNetworkFetcher;
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final LottieComposition m12698a(@NonNull String str, @Nullable String str2) {
        Pair<FileExtension, InputStream> pairM12693a;
        if (str2 == null || (pairM12693a = this.f11243a.m12693a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM12693a.first;
        InputStream inputStream = (InputStream) pairM12693a.second;
        LottieResult<LottieComposition> lottieResultM24676z = fileExtension == FileExtension.ZIP ? LottieCompositionFactory.m24676z(new ZipInputStream(inputStream), str) : LottieCompositionFactory.m24665o(inputStream, str);
        if (lottieResultM24676z.m24567b() != null) {
            return lottieResultM24676z.m24567b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final LottieResult<LottieComposition> m12699b(@NonNull String str, @Nullable String str2) {
        Logger3.m13822a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                LottieFetchResult lottieFetchResultMo12690a = this.f11244b.mo12690a(str);
                if (!lottieFetchResultMo12690a.mo12689w0()) {
                    LottieResult<LottieComposition> lottieResult = new LottieResult<>(new IllegalArgumentException(lottieFetchResultMo12690a.mo12685c0()));
                    try {
                        lottieFetchResultMo12690a.close();
                    } catch (IOException e10) {
                        Logger3.m13825d("LottieFetchResult close failed ", e10);
                    }
                    return lottieResult;
                }
                LottieResult<LottieComposition> lottieResultM12701d = m12701d(str, lottieFetchResultMo12690a.mo12687g0(), lottieFetchResultMo12690a.mo12688j(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(lottieResultM12701d.m24567b() != null);
                Logger3.m13822a(sb.toString());
                try {
                    lottieFetchResultMo12690a.close();
                } catch (IOException e11) {
                    Logger3.m13825d("LottieFetchResult close failed ", e11);
                }
                return lottieResultM12701d;
            } catch (Exception e12) {
                LottieResult<LottieComposition> lottieResult2 = new LottieResult<>(e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        Logger3.m13825d("LottieFetchResult close failed ", e13);
                    }
                }
                return lottieResult2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e14) {
                    Logger3.m13825d("LottieFetchResult close failed ", e14);
                }
            }
            throw th;
        }
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public LottieResult<LottieComposition> m12700c(@NonNull String str, @Nullable String str2) {
        LottieComposition lottieCompositionM12698a = m12698a(str, str2);
        if (lottieCompositionM12698a != null) {
            return new LottieResult<>(lottieCompositionM12698a);
        }
        Logger3.m13822a("Animation for " + str + " not found in cache. Fetching from network.");
        return m12699b(str, str2);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final LottieResult<LottieComposition> m12701d(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        FileExtension fileExtension;
        LottieResult<LottieComposition> lottieResultM12703f;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            Logger3.m13822a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            lottieResultM12703f = m12703f(str, inputStream, str3);
        } else {
            Logger3.m13822a("Received json response.");
            fileExtension = FileExtension.JSON;
            lottieResultM12703f = m12702e(str, inputStream, str3);
        }
        if (str3 != null && lottieResultM12703f.m24567b() != null) {
            this.f11243a.m12696e(str, fileExtension);
        }
        return lottieResultM12703f;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final LottieResult<LottieComposition> m12702e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) {
        if (str2 == null) {
            return LottieCompositionFactory.m24665o(inputStream, null);
        }
        String absolutePath = this.f11243a.m12697f(str, inputStream, FileExtension.JSON).getAbsolutePath();
        return LottieCompositionFactory.m24665o(SentryFileInputStream.b.m31777c(new FileInputStream(absolutePath), absolutePath), str);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final LottieResult<LottieComposition> m12703f(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        if (str2 == null) {
            return LottieCompositionFactory.m24676z(new ZipInputStream(inputStream), null);
        }
        File fileM12697f = this.f11243a.m12697f(str, inputStream, FileExtension.ZIP);
        return LottieCompositionFactory.m24676z(new ZipInputStream(SentryFileInputStream.b.m31775a(new FileInputStream(fileM12697f), fileM12697f)), str);
    }
}
