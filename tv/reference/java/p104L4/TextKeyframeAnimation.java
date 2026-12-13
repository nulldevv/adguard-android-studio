package p104L4;

import java.util.List;
import p122N4.DocumentData;
import p194V4.Keyframe;
import p194V4.LottieFrameInfo;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.o, reason: use source file name */
/* JADX INFO: compiled from: TextKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {

    /* JADX INFO: renamed from: L4.o$a */
    /* JADX INFO: compiled from: TextKeyframeAnimation.java */
    public class a extends LottieValueCallback<DocumentData> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LottieFrameInfo f2990d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LottieValueCallback f2991e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ DocumentData f2992f;

        public a(LottieFrameInfo lottieFrameInfo, LottieValueCallback lottieValueCallback, DocumentData documentData) {
            this.f2990d = lottieFrameInfo;
            this.f2991e = lottieValueCallback;
            this.f2992f = documentData;
        }

        @Override // p194V4.LottieValueCallback
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public DocumentData mo3629a(LottieFrameInfo<DocumentData> lottieFrameInfo) {
            this.f2990d.m6966h(lottieFrameInfo.m6964f(), lottieFrameInfo.m6959a(), lottieFrameInfo.m6965g().f3804a, lottieFrameInfo.m6960b().f3804a, lottieFrameInfo.m6962d(), lottieFrameInfo.m6961c(), lottieFrameInfo.m6963e());
            String str = (String) this.f2991e.mo3629a(this.f2990d);
            DocumentData documentDataM6960b = lottieFrameInfo.m6961c() == 1.0f ? lottieFrameInfo.m6960b() : lottieFrameInfo.m6965g();
            this.f2992f.m4546a(str, documentDataM6960b.f3805b, documentDataM6960b.f3806c, documentDataM6960b.f3807d, documentDataM6960b.f3808e, documentDataM6960b.f3809f, documentDataM6960b.f3810g, documentDataM6960b.f3811h, documentDataM6960b.f3812i, documentDataM6960b.f3813j, documentDataM6960b.f3814k);
            return this.f2992f;
        }
    }

    public TextKeyframeAnimation(List<Keyframe<DocumentData>> list) {
        super(list);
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
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public DocumentData mo3608i(Keyframe<DocumentData> keyframe, float f9) {
        DocumentData documentData;
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        if (lottieValueCallback == 0) {
            return (f9 != 1.0f || (documentData = keyframe.f5922c) == null) ? keyframe.f5921b : documentData;
        }
        float f10 = keyframe.f5926g;
        Float f11 = keyframe.f5927h;
        float fFloatValue = f11 == null ? Float.MAX_VALUE : f11.floatValue();
        DocumentData documentData2 = keyframe.f5921b;
        DocumentData documentData3 = documentData2;
        DocumentData documentData4 = keyframe.f5922c;
        return (DocumentData) lottieValueCallback.m6967b(f10, fFloatValue, documentData3, documentData4 == null ? documentData2 : documentData4, f9, m3603d(), m3605f());
    }

    /* JADX INFO: renamed from: q */
    public void m3654q(LottieValueCallback<String> lottieValueCallback) {
        super.m3613n(new a(new LottieFrameInfo(), lottieValueCallback, new DocumentData()));
    }
}
