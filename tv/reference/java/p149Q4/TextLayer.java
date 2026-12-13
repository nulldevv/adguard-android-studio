package p149Q4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p095K4.ContentGroup;
import p104L4.BaseKeyframeAnimation;
import p104L4.TextKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p122N4.DocumentData;
import p122N4.Font;
import p122N4.FontCharacter;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTextProperties;
import p140P4.ShapeGroup;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: Q4.i, reason: use source file name */
/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class TextLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final StringBuilder f4827D;

    /* JADX INFO: renamed from: E */
    public final RectF f4828E;

    /* JADX INFO: renamed from: F */
    public final Matrix f4829F;

    /* JADX INFO: renamed from: G */
    public final Paint f4830G;

    /* JADX INFO: renamed from: H */
    public final Paint f4831H;

    /* JADX INFO: renamed from: I */
    public final Map<FontCharacter, List<ContentGroup>> f4832I;

    /* JADX INFO: renamed from: J */
    public final LongSparseArray<String> f4833J;

    /* JADX INFO: renamed from: K */
    public final TextKeyframeAnimation f4834K;

    /* JADX INFO: renamed from: L */
    public final LottieDrawable f4835L;

    /* JADX INFO: renamed from: M */
    public final LottieComposition f4836M;

    /* JADX INFO: renamed from: N */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f4837N;

    /* JADX INFO: renamed from: O */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f4838O;

    /* JADX INFO: renamed from: P */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f4839P;

    /* JADX INFO: renamed from: Q */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f4840Q;

    /* JADX INFO: renamed from: R */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4841R;

    /* JADX INFO: renamed from: S */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4842S;

    /* JADX INFO: renamed from: T */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4843T;

    /* JADX INFO: renamed from: U */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4844U;

    /* JADX INFO: renamed from: V */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4845V;

    /* JADX INFO: renamed from: W */
    @Nullable
    public BaseKeyframeAnimation<Typeface, Typeface> f4846W;

    /* JADX INFO: renamed from: Q4.i$a */
    /* JADX INFO: compiled from: TextLayer.java */
    public class a extends Paint {
        public a(int i9) {
            super(i9);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: Q4.i$b */
    /* JADX INFO: compiled from: TextLayer.java */
    public class b extends Paint {
        public b(int i9) {
            super(i9);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: Q4.i$c */
    /* JADX INFO: compiled from: TextLayer.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4849a;

        static {
            int[] iArr = new int[DocumentData.a.values().length];
            f4849a = iArr;
            try {
                iArr[DocumentData.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4849a[DocumentData.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4849a[DocumentData.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TextLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer2);
        this.f4827D = new StringBuilder(2);
        this.f4828E = new RectF();
        this.f4829F = new Matrix();
        this.f4830G = new a(1);
        this.f4831H = new b(1);
        this.f4832I = new HashMap();
        this.f4833J = new LongSparseArray<>();
        this.f4835L = lottieDrawable;
        this.f4836M = layer2.m5478b();
        TextKeyframeAnimation textKeyframeAnimationMo4731m = layer2.m5495s().mo4731m();
        this.f4834K = textKeyframeAnimationMo4731m;
        textKeyframeAnimationMo4731m.m3600a(this);
        m5458i(textKeyframeAnimationMo4731m);
        AnimatableTextProperties animatableTextPropertiesM5496t = layer2.m5496t();
        if (animatableTextPropertiesM5496t != null && (animatableColorValue2 = animatableTextPropertiesM5496t.f3946a) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m = animatableColorValue2.mo4731m();
            this.f4837N = baseKeyframeAnimationMo4731m;
            baseKeyframeAnimationMo4731m.m3600a(this);
            m5458i(this.f4837N);
        }
        if (animatableTextPropertiesM5496t != null && (animatableColorValue = animatableTextPropertiesM5496t.f3947b) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m2 = animatableColorValue.mo4731m();
            this.f4839P = baseKeyframeAnimationMo4731m2;
            baseKeyframeAnimationMo4731m2.m3600a(this);
            m5458i(this.f4839P);
        }
        if (animatableTextPropertiesM5496t != null && (animatableFloatValue2 = animatableTextPropertiesM5496t.f3948c) != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m3 = animatableFloatValue2.mo4731m();
            this.f4841R = baseKeyframeAnimationMo4731m3;
            baseKeyframeAnimationMo4731m3.m3600a(this);
            m5458i(this.f4841R);
        }
        if (animatableTextPropertiesM5496t == null || (animatableFloatValue = animatableTextPropertiesM5496t.f3949d) == null) {
            return;
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m4 = animatableFloatValue.mo4731m();
        this.f4843T = baseKeyframeAnimationMo4731m4;
        baseKeyframeAnimationMo4731m4.m3600a(this);
        m5458i(this.f4843T);
    }

    /* JADX INFO: renamed from: O */
    public final void m5502O(DocumentData.a aVar, Canvas canvas, float f9) {
        int i9 = c.f4849a[aVar.ordinal()];
        if (i9 == 2) {
            canvas.translate(-f9, 0.0f);
        } else {
            if (i9 != 3) {
                return;
            }
            canvas.translate((-f9) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m5503P(String str, int i9) {
        int iCodePointAt = str.codePointAt(i9);
        int iCharCount = Character.charCount(iCodePointAt) + i9;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m5516c0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j9 = iCodePointAt;
        if (this.f4833J.containsKey(j9)) {
            return this.f4833J.get(j9);
        }
        this.f4827D.setLength(0);
        while (i9 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i9);
            this.f4827D.appendCodePoint(iCodePointAt3);
            i9 += Character.charCount(iCodePointAt3);
        }
        String string = this.f4827D.toString();
        this.f4833J.put(j9, string);
        return string;
    }

    /* JADX INFO: renamed from: Q */
    public final void m5504Q(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: R */
    public final void m5505R(FontCharacter fontCharacter, Matrix matrix, float f9, DocumentData documentData, Canvas canvas) {
        List<ContentGroup> listM5512Y = m5512Y(fontCharacter);
        for (int i9 = 0; i9 < listM5512Y.size(); i9++) {
            Path path = listM5512Y.get(i9).getPath();
            path.computeBounds(this.f4828E, false);
            this.f4829F.set(matrix);
            this.f4829F.preTranslate(0.0f, (-documentData.f3810g) * Utils2.m6574e());
            this.f4829F.preScale(f9, f9);
            path.transform(this.f4829F);
            if (documentData.f3814k) {
                m5508U(path, this.f4830G, canvas);
                m5508U(path, this.f4831H, canvas);
            } else {
                m5508U(path, this.f4831H, canvas);
                m5508U(path, this.f4830G, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m5506S(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f3814k) {
            m5504Q(str, this.f4830G, canvas);
            m5504Q(str, this.f4831H, canvas);
        } else {
            m5504Q(str, this.f4831H, canvas);
            m5504Q(str, this.f4830G, canvas);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m5507T(String str, DocumentData documentData, Canvas canvas, float f9) {
        int length = 0;
        while (length < str.length()) {
            String strM5503P = m5503P(str, length);
            length += strM5503P.length();
            m5506S(strM5503P, documentData, canvas);
            canvas.translate(this.f4830G.measureText(strM5503P) + f9, 0.0f);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m5508U(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: V */
    public final void m5509V(String str, DocumentData documentData, Matrix matrix, Font font, Canvas canvas, float f9, float f10) {
        float fFloatValue;
        for (int i9 = 0; i9 < str.length(); i9++) {
            FontCharacter fontCharacter = this.f4836M.m12642c().get(FontCharacter.m4551c(str.charAt(i9), font.m4547a(), font.m4549c()));
            if (fontCharacter != null) {
                m5505R(fontCharacter, matrix, f10, documentData, canvas);
                float fM4553b = ((float) fontCharacter.m4553b()) * f10 * Utils2.m6574e() * f9;
                float f11 = documentData.f3808e / 10.0f;
                BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f4844U;
                if (baseKeyframeAnimation != null) {
                    fFloatValue = baseKeyframeAnimation.mo3607h().floatValue();
                } else {
                    BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f4843T;
                    if (baseKeyframeAnimation2 != null) {
                        fFloatValue = baseKeyframeAnimation2.mo3607h().floatValue();
                    }
                    canvas.translate(fM4553b + (f11 * f9), 0.0f);
                }
                f11 += fFloatValue;
                canvas.translate(fM4553b + (f11 * f9), 0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m5510W(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f4845V;
        float fFloatValue = (baseKeyframeAnimation != null ? baseKeyframeAnimation.mo3607h().floatValue() : documentData.f3806c) / 100.0f;
        float fM6576g = Utils2.m6576g(matrix);
        String str = documentData.f3804a;
        float fM6574e = documentData.f3809f * Utils2.m6574e();
        List<String> listM5514a0 = m5514a0(str);
        int size = listM5514a0.size();
        for (int i9 = 0; i9 < size; i9++) {
            String str2 = listM5514a0.get(i9);
            float fM5513Z = m5513Z(str2, font, fFloatValue, fM6576g);
            canvas.save();
            m5502O(documentData.f3807d, canvas, fM5513Z);
            canvas.translate(0.0f, (i9 * fM6574e) - (((size - 1) * fM6574e) / 2.0f));
            m5509V(str2, documentData, matrix, font, canvas, fM6576g, fFloatValue);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[LOOP:0: B:17:0x0082->B:18:0x0084, LOOP_END] */
    /* JADX INFO: renamed from: X */
    public final void m5511X(DocumentData documentData, Font font, Canvas canvas) {
        float fFloatValue;
        float fM6574e;
        List<String> listM5514a0;
        int size;
        int i9;
        Typeface typefaceM5515b0 = m5515b0(font);
        if (typefaceM5515b0 == null) {
            return;
        }
        String str = documentData.f3804a;
        this.f4835L.m12540W();
        this.f4830G.setTypeface(typefaceM5515b0);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f4845V;
        float fFloatValue2 = baseKeyframeAnimation != null ? baseKeyframeAnimation.mo3607h().floatValue() : documentData.f3806c;
        this.f4830G.setTextSize(Utils2.m6574e() * fFloatValue2);
        this.f4831H.setTypeface(this.f4830G.getTypeface());
        this.f4831H.setTextSize(this.f4830G.getTextSize());
        float fM6574e2 = documentData.f3809f * Utils2.m6574e();
        float f9 = documentData.f3808e / 10.0f;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f4844U;
        if (baseKeyframeAnimation2 == null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f4843T;
            if (baseKeyframeAnimation3 != null) {
                fFloatValue = baseKeyframeAnimation3.mo3607h().floatValue();
            }
            fM6574e = ((f9 * Utils2.m6574e()) * fFloatValue2) / 100.0f;
            listM5514a0 = m5514a0(str);
            size = listM5514a0.size();
            for (i9 = 0; i9 < size; i9++) {
                String str2 = listM5514a0.get(i9);
                float fMeasureText = this.f4831H.measureText(str2) + ((str2.length() - 1) * fM6574e);
                canvas.save();
                m5502O(documentData.f3807d, canvas, fMeasureText);
                canvas.translate(0.0f, (i9 * fM6574e2) - (((size - 1) * fM6574e2) / 2.0f));
                m5507T(str2, documentData, canvas, fM6574e);
                canvas.restore();
            }
        }
        fFloatValue = baseKeyframeAnimation2.mo3607h().floatValue();
        f9 += fFloatValue;
        fM6574e = ((f9 * Utils2.m6574e()) * fFloatValue2) / 100.0f;
        listM5514a0 = m5514a0(str);
        size = listM5514a0.size();
        while (i9 < size) {
            String str3 = listM5514a0.get(i9);
            float fMeasureText2 = this.f4831H.measureText(str3) + ((str3.length() - 1) * fM6574e);
            canvas.save();
            m5502O(documentData.f3807d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i9 * fM6574e2) - (((size - 1) * fM6574e2) / 2.0f));
            m5507T(str3, documentData, canvas, fM6574e);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final List<ContentGroup> m5512Y(FontCharacter fontCharacter) {
        if (this.f4832I.containsKey(fontCharacter)) {
            return this.f4832I.get(fontCharacter);
        }
        List<ShapeGroup> listM4552a = fontCharacter.m4552a();
        int size = listM4552a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(new ContentGroup(this.f4835L, this, listM4552a.get(i9)));
        }
        this.f4832I.put(fontCharacter, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: Z */
    public final float m5513Z(String str, Font font, float f9, float f10) {
        float fM4553b = 0.0f;
        for (int i9 = 0; i9 < str.length(); i9++) {
            FontCharacter fontCharacter = this.f4836M.m12642c().get(FontCharacter.m4551c(str.charAt(i9), font.m4547a(), font.m4549c()));
            if (fontCharacter != null) {
                fM4553b = (float) (((double) fM4553b) + (fontCharacter.m4553b() * ((double) f9) * ((double) Utils2.m6574e()) * ((double) f10)));
            }
        }
        return fM4553b;
    }

    /* JADX INFO: renamed from: a0 */
    public final List<String> m5514a0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    /* JADX INFO: renamed from: b0 */
    public final Typeface m5515b0(Font font) {
        Typeface typefaceMo3607h;
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation = this.f4846W;
        if (baseKeyframeAnimation != null && (typefaceMo3607h = baseKeyframeAnimation.mo3607h()) != null) {
            return typefaceMo3607h;
        }
        Typeface typefaceM12542X = this.f4835L.m12542X(font.m4547a(), font.m4549c());
        return typefaceM12542X != null ? typefaceM12542X : font.m4550d();
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m5516c0(int i9) {
        return Character.getType(i9) == 16 || Character.getType(i9) == 27 || Character.getType(i9) == 6 || Character.getType(i9) == 28 || Character.getType(i9) == 8 || Character.getType(i9) == 19;
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        rectF.set(0.0f, 0.0f, this.f4836M.m12641b().width(), this.f4836M.m12641b().height());
    }

    @Override // p149Q4.BaseLayer, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11327a) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f4838O;
            if (baseKeyframeAnimation != null) {
                m5450G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f4838O = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4838O = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            m5458i(this.f4838O);
            return;
        }
        if (t9 == LottieProperty.f11328b) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f4840Q;
            if (baseKeyframeAnimation2 != null) {
                m5450G(baseKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f4840Q = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4840Q = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m3600a(this);
            m5458i(this.f4840Q);
            return;
        }
        if (t9 == LottieProperty.f11345s) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f4842S;
            if (baseKeyframeAnimation3 != null) {
                m5450G(baseKeyframeAnimation3);
            }
            if (lottieValueCallback == null) {
                this.f4842S = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4842S = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m3600a(this);
            m5458i(this.f4842S);
            return;
        }
        if (t9 == LottieProperty.f11346t) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation4 = this.f4844U;
            if (baseKeyframeAnimation4 != null) {
                m5450G(baseKeyframeAnimation4);
            }
            if (lottieValueCallback == null) {
                this.f4844U = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4844U = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m3600a(this);
            m5458i(this.f4844U);
            return;
        }
        if (t9 == LottieProperty.f11317F) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.f4845V;
            if (baseKeyframeAnimation5 != null) {
                m5450G(baseKeyframeAnimation5);
            }
            if (lottieValueCallback == null) {
                this.f4845V = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4845V = valueCallbackKeyframeAnimation5;
            valueCallbackKeyframeAnimation5.m3600a(this);
            m5458i(this.f4845V);
            return;
        }
        if (t9 != LottieProperty.f11324M) {
            if (t9 == LottieProperty.f11326O) {
                this.f4834K.m3654q(lottieValueCallback);
                return;
            }
            return;
        }
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation6 = this.f4846W;
        if (baseKeyframeAnimation6 != null) {
            m5450G(baseKeyframeAnimation6);
        }
        if (lottieValueCallback == null) {
            this.f4846W = null;
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
        this.f4846W = valueCallbackKeyframeAnimation6;
        valueCallbackKeyframeAnimation6.m3600a(this);
        m5458i(this.f4846W);
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(Canvas canvas, Matrix matrix, int i9) {
        canvas.save();
        if (!this.f4835L.m12541W0()) {
            canvas.concat(matrix);
        }
        DocumentData documentDataMo3607h = this.f4834K.mo3607h();
        Font font = this.f4836M.m12646g().get(documentDataMo3607h.f3805b);
        if (font == null) {
            canvas.restore();
            return;
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f4838O;
        if (baseKeyframeAnimation != null) {
            this.f4830G.setColor(baseKeyframeAnimation.mo3607h().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f4837N;
            if (baseKeyframeAnimation2 != null) {
                this.f4830G.setColor(baseKeyframeAnimation2.mo3607h().intValue());
            } else {
                this.f4830G.setColor(documentDataMo3607h.f3811h);
            }
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation3 = this.f4840Q;
        if (baseKeyframeAnimation3 != null) {
            this.f4831H.setColor(baseKeyframeAnimation3.mo3607h().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation4 = this.f4839P;
            if (baseKeyframeAnimation4 != null) {
                this.f4831H.setColor(baseKeyframeAnimation4.mo3607h().intValue());
            } else {
                this.f4831H.setColor(documentDataMo3607h.f3812i);
            }
        }
        int iIntValue = ((this.f4777x.m3663h() == null ? 100 : this.f4777x.m3663h().mo3607h().intValue()) * 255) / 100;
        this.f4830G.setAlpha(iIntValue);
        this.f4831H.setAlpha(iIntValue);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.f4842S;
        if (baseKeyframeAnimation5 != null) {
            this.f4831H.setStrokeWidth(baseKeyframeAnimation5.mo3607h().floatValue());
        } else {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.f4841R;
            if (baseKeyframeAnimation6 != null) {
                this.f4831H.setStrokeWidth(baseKeyframeAnimation6.mo3607h().floatValue());
            } else {
                this.f4831H.setStrokeWidth(documentDataMo3607h.f3813j * Utils2.m6574e() * Utils2.m6576g(matrix));
            }
        }
        if (this.f4835L.m12541W0()) {
            m5510W(documentDataMo3607h, matrix, font, canvas);
        } else {
            m5511X(documentDataMo3607h, font, canvas);
        }
        canvas.restore();
    }
}
