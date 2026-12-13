package p122N4;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: renamed from: N4.g, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class LottieCompositionCache {

    /* JADX INFO: renamed from: b */
    public static final LottieCompositionCache f3829b = new LottieCompositionCache();

    /* JADX INFO: renamed from: a */
    public final LruCache<String, LottieComposition> f3830a = new LruCache<>(20);

    @VisibleForTesting
    public LottieCompositionCache() {
    }

    /* JADX INFO: renamed from: b */
    public static LottieCompositionCache m4563b() {
        return f3829b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public LottieComposition m4564a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f3830a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public void m4565c(@Nullable String str, LottieComposition lottieComposition) {
        if (str == null) {
            return;
        }
        this.f3830a.put(str, lottieComposition);
    }
}
