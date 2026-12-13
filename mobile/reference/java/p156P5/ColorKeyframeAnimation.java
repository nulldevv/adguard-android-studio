package p156P5;

import java.util.List;
import p246Y5.GammaEvaluator;
import p246Y5.MiscUtils;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.b, reason: use source file name */
/* JADX INFO: compiled from: ColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ColorKeyframeAnimation extends KeyframeAnimation<Integer> {
    public ColorKeyframeAnimation(List<Keyframe<Integer>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public int m9633p() {
        return m9634q(m9614b(), m9616d());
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
    public int m9634q(Keyframe<Integer> keyframe, float f10) {
        Integer num;
        if (keyframe.f12708b == null || keyframe.f12709c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        return (lottieValueCallback == 0 || (num = (Integer) lottieValueCallback.m14079b(keyframe.f12713g, keyframe.f12714h.floatValue(), keyframe.f12708b, keyframe.f12709c, f10, m9617e(), m9618f())) == null) ? GammaEvaluator.m13818c(MiscUtils.m13851b(f10, 0.0f, 1.0f), keyframe.f12708b.intValue(), keyframe.f12709c.intValue()) : num.intValue();
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer mo9621i(Keyframe<Integer> keyframe, float f10) {
        return Integer.valueOf(m9634q(keyframe, f10));
    }
}
