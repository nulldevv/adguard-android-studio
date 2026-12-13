package p156P5;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p246Y5.Utils2;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: P5.i, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframe extends Keyframe<PointF> {

    /* JADX INFO: renamed from: q */
    @Nullable
    public Path f8358q;

    /* JADX INFO: renamed from: r */
    public final Keyframe<PointF> f8359r;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.f12708b, keyframe.f12709c, keyframe.f12710d, keyframe.f12711e, keyframe.f12712f, keyframe.f12713g, keyframe.f12714h);
        this.f8359r = keyframe;
        m9654i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m9654i() {
        T t10;
        T t11;
        T t12 = this.f12709c;
        boolean z9 = (t12 == 0 || (t11 = this.f12708b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f12708b;
        if (t13 == 0 || (t10 = this.f12709c) == 0 || z9) {
            return;
        }
        Keyframe<PointF> keyframe = this.f8359r;
        this.f8358q = Utils2.m13864d((PointF) t13, (PointF) t10, keyframe.f12721o, keyframe.f12722p);
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public Path m9655j() {
        return this.f8358q;
    }
}
