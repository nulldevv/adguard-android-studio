package p104L4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p185U4.Utils2;
import p194V4.Keyframe;

/* JADX INFO: renamed from: L4.i, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframe extends Keyframe<PointF> {

    /* JADX INFO: renamed from: q */
    @Nullable
    public Path f2973q;

    /* JADX INFO: renamed from: r */
    public final Keyframe<PointF> f2974r;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.f5921b, keyframe.f5922c, keyframe.f5923d, keyframe.f5924e, keyframe.f5925f, keyframe.f5926g, keyframe.f5927h);
        this.f2974r = keyframe;
        m3641i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m3641i() {
        T t9;
        T t10;
        T t11 = this.f5922c;
        boolean z9 = (t11 == 0 || (t10 = this.f5921b) == 0 || !((PointF) t10).equals(((PointF) t11).x, ((PointF) t11).y)) ? false : true;
        T t12 = this.f5921b;
        if (t12 == 0 || (t9 = this.f5922c) == 0 || z9) {
            return;
        }
        Keyframe<PointF> keyframe = this.f2974r;
        this.f2973q = Utils2.m6573d((PointF) t12, (PointF) t9, keyframe.f5934o, keyframe.f5935p);
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public Path m3642j() {
        return this.f2973q;
    }
}
