package p156P5;

import java.util.List;
import p176R5.DocumentData;
import p256Z5.Keyframe;
import p256Z5.LottieFrameInfo;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.o, reason: use source file name */
/* JADX INFO: compiled from: TextKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {

    /* JADX INFO: renamed from: P5.o$a */
    /* JADX INFO: compiled from: TextKeyframeAnimation.java */
    public class a extends LottieValueCallback<DocumentData> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LottieFrameInfo f8375d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LottieValueCallback f8376e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ DocumentData f8377f;

        public a(LottieFrameInfo lottieFrameInfo, LottieValueCallback lottieValueCallback, DocumentData documentData) {
            this.f8375d = lottieFrameInfo;
            this.f8376e = lottieValueCallback;
            this.f8377f = documentData;
        }

        @Override // p256Z5.LottieValueCallback
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public DocumentData mo9642a(LottieFrameInfo<DocumentData> lottieFrameInfo) {
            this.f8375d.m14078h(lottieFrameInfo.m14076f(), lottieFrameInfo.m14071a(), lottieFrameInfo.m14077g().f8855a, lottieFrameInfo.m14072b().f8855a, lottieFrameInfo.m14074d(), lottieFrameInfo.m14073c(), lottieFrameInfo.m14075e());
            String str = (String) this.f8376e.mo9642a(this.f8375d);
            DocumentData documentDataM14072b = lottieFrameInfo.m14073c() == 1.0f ? lottieFrameInfo.m14072b() : lottieFrameInfo.m14077g();
            this.f8377f.m10342a(str, documentDataM14072b.f8856b, documentDataM14072b.f8857c, documentDataM14072b.f8858d, documentDataM14072b.f8859e, documentDataM14072b.f8860f, documentDataM14072b.f8861g, documentDataM14072b.f8862h, documentDataM14072b.f8863i, documentDataM14072b.f8864j, documentDataM14072b.f8865k);
            return this.f8377f;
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
    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public DocumentData mo9621i(Keyframe<DocumentData> keyframe, float f10) {
        DocumentData documentData;
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        if (lottieValueCallback == 0) {
            return (f10 != 1.0f || (documentData = keyframe.f12709c) == null) ? keyframe.f12708b : documentData;
        }
        float f11 = keyframe.f12713g;
        Float f12 = keyframe.f12714h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        DocumentData documentData2 = keyframe.f12708b;
        DocumentData documentData3 = documentData2;
        DocumentData documentData4 = keyframe.f12709c;
        return (DocumentData) lottieValueCallback.m14079b(f11, fFloatValue, documentData3, documentData4 == null ? documentData2 : documentData4, f10, m9616d(), m9618f());
    }

    /* JADX INFO: renamed from: q */
    public void m9667q(LottieValueCallback<String> lottieValueCallback) {
        super.m9626n(new a(new LottieFrameInfo(), lottieValueCallback, new DocumentData()));
    }
}
