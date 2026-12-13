package p156P5;

import android.graphics.PointF;
import java.util.List;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.k, reason: use source file name */
/* JADX INFO: compiled from: PointKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f8364i;

    public PointKeyframeAnimation(List<Keyframe<PointF>> list) {
        super(list);
        this.f8364i = new PointF();
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo9621i(Keyframe<PointF> keyframe, float f10) {
        return mo9622j(keyframe, f10, f10, f10);
    }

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
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo9622j(Keyframe<PointF> keyframe, float f10, float f11, float f12) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = keyframe.f12708b;
        if (pointF3 == null || (pointF = keyframe.f12709c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        if (lottieValueCallback != 0 && (pointF2 = (PointF) lottieValueCallback.m14079b(keyframe.f12713g, keyframe.f12714h.floatValue(), pointF4, pointF5, f10, m9617e(), m9618f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f8364i;
        float f13 = pointF4.x;
        float f14 = f13 + (f11 * (pointF5.x - f13));
        float f15 = pointF4.y;
        pointF6.set(f14, f15 + (f12 * (pointF5.y - f15)));
        return this.f8364i;
    }
}
