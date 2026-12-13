package p206U5;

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
import p146O5.ContentGroup;
import p156P5.BaseKeyframeAnimation;
import p156P5.TextKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p176R5.DocumentData;
import p176R5.Font;
import p176R5.FontCharacter;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTextProperties;
import p196T5.ShapeGroup;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: U5.i, reason: use source file name */
/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class TextLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    public final StringBuilder f10433D;

    /* JADX INFO: renamed from: E */
    public final RectF f10434E;

    /* JADX INFO: renamed from: F */
    public final Matrix f10435F;

    /* JADX INFO: renamed from: G */
    public final Paint f10436G;

    /* JADX INFO: renamed from: H */
    public final Paint f10437H;

    /* JADX INFO: renamed from: I */
    public final Map<FontCharacter, List<ContentGroup>> f10438I;

    /* JADX INFO: renamed from: J */
    public final LongSparseArray<String> f10439J;

    /* JADX INFO: renamed from: K */
    public final TextKeyframeAnimation f10440K;

    /* JADX INFO: renamed from: L */
    public final LottieDrawable f10441L;

    /* JADX INFO: renamed from: M */
    public final LottieComposition f10442M;

    /* JADX INFO: renamed from: N */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f10443N;

    /* JADX INFO: renamed from: O */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f10444O;

    /* JADX INFO: renamed from: P */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f10445P;

    /* JADX INFO: renamed from: Q */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f10446Q;

    /* JADX INFO: renamed from: R */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10447R;

    /* JADX INFO: renamed from: S */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10448S;

    /* JADX INFO: renamed from: T */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10449T;

    /* JADX INFO: renamed from: U */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10450U;

    /* JADX INFO: renamed from: V */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10451V;

    /* JADX INFO: renamed from: W */
    @Nullable
    public BaseKeyframeAnimation<Typeface, Typeface> f10452W;

    /* JADX INFO: renamed from: U5.i$a */
    /* JADX INFO: compiled from: TextLayer.java */
    public class a extends Paint {
        public a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: U5.i$b */
    /* JADX INFO: compiled from: TextLayer.java */
    public class b extends Paint {
        public b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: U5.i$c */
    /* JADX INFO: compiled from: TextLayer.java */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10455a;

        static {
            int[] iArr = new int[DocumentData.a.values().length];
            f10455a = iArr;
            try {
                iArr[DocumentData.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10455a[DocumentData.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10455a[DocumentData.a.CENTER.ordinal()] = 3;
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
        this.f10433D = new StringBuilder(2);
        this.f10434E = new RectF();
        this.f10435F = new Matrix();
        this.f10436G = new a(1);
        this.f10437H = new b(1);
        this.f10438I = new HashMap();
        this.f10439J = new LongSparseArray<>();
        this.f10441L = lottieDrawable;
        this.f10442M = layer2.m11826b();
        TextKeyframeAnimation textKeyframeAnimationMo10827m = layer2.m11843s().mo10827m();
        this.f10440K = textKeyframeAnimationMo10827m;
        textKeyframeAnimationMo10827m.m9613a(this);
        m11806i(textKeyframeAnimationMo10827m);
        AnimatableTextProperties animatableTextPropertiesM11844t = layer2.m11844t();
        if (animatableTextPropertiesM11844t != null && (animatableColorValue2 = animatableTextPropertiesM11844t.f9387a) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m = animatableColorValue2.mo10827m();
            this.f10443N = baseKeyframeAnimationMo10827m;
            baseKeyframeAnimationMo10827m.m9613a(this);
            m11806i(this.f10443N);
        }
        if (animatableTextPropertiesM11844t != null && (animatableColorValue = animatableTextPropertiesM11844t.f9388b) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m2 = animatableColorValue.mo10827m();
            this.f10445P = baseKeyframeAnimationMo10827m2;
            baseKeyframeAnimationMo10827m2.m9613a(this);
            m11806i(this.f10445P);
        }
        if (animatableTextPropertiesM11844t != null && (animatableFloatValue2 = animatableTextPropertiesM11844t.f9389c) != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m3 = animatableFloatValue2.mo10827m();
            this.f10447R = baseKeyframeAnimationMo10827m3;
            baseKeyframeAnimationMo10827m3.m9613a(this);
            m11806i(this.f10447R);
        }
        if (animatableTextPropertiesM11844t == null || (animatableFloatValue = animatableTextPropertiesM11844t.f9390d) == null) {
            return;
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m4 = animatableFloatValue.mo10827m();
        this.f10449T = baseKeyframeAnimationMo10827m4;
        baseKeyframeAnimationMo10827m4.m9613a(this);
        m11806i(this.f10449T);
    }

    /* JADX INFO: renamed from: O */
    public final void m11850O(DocumentData.a aVar, Canvas canvas, float f10) {
        int i10 = c.f10455a[aVar.ordinal()];
        if (i10 == 2) {
            canvas.translate(-f10, 0.0f);
        } else {
            if (i10 != 3) {
                return;
            }
            canvas.translate((-f10) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m11851P(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m11864c0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f10439J.containsKey(j10)) {
            return this.f10439J.get(j10);
        }
        this.f10433D.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f10433D.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f10433D.toString();
        this.f10439J.put(j10, string);
        return string;
    }

    /* JADX INFO: renamed from: Q */
    public final void m11852Q(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: R */
    public final void m11853R(FontCharacter fontCharacter, Matrix matrix, float f10, DocumentData documentData, Canvas canvas) {
        List<ContentGroup> listM11860Y = m11860Y(fontCharacter);
        for (int i10 = 0; i10 < listM11860Y.size(); i10++) {
            Path path = listM11860Y.get(i10).getPath();
            path.computeBounds(this.f10434E, false);
            this.f10435F.set(matrix);
            this.f10435F.preTranslate(0.0f, (-documentData.f8861g) * Utils2.m13865e());
            this.f10435F.preScale(f10, f10);
            path.transform(this.f10435F);
            if (documentData.f8865k) {
                m11856U(path, this.f10436G, canvas);
                m11856U(path, this.f10437H, canvas);
            } else {
                m11856U(path, this.f10437H, canvas);
                m11856U(path, this.f10436G, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m11854S(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f8865k) {
            m11852Q(str, this.f10436G, canvas);
            m11852Q(str, this.f10437H, canvas);
        } else {
            m11852Q(str, this.f10437H, canvas);
            m11852Q(str, this.f10436G, canvas);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m11855T(String str, DocumentData documentData, Canvas canvas, float f10) {
        int length = 0;
        while (length < str.length()) {
            String strM11851P = m11851P(str, length);
            length += strM11851P.length();
            m11854S(strM11851P, documentData, canvas);
            canvas.translate(this.f10436G.measureText(strM11851P) + f10, 0.0f);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m11856U(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: V */
    public final void m11857V(String str, DocumentData documentData, Matrix matrix, Font font, Canvas canvas, float f10, float f11) {
        float fFloatValue;
        for (int i10 = 0; i10 < str.length(); i10++) {
            FontCharacter fontCharacter = this.f10442M.m24620c().get(FontCharacter.m10347c(str.charAt(i10), font.m10343a(), font.m10345c()));
            if (fontCharacter != null) {
                m11853R(fontCharacter, matrix, f11, documentData, canvas);
                float fM10349b = ((float) fontCharacter.m10349b()) * f11 * Utils2.m13865e() * f10;
                float f12 = documentData.f8859e / 10.0f;
                BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f10450U;
                if (baseKeyframeAnimation != null) {
                    fFloatValue = baseKeyframeAnimation.mo9620h().floatValue();
                } else {
                    BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f10449T;
                    if (baseKeyframeAnimation2 != null) {
                        fFloatValue = baseKeyframeAnimation2.mo9620h().floatValue();
                    }
                    canvas.translate(fM10349b + (f12 * f10), 0.0f);
                }
                f12 += fFloatValue;
                canvas.translate(fM10349b + (f12 * f10), 0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m11858W(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f10451V;
        float fFloatValue = (baseKeyframeAnimation != null ? baseKeyframeAnimation.mo9620h().floatValue() : documentData.f8857c) / 100.0f;
        float fM13867g = Utils2.m13867g(matrix);
        String str = documentData.f8855a;
        float fM13865e = documentData.f8860f * Utils2.m13865e();
        List<String> listM11862a0 = m11862a0(str);
        int size = listM11862a0.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = listM11862a0.get(i10);
            float fM11861Z = m11861Z(str2, font, fFloatValue, fM13867g);
            canvas.save();
            m11850O(documentData.f8858d, canvas, fM11861Z);
            canvas.translate(0.0f, (i10 * fM13865e) - (((size - 1) * fM13865e) / 2.0f));
            m11857V(str2, documentData, matrix, font, canvas, fM13867g, fFloatValue);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[LOOP:0: B:17:0x0082->B:18:0x0084, LOOP_END] */
    /* JADX INFO: renamed from: X */
    public final void m11859X(DocumentData documentData, Font font, Canvas canvas) {
        float fFloatValue;
        float fM13865e;
        List<String> listM11862a0;
        int size;
        int i10;
        Typeface typefaceM11863b0 = m11863b0(font);
        if (typefaceM11863b0 == null) {
            return;
        }
        String str = documentData.f8855a;
        this.f10441L.m24516W();
        this.f10436G.setTypeface(typefaceM11863b0);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f10451V;
        float fFloatValue2 = baseKeyframeAnimation != null ? baseKeyframeAnimation.mo9620h().floatValue() : documentData.f8857c;
        this.f10436G.setTextSize(Utils2.m13865e() * fFloatValue2);
        this.f10437H.setTypeface(this.f10436G.getTypeface());
        this.f10437H.setTextSize(this.f10436G.getTextSize());
        float fM13865e2 = documentData.f8860f * Utils2.m13865e();
        float f10 = documentData.f8859e / 10.0f;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f10450U;
        if (baseKeyframeAnimation2 == null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f10449T;
            if (baseKeyframeAnimation3 != null) {
                fFloatValue = baseKeyframeAnimation3.mo9620h().floatValue();
            }
            fM13865e = ((f10 * Utils2.m13865e()) * fFloatValue2) / 100.0f;
            listM11862a0 = m11862a0(str);
            size = listM11862a0.size();
            for (i10 = 0; i10 < size; i10++) {
                String str2 = listM11862a0.get(i10);
                float fMeasureText = this.f10437H.measureText(str2) + ((str2.length() - 1) * fM13865e);
                canvas.save();
                m11850O(documentData.f8858d, canvas, fMeasureText);
                canvas.translate(0.0f, (i10 * fM13865e2) - (((size - 1) * fM13865e2) / 2.0f));
                m11855T(str2, documentData, canvas, fM13865e);
                canvas.restore();
            }
        }
        fFloatValue = baseKeyframeAnimation2.mo9620h().floatValue();
        f10 += fFloatValue;
        fM13865e = ((f10 * Utils2.m13865e()) * fFloatValue2) / 100.0f;
        listM11862a0 = m11862a0(str);
        size = listM11862a0.size();
        while (i10 < size) {
            String str3 = listM11862a0.get(i10);
            float fMeasureText2 = this.f10437H.measureText(str3) + ((str3.length() - 1) * fM13865e);
            canvas.save();
            m11850O(documentData.f8858d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i10 * fM13865e2) - (((size - 1) * fM13865e2) / 2.0f));
            m11855T(str3, documentData, canvas, fM13865e);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final List<ContentGroup> m11860Y(FontCharacter fontCharacter) {
        if (this.f10438I.containsKey(fontCharacter)) {
            return this.f10438I.get(fontCharacter);
        }
        List<ShapeGroup> listM10348a = fontCharacter.m10348a();
        int size = listM10348a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ContentGroup(this.f10441L, this, listM10348a.get(i10)));
        }
        this.f10438I.put(fontCharacter, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: Z */
    public final float m11861Z(String str, Font font, float f10, float f11) {
        float fM10349b = 0.0f;
        for (int i10 = 0; i10 < str.length(); i10++) {
            FontCharacter fontCharacter = this.f10442M.m24620c().get(FontCharacter.m10347c(str.charAt(i10), font.m10343a(), font.m10345c()));
            if (fontCharacter != null) {
                fM10349b = (float) (((double) fM10349b) + (fontCharacter.m10349b() * ((double) f10) * ((double) Utils2.m13865e()) * ((double) f11)));
            }
        }
        return fM10349b;
    }

    /* JADX INFO: renamed from: a0 */
    public final List<String> m11862a0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    /* JADX INFO: renamed from: b0 */
    public final Typeface m11863b0(Font font) {
        Typeface typefaceMo9620h;
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation = this.f10452W;
        if (baseKeyframeAnimation != null && (typefaceMo9620h = baseKeyframeAnimation.mo9620h()) != null) {
            return typefaceMo9620h;
        }
        Typeface typefaceM24518X = this.f10441L.m24518X(font.m10343a(), font.m10345c());
        return typefaceM24518X != null ? typefaceM24518X : font.m10346d();
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m11864c0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        rectF.set(0.0f, 0.0f, this.f10442M.m24619b().width(), this.f10442M.m24619b().height());
    }

    @Override // p206U5.BaseLayer, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25714a) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f10444O;
            if (baseKeyframeAnimation != null) {
                m11798G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f10444O = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10444O = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            m11806i(this.f10444O);
            return;
        }
        if (t10 == LottieProperty.f25715b) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f10446Q;
            if (baseKeyframeAnimation2 != null) {
                m11798G(baseKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f10446Q = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10446Q = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m9613a(this);
            m11806i(this.f10446Q);
            return;
        }
        if (t10 == LottieProperty.f25732s) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f10448S;
            if (baseKeyframeAnimation3 != null) {
                m11798G(baseKeyframeAnimation3);
            }
            if (lottieValueCallback == null) {
                this.f10448S = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10448S = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m9613a(this);
            m11806i(this.f10448S);
            return;
        }
        if (t10 == LottieProperty.f25733t) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation4 = this.f10450U;
            if (baseKeyframeAnimation4 != null) {
                m11798G(baseKeyframeAnimation4);
            }
            if (lottieValueCallback == null) {
                this.f10450U = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10450U = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m9613a(this);
            m11806i(this.f10450U);
            return;
        }
        if (t10 == LottieProperty.f25704F) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.f10451V;
            if (baseKeyframeAnimation5 != null) {
                m11798G(baseKeyframeAnimation5);
            }
            if (lottieValueCallback == null) {
                this.f10451V = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10451V = valueCallbackKeyframeAnimation5;
            valueCallbackKeyframeAnimation5.m9613a(this);
            m11806i(this.f10451V);
            return;
        }
        if (t10 != LottieProperty.f25711M) {
            if (t10 == LottieProperty.f25713O) {
                this.f10440K.m9667q(lottieValueCallback);
                return;
            }
            return;
        }
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation6 = this.f10452W;
        if (baseKeyframeAnimation6 != null) {
            m11798G(baseKeyframeAnimation6);
        }
        if (lottieValueCallback == null) {
            this.f10452W = null;
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
        this.f10452W = valueCallbackKeyframeAnimation6;
        valueCallbackKeyframeAnimation6.m9613a(this);
        m11806i(this.f10452W);
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(Canvas canvas, Matrix matrix, int i10) {
        canvas.save();
        if (!this.f10441L.m24519X0()) {
            canvas.concat(matrix);
        }
        DocumentData documentDataMo9620h = this.f10440K.mo9620h();
        Font font = this.f10442M.m24624g().get(documentDataMo9620h.f8856b);
        if (font == null) {
            canvas.restore();
            return;
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f10444O;
        if (baseKeyframeAnimation != null) {
            this.f10436G.setColor(baseKeyframeAnimation.mo9620h().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f10443N;
            if (baseKeyframeAnimation2 != null) {
                this.f10436G.setColor(baseKeyframeAnimation2.mo9620h().intValue());
            } else {
                this.f10436G.setColor(documentDataMo9620h.f8862h);
            }
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation3 = this.f10446Q;
        if (baseKeyframeAnimation3 != null) {
            this.f10437H.setColor(baseKeyframeAnimation3.mo9620h().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation4 = this.f10445P;
            if (baseKeyframeAnimation4 != null) {
                this.f10437H.setColor(baseKeyframeAnimation4.mo9620h().intValue());
            } else {
                this.f10437H.setColor(documentDataMo9620h.f8863i);
            }
        }
        int iIntValue = ((this.f10383x.m9676h() == null ? 100 : this.f10383x.m9676h().mo9620h().intValue()) * 255) / 100;
        this.f10436G.setAlpha(iIntValue);
        this.f10437H.setAlpha(iIntValue);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.f10448S;
        if (baseKeyframeAnimation5 != null) {
            this.f10437H.setStrokeWidth(baseKeyframeAnimation5.mo9620h().floatValue());
        } else {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.f10447R;
            if (baseKeyframeAnimation6 != null) {
                this.f10437H.setStrokeWidth(baseKeyframeAnimation6.mo9620h().floatValue());
            } else {
                this.f10437H.setStrokeWidth(documentDataMo9620h.f8864j * Utils2.m13865e() * Utils2.m13867g(matrix));
            }
        }
        if (this.f10441L.m24519X0()) {
            m11858W(documentDataMo9620h, matrix, font, canvas);
        } else {
            m11859X(documentDataMo9620h, font, canvas);
        }
        canvas.restore();
    }
}
