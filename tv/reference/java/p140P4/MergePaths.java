package p140P4;

import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.MergePathsContent;
import p149Q4.BaseLayer;
import p185U4.Logger3;

/* JADX INFO: renamed from: P4.i, reason: use source file name */
/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: classes2.dex */
public class MergePaths implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4388a;

    /* JADX INFO: renamed from: b */
    public final a f4389b;

    /* JADX INFO: renamed from: c */
    public final boolean f4390c;

    /* JADX INFO: renamed from: P4.i$a */
    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a forId(int i9) {
            if (i9 == 1) {
                return MERGE;
            }
            if (i9 == 2) {
                return ADD;
            }
            if (i9 == 3) {
                return SUBTRACT;
            }
            if (i9 != 4) {
                return i9 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public MergePaths(String str, a aVar, boolean z9) {
        this.f4388a = str;
        this.f4389b = aVar;
        this.f4390c = z9;
    }

    @Override // p140P4.ContentModel
    @Nullable
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        if (lottieDrawable.m12496A()) {
            return new MergePathsContent(this);
        }
        Logger3.m6533c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m5165b() {
        return this.f4389b;
    }

    /* JADX INFO: renamed from: c */
    public String m5166c() {
        return this.f4388a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5167d() {
        return this.f4390c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f4389b + CoreConstants.CURLY_RIGHT;
    }
}
