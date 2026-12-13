package p226W5;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.lang.ref.WeakReference;
import p236X5.JsonReader;
import p246Y5.MiscUtils;
import p246Y5.Utils2;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.t, reason: use source file name */
/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyframeParser {

    /* JADX INFO: renamed from: b */
    public static SparseArrayCompat<WeakReference<Interpolator>> f11799b;

    /* JADX INFO: renamed from: a */
    public static final Interpolator f11798a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    public static JsonReader.a f11800c = JsonReader.a.m13549a("t", "s", "e", "o", IntegerTokenConverter.CONVERTER_KEY, "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    public static JsonReader.a f11801d = JsonReader.a.m13549a("x", "y");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static WeakReference<Interpolator> m13104a(int i10) {
        WeakReference<Interpolator> weakReference;
        synchronized (KeyframeParser.class) {
            weakReference = m13110g().get(i10);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m13105b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = MiscUtils.m13851b(pointF.x, -1.0f, 1.0f);
        pointF.y = MiscUtils.m13851b(pointF.y, -100.0f, 100.0f);
        pointF2.x = MiscUtils.m13851b(pointF2.x, -1.0f, 1.0f);
        float fM13851b = MiscUtils.m13851b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM13851b;
        int iM13869i = Utils2.m13869i(pointF.x, pointF.y, pointF2.x, fM13851b);
        WeakReference<Interpolator> weakReferenceM13104a = m13104a(iM13869i);
        Interpolator interpolator = weakReferenceM13104a != null ? weakReferenceM13104a.get() : null;
        if (weakReferenceM13104a == null || interpolator == null) {
            try {
                interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e10) {
                interpolatorCreate = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorCreate;
            try {
                m13111h(iM13869i, new WeakReference(interpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    /* JADX INFO: renamed from: c */
    public static <T> Keyframe<T> m13106c(JsonReader jsonReader, LottieComposition lottieComposition, float f10, ValueParser<T> valueParser, boolean z9, boolean z10) {
        if (z9 && z10) {
            return m13108e(lottieComposition, jsonReader, f10, valueParser);
        }
        return z9 ? m13107d(lottieComposition, jsonReader, f10, valueParser) : m13109f(jsonReader, f10, valueParser);
    }

    /* JADX INFO: renamed from: d */
    public static <T> Keyframe<T> m13107d(LottieComposition lottieComposition, JsonReader jsonReader, float f10, ValueParser<T> valueParser) {
        Interpolator interpolatorM13105b;
        T t10;
        jsonReader.mo13543m();
        PointF pointFM13101e = null;
        T tMo13037a = null;
        T tMo13037a2 = null;
        PointF pointFM13101e2 = null;
        PointF pointFM13101e3 = null;
        float fMo13535O = 0.0f;
        boolean z9 = false;
        PointF pointFM13101e4 = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11800c)) {
                case 0:
                    fMo13535O = (float) jsonReader.mo13535O();
                    break;
                case 1:
                    tMo13037a2 = valueParser.mo13037a(jsonReader, f10);
                    break;
                case 2:
                    tMo13037a = valueParser.mo13037a(jsonReader, f10);
                    break;
                case 3:
                    pointFM13101e = JsonUtils.m13101e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM13101e4 = JsonUtils.m13101e(jsonReader, 1.0f);
                    break;
                case 5:
                    z9 = jsonReader.mo13539e0() == 1;
                    break;
                case 6:
                    pointFM13101e2 = JsonUtils.m13101e(jsonReader, f10);
                    break;
                case 7:
                    pointFM13101e3 = JsonUtils.m13101e(jsonReader, f10);
                    break;
                default:
                    jsonReader.mo13548x();
                    break;
            }
        }
        jsonReader.mo13541k();
        if (z9) {
            interpolatorM13105b = f11798a;
            t10 = tMo13037a2;
        } else {
            interpolatorM13105b = (pointFM13101e == null || pointFM13101e4 == null) ? f11798a : m13105b(pointFM13101e, pointFM13101e4);
            t10 = tMo13037a;
        }
        Keyframe<T> keyframe = new Keyframe<>(lottieComposition, tMo13037a2, t10, interpolatorM13105b, fMo13535O, null);
        keyframe.f12721o = pointFM13101e2;
        keyframe.f12722p = pointFM13101e3;
        return keyframe;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX INFO: renamed from: e */
    public static <T> Keyframe<T> m13108e(LottieComposition lottieComposition, JsonReader jsonReader, float f10, ValueParser<T> valueParser) {
        Interpolator interpolatorM13105b;
        Interpolator interpolatorM13105b2;
        Interpolator interpolatorM13105b3;
        T t10;
        Keyframe<T> keyframe;
        PointF pointF;
        float f11;
        PointF pointF2;
        jsonReader.mo13543m();
        PointF pointFM13101e = null;
        boolean z9 = false;
        PointF pointFM13101e2 = null;
        PointF pointFM13101e3 = null;
        PointF pointF3 = null;
        T tMo13037a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fMo13535O = 0.0f;
        PointF pointFM13101e4 = null;
        T tMo13037a2 = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11800c)) {
                case 0:
                    pointF = pointFM13101e;
                    fMo13535O = (float) jsonReader.mo13535O();
                    pointFM13101e = pointF;
                    break;
                case 1:
                    pointF = pointFM13101e;
                    tMo13037a = valueParser.mo13037a(jsonReader, f10);
                    pointFM13101e = pointF;
                    break;
                case 2:
                    pointF = pointFM13101e;
                    tMo13037a2 = valueParser.mo13037a(jsonReader, f10);
                    pointFM13101e = pointF;
                    break;
                case 3:
                    pointF = pointFM13101e;
                    f11 = fMo13535O;
                    PointF pointF7 = pointFM13101e4;
                    if (jsonReader.mo13533K() == JsonReader.b.BEGIN_OBJECT) {
                        jsonReader.mo13543m();
                        float fMo13535O2 = 0.0f;
                        float fMo13535O3 = 0.0f;
                        float fMo13535O4 = 0.0f;
                        float fMo13535O5 = 0.0f;
                        while (jsonReader.mo13545p()) {
                            int iMo13536R = jsonReader.mo13536R(f11801d);
                            if (iMo13536R == 0) {
                                JsonReader.b bVarMo13533K = jsonReader.mo13533K();
                                JsonReader.b bVar = JsonReader.b.NUMBER;
                                if (bVarMo13533K == bVar) {
                                    fMo13535O4 = (float) jsonReader.mo13535O();
                                    fMo13535O2 = fMo13535O4;
                                } else {
                                    jsonReader.mo13540i();
                                    fMo13535O2 = (float) jsonReader.mo13535O();
                                    fMo13535O4 = jsonReader.mo13533K() == bVar ? (float) jsonReader.mo13535O() : fMo13535O2;
                                    jsonReader.mo13544n();
                                }
                            } else if (iMo13536R != 1) {
                                jsonReader.mo13548x();
                            } else {
                                JsonReader.b bVarMo13533K2 = jsonReader.mo13533K();
                                JsonReader.b bVar2 = JsonReader.b.NUMBER;
                                if (bVarMo13533K2 == bVar2) {
                                    fMo13535O5 = (float) jsonReader.mo13535O();
                                    fMo13535O3 = fMo13535O5;
                                } else {
                                    jsonReader.mo13540i();
                                    fMo13535O3 = (float) jsonReader.mo13535O();
                                    fMo13535O5 = jsonReader.mo13533K() == bVar2 ? (float) jsonReader.mo13535O() : fMo13535O3;
                                    jsonReader.mo13544n();
                                }
                            }
                        }
                        PointF pointF8 = new PointF(fMo13535O2, fMo13535O3);
                        PointF pointF9 = new PointF(fMo13535O4, fMo13535O5);
                        jsonReader.mo13541k();
                        pointF4 = pointF9;
                        pointF3 = pointF8;
                        pointFM13101e4 = pointF7;
                        fMo13535O = f11;
                    } else {
                        pointFM13101e2 = JsonUtils.m13101e(jsonReader, f10);
                        fMo13535O = f11;
                        pointFM13101e4 = pointF7;
                    }
                    pointFM13101e = pointF;
                    break;
                case 4:
                    if (jsonReader.mo13533K() == JsonReader.b.BEGIN_OBJECT) {
                        jsonReader.mo13543m();
                        float fMo13535O6 = 0.0f;
                        float f12 = 0.0f;
                        float fMo13535O7 = 0.0f;
                        float fMo13535O8 = 0.0f;
                        while (jsonReader.mo13545p()) {
                            pointFM13101e4 = pointFM13101e4;
                            int iMo13536R2 = jsonReader.mo13536R(f11801d);
                            if (iMo13536R2 != 0) {
                                pointF2 = pointFM13101e;
                                if (iMo13536R2 != 1) {
                                    jsonReader.mo13548x();
                                } else {
                                    JsonReader.b bVarMo13533K3 = jsonReader.mo13533K();
                                    JsonReader.b bVar3 = JsonReader.b.NUMBER;
                                    if (bVarMo13533K3 == bVar3) {
                                        fMo13535O8 = (float) jsonReader.mo13535O();
                                        fMo13535O = fMo13535O;
                                        f12 = fMo13535O8;
                                    } else {
                                        float f13 = fMo13535O;
                                        jsonReader.mo13540i();
                                        float fMo13535O9 = (float) jsonReader.mo13535O();
                                        float fMo13535O10 = jsonReader.mo13533K() == bVar3 ? (float) jsonReader.mo13535O() : fMo13535O9;
                                        jsonReader.mo13544n();
                                        fMo13535O = f13;
                                        pointFM13101e = pointF2;
                                        fMo13535O8 = fMo13535O10;
                                        f12 = fMo13535O9;
                                    }
                                }
                            } else {
                                pointF2 = pointFM13101e;
                                float f14 = fMo13535O;
                                JsonReader.b bVarMo13533K4 = jsonReader.mo13533K();
                                JsonReader.b bVar4 = JsonReader.b.NUMBER;
                                if (bVarMo13533K4 == bVar4) {
                                    fMo13535O7 = (float) jsonReader.mo13535O();
                                    fMo13535O = f14;
                                    fMo13535O6 = fMo13535O7;
                                } else {
                                    jsonReader.mo13540i();
                                    fMo13535O6 = (float) jsonReader.mo13535O();
                                    fMo13535O7 = jsonReader.mo13533K() == bVar4 ? (float) jsonReader.mo13535O() : fMo13535O6;
                                    jsonReader.mo13544n();
                                    fMo13535O = f14;
                                }
                            }
                            pointFM13101e = pointF2;
                        }
                        pointF = pointFM13101e;
                        f11 = fMo13535O;
                        PointF pointF10 = new PointF(fMo13535O6, f12);
                        PointF pointF11 = new PointF(fMo13535O7, fMo13535O8);
                        jsonReader.mo13541k();
                        pointF6 = pointF11;
                        pointF5 = pointF10;
                        fMo13535O = f11;
                    } else {
                        pointF = pointFM13101e;
                        pointFM13101e3 = JsonUtils.m13101e(jsonReader, f10);
                    }
                    pointFM13101e = pointF;
                    break;
                case 5:
                    z9 = jsonReader.mo13539e0() == 1;
                    break;
                case 6:
                    pointFM13101e4 = JsonUtils.m13101e(jsonReader, f10);
                    break;
                case 7:
                    pointFM13101e = JsonUtils.m13101e(jsonReader, f10);
                    break;
                default:
                    jsonReader.mo13548x();
                    break;
            }
        }
        PointF pointF12 = pointFM13101e;
        float f15 = fMo13535O;
        PointF pointF13 = pointFM13101e4;
        jsonReader.mo13541k();
        if (z9) {
            interpolatorM13105b = f11798a;
            t10 = tMo13037a;
        } else {
            if (pointFM13101e2 == null || pointFM13101e3 == null) {
                if (pointF3 == null || pointF4 == null || pointF5 == null || pointF6 == null) {
                    interpolatorM13105b = f11798a;
                } else {
                    interpolatorM13105b2 = m13105b(pointF3, pointF5);
                    interpolatorM13105b3 = m13105b(pointF4, pointF6);
                    t10 = tMo13037a2;
                    interpolatorM13105b = null;
                }
                if (interpolatorM13105b2 != null || interpolatorM13105b3 == null) {
                    keyframe = new Keyframe<>(lottieComposition, tMo13037a, t10, interpolatorM13105b, f15, null);
                } else {
                    keyframe = new Keyframe<>(lottieComposition, tMo13037a, t10, interpolatorM13105b2, interpolatorM13105b3, f15, null);
                }
                keyframe.f12721o = pointF13;
                keyframe.f12722p = pointF12;
                return keyframe;
            }
            interpolatorM13105b = m13105b(pointFM13101e2, pointFM13101e3);
            t10 = tMo13037a2;
        }
        interpolatorM13105b2 = null;
        interpolatorM13105b3 = null;
        if (interpolatorM13105b2 != null) {
            keyframe = new Keyframe<>(lottieComposition, tMo13037a, t10, interpolatorM13105b, f15, null);
        } else {
            keyframe = new Keyframe<>(lottieComposition, tMo13037a, t10, interpolatorM13105b, f15, null);
        }
        keyframe.f12721o = pointF13;
        keyframe.f12722p = pointF12;
        return keyframe;
    }

    /* JADX INFO: renamed from: f */
    public static <T> Keyframe<T> m13109f(JsonReader jsonReader, float f10, ValueParser<T> valueParser) {
        return new Keyframe<>(valueParser.mo13037a(jsonReader, f10));
    }

    /* JADX INFO: renamed from: g */
    public static SparseArrayCompat<WeakReference<Interpolator>> m13110g() {
        if (f11799b == null) {
            f11799b = new SparseArrayCompat<>();
        }
        return f11799b;
    }

    /* JADX INFO: renamed from: h */
    public static void m13111h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (KeyframeParser.class) {
            f11799b.put(i10, weakReference);
        }
    }
}
