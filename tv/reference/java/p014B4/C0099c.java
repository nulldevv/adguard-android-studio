package p014B4;

import java.util.Locale;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B4.c */
/* JADX INFO: compiled from: Locale.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"LB4/c;", "", "Ljava/util/Locale;", "platformLocale", "<init>", "(Ljava/util/Locale;)V", "a", "Ljava/util/Locale;", "()Ljava/util/Locale;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C0099c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Locale platformLocale;

    public C0099c(Locale platformLocale) {
        Intrinsics.m19859f(platformLocale, "platformLocale");
        this.platformLocale = platformLocale;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Locale getPlatformLocale() {
        return this.platformLocale;
    }
}
