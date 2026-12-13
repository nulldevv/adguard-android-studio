package p196T5;

import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.MergePathsContent;
import p206U5.BaseLayer;
import p246Y5.Logger3;

/* JADX INFO: renamed from: T5.i, reason: use source file name */
/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: classes2.dex */
public class MergePaths implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10056a;

    /* JADX INFO: renamed from: b */
    public final a f10057b;

    /* JADX INFO: renamed from: c */
    public final boolean f10058c;

    /* JADX INFO: renamed from: T5.i$a */
    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a forId(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public MergePaths(String str, a aVar, boolean z9) {
        this.f10056a = str;
        this.f10057b = aVar;
        this.f10058c = z9;
    }

    @Override // p196T5.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        if (lottieDrawable.m24472A()) {
            return new MergePathsContent(this);
        }
        Logger3.m13824c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m11568b() {
        return this.f10057b;
    }

    /* JADX INFO: renamed from: c */
    public String m11569c() {
        return this.f10056a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m11570d() {
        return this.f10058c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f10057b + CoreConstants.CURLY_RIGHT;
    }
}
