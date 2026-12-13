package p104L4;

import java.util.List;
import p185U4.MiscUtils;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.d, reason: use source file name */
/* JADX INFO: compiled from: FloatKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation(List<Keyframe<Float>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public float m3631p() {
        return m3632q(m3601b(), m3603d());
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
    public float m3632q(Keyframe<Float> keyframe, float f9) {
        Float f10;
        if (keyframe.f5921b == null || keyframe.f5922c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        return (lottieValueCallback == 0 || (f10 = (Float) lottieValueCallback.m6967b(keyframe.f5926g, keyframe.f5927h.floatValue(), keyframe.f5921b, keyframe.f5922c, f9, m3604e(), m3605f())) == null) ? MiscUtils.m6567i(keyframe.m6956f(), keyframe.m6953c(), f9) : f10.floatValue();
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float mo3608i(Keyframe<Float> keyframe, float f9) {
        return Float.valueOf(m3632q(keyframe, f9));
    }
}
