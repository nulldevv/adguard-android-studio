package p104L4;

import java.util.List;
import p185U4.GammaEvaluator;
import p185U4.MiscUtils;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.b, reason: use source file name */
/* JADX INFO: compiled from: ColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ColorKeyframeAnimation extends KeyframeAnimation<Integer> {
    public ColorKeyframeAnimation(List<Keyframe<Integer>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public int m3620p() {
        return m3621q(m3601b(), m3603d());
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
    public int m3621q(Keyframe<Integer> keyframe, float f9) {
        Integer num;
        if (keyframe.f5921b == null || keyframe.f5922c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        return (lottieValueCallback == 0 || (num = (Integer) lottieValueCallback.m6967b(keyframe.f5926g, keyframe.f5927h.floatValue(), keyframe.f5921b, keyframe.f5922c, f9, m3604e(), m3605f())) == null) ? GammaEvaluator.m6527c(MiscUtils.m6560b(f9, 0.0f, 1.0f), keyframe.f5921b.intValue(), keyframe.f5922c.intValue()) : num.intValue();
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer mo3608i(Keyframe<Integer> keyframe, float f9) {
        return Integer.valueOf(m3621q(keyframe, f9));
    }
}
