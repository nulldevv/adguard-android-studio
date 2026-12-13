package p167S4;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.lang.ref.WeakReference;
import p176T4.JsonReader;
import p185U4.MiscUtils;
import p185U4.Utils2;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.t, reason: use source file name */
/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyframeParser {

    /* JADX INFO: renamed from: b */
    public static SparseArrayCompat<WeakReference<Interpolator>> f5318b;

    /* JADX INFO: renamed from: a */
    public static final Interpolator f5317a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    public static JsonReader.a f5319c = JsonReader.a.m6366a("t", "s", "e", "o", IntegerTokenConverter.CONVERTER_KEY, "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    public static JsonReader.a f5320d = JsonReader.a.m6366a("x", "y");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static WeakReference<Interpolator> m6112a(int i9) {
        WeakReference<Interpolator> weakReference;
        synchronized (KeyframeParser.class) {
            weakReference = m6118g().get(i9);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m6113b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = MiscUtils.m6560b(pointF.x, -1.0f, 1.0f);
        pointF.y = MiscUtils.m6560b(pointF.y, -100.0f, 100.0f);
        pointF2.x = MiscUtils.m6560b(pointF2.x, -1.0f, 1.0f);
        float fM6560b = MiscUtils.m6560b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM6560b;
        int iM6578i = Utils2.m6578i(pointF.x, pointF.y, pointF2.x, fM6560b);
        WeakReference<Interpolator> weakReferenceM6112a = m6112a(iM6578i);
        Interpolator interpolator = weakReferenceM6112a != null ? weakReferenceM6112a.get() : null;
        if (weakReferenceM6112a == null || interpolator == null) {
            try {
                interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e9) {
                interpolatorCreate = "The Path cannot loop back on itself.".equals(e9.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorCreate;
            try {
                m6119h(iM6578i, new WeakReference(interpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    /* JADX INFO: renamed from: c */
    public static <T> Keyframe<T> m6114c(JsonReader jsonReader, LottieComposition lottieComposition, float f9, ValueParser<T> valueParser, boolean z9, boolean z10) {
        if (z9 && z10) {
            return m6116e(lottieComposition, jsonReader, f9, valueParser);
        }
        return z9 ? m6115d(lottieComposition, jsonReader, f9, valueParser) : m6117f(jsonReader, f9, valueParser);
    }

    /* JADX INFO: renamed from: d */
    public static <T> Keyframe<T> m6115d(LottieComposition lottieComposition, JsonReader jsonReader, float f9, ValueParser<T> valueParser) {
        Interpolator interpolatorM6113b;
        T t9;
        jsonReader.mo6360l();
        PointF pointFM6109e = null;
        T tMo6045a = null;
        T tMo6045a2 = null;
        PointF pointFM6109e2 = null;
        PointF pointFM6109e3 = null;
        float fMo6352O = 0.0f;
        boolean z9 = false;
        PointF pointFM6109e4 = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5319c)) {
                case 0:
                    fMo6352O = (float) jsonReader.mo6352O();
                    break;
                case 1:
                    tMo6045a2 = valueParser.mo6045a(jsonReader, f9);
                    break;
                case 2:
                    tMo6045a = valueParser.mo6045a(jsonReader, f9);
                    break;
                case 3:
                    pointFM6109e = JsonUtils.m6109e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM6109e4 = JsonUtils.m6109e(jsonReader, 1.0f);
                    break;
                case 5:
                    z9 = jsonReader.mo6356e0() == 1;
                    break;
                case 6:
                    pointFM6109e2 = JsonUtils.m6109e(jsonReader, f9);
                    break;
                case 7:
                    pointFM6109e3 = JsonUtils.m6109e(jsonReader, f9);
                    break;
                default:
                    jsonReader.mo6365w();
                    break;
            }
        }
        jsonReader.mo6359j();
        if (z9) {
            interpolatorM6113b = f5317a;
            t9 = tMo6045a2;
        } else {
            interpolatorM6113b = (pointFM6109e == null || pointFM6109e4 == null) ? f5317a : m6113b(pointFM6109e, pointFM6109e4);
            t9 = tMo6045a;
        }
        Keyframe<T> keyframe = new Keyframe<>(lottieComposition, tMo6045a2, t9, interpolatorM6113b, fMo6352O, null);
        keyframe.f5934o = pointFM6109e2;
        keyframe.f5935p = pointFM6109e3;
        return keyframe;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX INFO: renamed from: e */
    public static <T> Keyframe<T> m6116e(LottieComposition lottieComposition, JsonReader jsonReader, float f9, ValueParser<T> valueParser) {
        Interpolator interpolatorM6113b;
        Interpolator interpolatorM6113b2;
        Interpolator interpolatorM6113b3;
        T t9;
        Keyframe<T> keyframe;
        PointF pointF;
        float f10;
        PointF pointF2;
        jsonReader.mo6360l();
        PointF pointFM6109e = null;
        boolean z9 = false;
        PointF pointFM6109e2 = null;
        PointF pointFM6109e3 = null;
        PointF pointF3 = null;
        T tMo6045a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fMo6352O = 0.0f;
        PointF pointFM6109e4 = null;
        T tMo6045a2 = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5319c)) {
                case 0:
                    pointF = pointFM6109e;
                    fMo6352O = (float) jsonReader.mo6352O();
                    pointFM6109e = pointF;
                    break;
                case 1:
                    pointF = pointFM6109e;
                    tMo6045a = valueParser.mo6045a(jsonReader, f9);
                    pointFM6109e = pointF;
                    break;
                case 2:
                    pointF = pointFM6109e;
                    tMo6045a2 = valueParser.mo6045a(jsonReader, f9);
                    pointFM6109e = pointF;
                    break;
                case 3:
                    pointF = pointFM6109e;
                    f10 = fMo6352O;
                    PointF pointF7 = pointFM6109e4;
                    if (jsonReader.mo6350J() == JsonReader.b.BEGIN_OBJECT) {
                        jsonReader.mo6360l();
                        float fMo6352O2 = 0.0f;
                        float fMo6352O3 = 0.0f;
                        float fMo6352O4 = 0.0f;
                        float fMo6352O5 = 0.0f;
                        while (jsonReader.mo6362o()) {
                            int iMo6353S = jsonReader.mo6353S(f5320d);
                            if (iMo6353S == 0) {
                                JsonReader.b bVarMo6350J = jsonReader.mo6350J();
                                JsonReader.b bVar = JsonReader.b.NUMBER;
                                if (bVarMo6350J == bVar) {
                                    fMo6352O4 = (float) jsonReader.mo6352O();
                                    fMo6352O2 = fMo6352O4;
                                } else {
                                    jsonReader.mo6358i();
                                    fMo6352O2 = (float) jsonReader.mo6352O();
                                    fMo6352O4 = jsonReader.mo6350J() == bVar ? (float) jsonReader.mo6352O() : fMo6352O2;
                                    jsonReader.mo6361m();
                                }
                            } else if (iMo6353S != 1) {
                                jsonReader.mo6365w();
                            } else {
                                JsonReader.b bVarMo6350J2 = jsonReader.mo6350J();
                                JsonReader.b bVar2 = JsonReader.b.NUMBER;
                                if (bVarMo6350J2 == bVar2) {
                                    fMo6352O5 = (float) jsonReader.mo6352O();
                                    fMo6352O3 = fMo6352O5;
                                } else {
                                    jsonReader.mo6358i();
                                    fMo6352O3 = (float) jsonReader.mo6352O();
                                    fMo6352O5 = jsonReader.mo6350J() == bVar2 ? (float) jsonReader.mo6352O() : fMo6352O3;
                                    jsonReader.mo6361m();
                                }
                            }
                        }
                        PointF pointF8 = new PointF(fMo6352O2, fMo6352O3);
                        PointF pointF9 = new PointF(fMo6352O4, fMo6352O5);
                        jsonReader.mo6359j();
                        pointF4 = pointF9;
                        pointF3 = pointF8;
                        pointFM6109e4 = pointF7;
                        fMo6352O = f10;
                    } else {
                        pointFM6109e2 = JsonUtils.m6109e(jsonReader, f9);
                        fMo6352O = f10;
                        pointFM6109e4 = pointF7;
                    }
                    pointFM6109e = pointF;
                    break;
                case 4:
                    if (jsonReader.mo6350J() == JsonReader.b.BEGIN_OBJECT) {
                        jsonReader.mo6360l();
                        float fMo6352O6 = 0.0f;
                        float f11 = 0.0f;
                        float fMo6352O7 = 0.0f;
                        float fMo6352O8 = 0.0f;
                        while (jsonReader.mo6362o()) {
                            pointFM6109e4 = pointFM6109e4;
                            int iMo6353S2 = jsonReader.mo6353S(f5320d);
                            if (iMo6353S2 != 0) {
                                pointF2 = pointFM6109e;
                                if (iMo6353S2 != 1) {
                                    jsonReader.mo6365w();
                                } else {
                                    JsonReader.b bVarMo6350J3 = jsonReader.mo6350J();
                                    JsonReader.b bVar3 = JsonReader.b.NUMBER;
                                    if (bVarMo6350J3 == bVar3) {
                                        fMo6352O8 = (float) jsonReader.mo6352O();
                                        fMo6352O = fMo6352O;
                                        f11 = fMo6352O8;
                                    } else {
                                        float f12 = fMo6352O;
                                        jsonReader.mo6358i();
                                        float fMo6352O9 = (float) jsonReader.mo6352O();
                                        float fMo6352O10 = jsonReader.mo6350J() == bVar3 ? (float) jsonReader.mo6352O() : fMo6352O9;
                                        jsonReader.mo6361m();
                                        fMo6352O = f12;
                                        pointFM6109e = pointF2;
                                        fMo6352O8 = fMo6352O10;
                                        f11 = fMo6352O9;
                                    }
                                }
                            } else {
                                pointF2 = pointFM6109e;
                                float f13 = fMo6352O;
                                JsonReader.b bVarMo6350J4 = jsonReader.mo6350J();
                                JsonReader.b bVar4 = JsonReader.b.NUMBER;
                                if (bVarMo6350J4 == bVar4) {
                                    fMo6352O7 = (float) jsonReader.mo6352O();
                                    fMo6352O = f13;
                                    fMo6352O6 = fMo6352O7;
                                } else {
                                    jsonReader.mo6358i();
                                    fMo6352O6 = (float) jsonReader.mo6352O();
                                    fMo6352O7 = jsonReader.mo6350J() == bVar4 ? (float) jsonReader.mo6352O() : fMo6352O6;
                                    jsonReader.mo6361m();
                                    fMo6352O = f13;
                                }
                            }
                            pointFM6109e = pointF2;
                        }
                        pointF = pointFM6109e;
                        f10 = fMo6352O;
                        PointF pointF10 = new PointF(fMo6352O6, f11);
                        PointF pointF11 = new PointF(fMo6352O7, fMo6352O8);
                        jsonReader.mo6359j();
                        pointF6 = pointF11;
                        pointF5 = pointF10;
                        fMo6352O = f10;
                    } else {
                        pointF = pointFM6109e;
                        pointFM6109e3 = JsonUtils.m6109e(jsonReader, f9);
                    }
                    pointFM6109e = pointF;
                    break;
                case 5:
                    z9 = jsonReader.mo6356e0() == 1;
                    break;
                case 6:
                    pointFM6109e4 = JsonUtils.m6109e(jsonReader, f9);
                    break;
                case 7:
                    pointFM6109e = JsonUtils.m6109e(jsonReader, f9);
                    break;
                default:
                    jsonReader.mo6365w();
                    break;
            }
        }
        PointF pointF12 = pointFM6109e;
        float f14 = fMo6352O;
        PointF pointF13 = pointFM6109e4;
        jsonReader.mo6359j();
        if (z9) {
            interpolatorM6113b = f5317a;
            t9 = tMo6045a;
        } else {
            if (pointFM6109e2 == null || pointFM6109e3 == null) {
                if (pointF3 == null || pointF4 == null || pointF5 == null || pointF6 == null) {
                    interpolatorM6113b = f5317a;
                } else {
                    interpolatorM6113b2 = m6113b(pointF3, pointF5);
                    interpolatorM6113b3 = m6113b(pointF4, pointF6);
                    t9 = tMo6045a2;
                    interpolatorM6113b = null;
                }
                if (interpolatorM6113b2 != null || interpolatorM6113b3 == null) {
                    keyframe = new Keyframe<>(lottieComposition, tMo6045a, t9, interpolatorM6113b, f14, null);
                } else {
                    keyframe = new Keyframe<>(lottieComposition, tMo6045a, t9, interpolatorM6113b2, interpolatorM6113b3, f14, null);
                }
                keyframe.f5934o = pointF13;
                keyframe.f5935p = pointF12;
                return keyframe;
            }
            interpolatorM6113b = m6113b(pointFM6109e2, pointFM6109e3);
            t9 = tMo6045a2;
        }
        interpolatorM6113b2 = null;
        interpolatorM6113b3 = null;
        if (interpolatorM6113b2 != null) {
            keyframe = new Keyframe<>(lottieComposition, tMo6045a, t9, interpolatorM6113b, f14, null);
        } else {
            keyframe = new Keyframe<>(lottieComposition, tMo6045a, t9, interpolatorM6113b, f14, null);
        }
        keyframe.f5934o = pointF13;
        keyframe.f5935p = pointF12;
        return keyframe;
    }

    /* JADX INFO: renamed from: f */
    public static <T> Keyframe<T> m6117f(JsonReader jsonReader, float f9, ValueParser<T> valueParser) {
        return new Keyframe<>(valueParser.mo6045a(jsonReader, f9));
    }

    /* JADX INFO: renamed from: g */
    public static SparseArrayCompat<WeakReference<Interpolator>> m6118g() {
        if (f5318b == null) {
            f5318b = new SparseArrayCompat<>();
        }
        return f5318b;
    }

    /* JADX INFO: renamed from: h */
    public static void m6119h(int i9, WeakReference<Interpolator> weakReference) {
        synchronized (KeyframeParser.class) {
            f5318b.put(i9, weakReference);
        }
    }
}
