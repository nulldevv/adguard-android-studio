package p176R5;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: renamed from: R5.g, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class LottieCompositionCache {

    /* JADX INFO: renamed from: b */
    public static final LottieCompositionCache f8880b = new LottieCompositionCache();

    /* JADX INFO: renamed from: a */
    public final LruCache<String, LottieComposition> f8881a = new LruCache<>(20);

    @VisibleForTesting
    public LottieCompositionCache() {
    }

    /* JADX INFO: renamed from: b */
    public static LottieCompositionCache m10359b() {
        return f8880b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public LottieComposition m10360a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f8881a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public void m10361c(@Nullable String str, LottieComposition lottieComposition) {
        if (str == null) {
            return;
        }
        this.f8881a.put(str, lottieComposition);
    }
}
