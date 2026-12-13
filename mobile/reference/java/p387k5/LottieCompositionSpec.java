package p387k5;

import androidx.annotation.RawRes;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: k5.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: LottieCompositionSpec.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m34209d2 = {"Lk5/g;", "", "", "rawRes", "fallbackRawRes", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LottieCompositionSpec {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int rawRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int fallbackRawRes;

    public LottieCompositionSpec(@RawRes int i10, @RawRes int i11) {
        this.rawRes = i10;
        this.fallbackRawRes = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getFallbackRawRes() {
        return this.fallbackRawRes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getRawRes() {
        return this.rawRes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LottieCompositionSpec)) {
            return false;
        }
        LottieCompositionSpec lottieCompositionSpec = (LottieCompositionSpec) other;
        return this.rawRes == lottieCompositionSpec.rawRes && this.fallbackRawRes == lottieCompositionSpec.fallbackRawRes;
    }

    public int hashCode() {
        return (Integer.hashCode(this.rawRes) * 31) + Integer.hashCode(this.fallbackRawRes);
    }

    public String toString() {
        return "LottieCompositionSpec(rawRes=" + this.rawRes + ", fallbackRawRes=" + this.fallbackRawRes + ")";
    }
}
