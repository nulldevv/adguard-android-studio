package p104L4;

import android.graphics.PointF;
import java.util.List;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.k, reason: use source file name */
/* JADX INFO: compiled from: PointKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f2979i;

    public PointKeyframeAnimation(List<Keyframe<PointF>> list) {
        super(list);
        this.f2979i = new PointF();
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo3608i(Keyframe<PointF> keyframe, float f9) {
        return mo3609j(keyframe, f9, f9, f9);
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
    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo3609j(Keyframe<PointF> keyframe, float f9, float f10, float f11) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = keyframe.f5921b;
        if (pointF3 == null || (pointF = keyframe.f5922c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        if (lottieValueCallback != 0 && (pointF2 = (PointF) lottieValueCallback.m6967b(keyframe.f5926g, keyframe.f5927h.floatValue(), pointF4, pointF5, f9, m3604e(), m3605f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f2979i;
        float f12 = pointF4.x;
        float f13 = f12 + (f10 * (pointF5.x - f12));
        float f14 = pointF4.y;
        pointF6.set(f13, f14 + (f11 * (pointF5.y - f14)));
        return this.f2979i;
    }
}
