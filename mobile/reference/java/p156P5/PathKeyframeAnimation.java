package p156P5;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.j, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f8360i;

    /* JADX INFO: renamed from: j */
    public final float[] f8361j;

    /* JADX INFO: renamed from: k */
    public final PathMeasure f8362k;

    /* JADX INFO: renamed from: l */
    public PathKeyframe f8363l;

    public PathKeyframeAnimation(List<? extends Keyframe<PointF>> list) {
        super(list);
        this.f8360i = new PointF();
        this.f8361j = new float[2];
        this.f8362k = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo9621i(Keyframe<PointF> keyframe, float f10) {
        PointF pointF;
        PathKeyframe pathKeyframe = (PathKeyframe) keyframe;
        Path pathM9655j = pathKeyframe.m9655j();
        if (pathM9655j == null) {
            return keyframe.f12708b;
        }
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        if (lottieValueCallback != 0 && (pointF = (PointF) lottieValueCallback.m14079b(pathKeyframe.f12713g, pathKeyframe.f12714h.floatValue(), (PointF) pathKeyframe.f12708b, (PointF) pathKeyframe.f12709c, m9617e(), f10, m9618f())) != null) {
            return pointF;
        }
        if (this.f8363l != pathKeyframe) {
            this.f8362k.setPath(pathM9655j, false);
            this.f8363l = pathKeyframe;
        }
        PathMeasure pathMeasure = this.f8362k;
        pathMeasure.getPosTan(f10 * pathMeasure.getLength(), this.f8361j, null);
        PointF pointF2 = this.f8360i;
        float[] fArr = this.f8361j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f8360i;
    }
}
