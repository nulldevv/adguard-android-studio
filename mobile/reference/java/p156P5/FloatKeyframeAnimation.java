package p156P5;

import java.util.List;
import p246Y5.MiscUtils;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.d, reason: use source file name */
/* JADX INFO: compiled from: FloatKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation(List<Keyframe<Float>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public float m9644p() {
        return m9645q(m9614b(), m9616d());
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
    /* JADX INFO: renamed from: q */
    public float m9645q(Keyframe<Float> keyframe, float f10) {
        Float f11;
        if (keyframe.f12708b == null || keyframe.f12709c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        return (lottieValueCallback == 0 || (f11 = (Float) lottieValueCallback.m14079b(keyframe.f12713g, keyframe.f12714h.floatValue(), keyframe.f12708b, keyframe.f12709c, f10, m9617e(), m9618f())) == null) ? MiscUtils.m13858i(keyframe.m14068f(), keyframe.m14065c(), f10) : f11.floatValue();
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float mo9621i(Keyframe<Float> keyframe, float f10) {
        return Float.valueOf(m9645q(keyframe, f10));
    }
}
