package p104L4;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.j, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f2975i;

    /* JADX INFO: renamed from: j */
    public final float[] f2976j;

    /* JADX INFO: renamed from: k */
    public final PathMeasure f2977k;

    /* JADX INFO: renamed from: l */
    public PathKeyframe f2978l;

    public PathKeyframeAnimation(List<? extends Keyframe<PointF>> list) {
        super(list);
        this.f2975i = new PointF();
        this.f2976j = new float[2];
        this.f2977k = new PathMeasure();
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
    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo3608i(Keyframe<PointF> keyframe, float f9) {
        PointF pointF;
        PathKeyframe pathKeyframe = (PathKeyframe) keyframe;
        Path pathM3642j = pathKeyframe.m3642j();
        if (pathM3642j == null) {
            return keyframe.f5921b;
        }
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        if (lottieValueCallback != 0 && (pointF = (PointF) lottieValueCallback.m6967b(pathKeyframe.f5926g, pathKeyframe.f5927h.floatValue(), (PointF) pathKeyframe.f5921b, (PointF) pathKeyframe.f5922c, m3604e(), f9, m3605f())) != null) {
            return pointF;
        }
        if (this.f2978l != pathKeyframe) {
            this.f2977k.setPath(pathM3642j, false);
            this.f2978l = pathKeyframe;
        }
        PathMeasure pathMeasure = this.f2977k;
        pathMeasure.getPosTan(f9 * pathMeasure.getLength(), this.f2976j, null);
        PointF pointF2 = this.f2975i;
        float[] fArr = this.f2976j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f2975i;
    }
}
