package p167S4;

import android.graphics.Color;
import android.graphics.Rect;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTextFrame;
import p131O4.AnimatableTextProperties;
import p131O4.AnimatableTransform;
import p140P4.BlurEffect;
import p140P4.ContentModel;
import p149Q4.Layer2;
import p176T4.JsonReader;
import p185U4.Utils2;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.v, reason: use source file name */
/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class LayerParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5322a = JsonReader.a.m6366a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5323b = JsonReader.a.m6366a(DateTokenConverter.CONVERTER_KEY, "a");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f5324c = JsonReader.a.m6366a("ty", "nm");

    /* JADX INFO: renamed from: S4.v$a */
    /* JADX INFO: compiled from: LayerParser.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5325a;

        static {
            int[] iArr = new int[Layer2.b.values().length];
            f5325a = iArr;
            try {
                iArr[Layer2.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5325a[Layer2.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Layer2 m6122a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList;
        float f9;
        Layer2.b bVar = Layer2.b.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.mo6360l();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer2.b bVar2 = bVar;
        Layer2.a aVar = null;
        String strMo6363q = null;
        AnimatableTransform animatableTransformM6069g = null;
        AnimatableTextFrame animatableTextFrameM6073d = null;
        AnimatableTextProperties animatableTextPropertiesM6061a = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        BlurEffect blurEffectM6082b = null;
        DropShadowEffect dropShadowEffectM6093b = null;
        long jMo6356e0 = 0;
        int iMo6356e0 = 0;
        int iMo6356e1 = 0;
        int color = 0;
        int iMo6356e2 = 0;
        int iMo6356e3 = 0;
        boolean zMo6364u = false;
        float fMo6352O = 1.0f;
        long jMo6356e1 = -1;
        float fMo6352O2 = 0.0f;
        float fMo6352O3 = 0.0f;
        float fM12645f = 0.0f;
        String strMo6363q2 = "UNSET";
        String strMo6363q3 = null;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5322a)) {
                case 0:
                    strMo6363q2 = jsonReader.mo6363q();
                    break;
                case 1:
                    jMo6356e0 = jsonReader.mo6356e0();
                    break;
                case 2:
                    strMo6363q = jsonReader.mo6363q();
                    break;
                case 3:
                    int iMo6356e4 = jsonReader.mo6356e0();
                    aVar = Layer2.a.UNKNOWN;
                    if (iMo6356e4 < aVar.ordinal()) {
                        aVar = Layer2.a.values()[iMo6356e4];
                    }
                    break;
                case 4:
                    jMo6356e1 = jsonReader.mo6356e0();
                    break;
                case 5:
                    iMo6356e0 = (int) (jsonReader.mo6356e0() * Utils2.m6574e());
                    break;
                case 6:
                    iMo6356e1 = (int) (jsonReader.mo6356e0() * Utils2.m6574e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo6363q());
                    break;
                case 8:
                    animatableTransformM6069g = AnimatableTransformParser.m6069g(jsonReader, lottieComposition);
                    break;
                case 9:
                    int iMo6356e5 = jsonReader.mo6356e0();
                    if (iMo6356e5 < Layer2.b.values().length) {
                        bVar2 = Layer2.b.values()[iMo6356e5];
                        int i9 = a.f5325a[bVar2.ordinal()];
                        if (i9 == 1) {
                            lottieComposition.m12640a("Unsupported matte type: Luma");
                        } else if (i9 == 2) {
                            lottieComposition.m12640a("Unsupported matte type: Luma Inverted");
                        }
                        lottieComposition.m12657r(1);
                    } else {
                        lottieComposition.m12640a("Unsupported matte type: " + iMo6356e5);
                    }
                    break;
                case 10:
                    jsonReader.mo6358i();
                    while (jsonReader.mo6362o()) {
                        arrayList2.add(MaskParser.m6130a(jsonReader, lottieComposition));
                    }
                    lottieComposition.m12657r(arrayList2.size());
                    jsonReader.mo6361m();
                    break;
                case 11:
                    jsonReader.mo6358i();
                    while (jsonReader.mo6362o()) {
                        ContentModel contentModelM6085a = ContentModelParser.m6085a(jsonReader, lottieComposition);
                        if (contentModelM6085a != null) {
                            arrayList3.add(contentModelM6085a);
                        }
                    }
                    jsonReader.mo6361m();
                    break;
                case 12:
                    jsonReader.mo6360l();
                    while (jsonReader.mo6362o()) {
                        int iMo6353S = jsonReader.mo6353S(f5323b);
                        if (iMo6353S == 0) {
                            animatableTextFrameM6073d = AnimatableValueParser.m6073d(jsonReader, lottieComposition);
                        } else if (iMo6353S != 1) {
                            jsonReader.mo6354T();
                            jsonReader.mo6365w();
                        } else {
                            jsonReader.mo6358i();
                            if (jsonReader.mo6362o()) {
                                animatableTextPropertiesM6061a = AnimatableTextPropertiesParser.m6061a(jsonReader, lottieComposition);
                            }
                            while (jsonReader.mo6362o()) {
                                jsonReader.mo6365w();
                            }
                            jsonReader.mo6361m();
                        }
                    }
                    jsonReader.mo6359j();
                    break;
                case 13:
                    jsonReader.mo6358i();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.mo6362o()) {
                        jsonReader.mo6360l();
                        while (jsonReader.mo6362o()) {
                            int iMo6353S2 = jsonReader.mo6353S(f5324c);
                            if (iMo6353S2 == 0) {
                                int iMo6356e6 = jsonReader.mo6356e0();
                                if (iMo6356e6 == 29) {
                                    blurEffectM6082b = BlurEffectParser.m6082b(jsonReader, lottieComposition);
                                } else if (iMo6356e6 == 25) {
                                    dropShadowEffectM6093b = new DropShadowEffectParser().m6093b(jsonReader, lottieComposition);
                                }
                            } else if (iMo6353S2 != 1) {
                                jsonReader.mo6354T();
                                jsonReader.mo6365w();
                            } else {
                                arrayList4.add(jsonReader.mo6363q());
                            }
                        }
                        jsonReader.mo6359j();
                    }
                    jsonReader.mo6361m();
                    lottieComposition.m12640a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fMo6352O = (float) jsonReader.mo6352O();
                    break;
                case 15:
                    fMo6352O3 = (float) jsonReader.mo6352O();
                    break;
                case 16:
                    iMo6356e2 = (int) (jsonReader.mo6356e0() * Utils2.m6574e());
                    break;
                case 17:
                    iMo6356e3 = (int) (jsonReader.mo6356e0() * Utils2.m6574e());
                    break;
                case 18:
                    fMo6352O2 = (float) jsonReader.mo6352O();
                    break;
                case 19:
                    fM12645f = (float) jsonReader.mo6352O();
                    break;
                case 20:
                    animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                    break;
                case 21:
                    strMo6363q3 = jsonReader.mo6363q();
                    break;
                case 22:
                    zMo6364u = jsonReader.mo6364u();
                    break;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    break;
            }
        }
        jsonReader.mo6359j();
        ArrayList arrayList5 = new ArrayList();
        if (fMo6352O2 > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fMo6352O2)));
            f9 = 0.0f;
        } else {
            arrayList = arrayList5;
            f9 = 0.0f;
        }
        if (fM12645f <= f9) {
            fM12645f = lottieComposition.m12645f();
        }
        arrayList.add(new Keyframe(lottieComposition, fValueOf, fValueOf, null, fMo6352O2, Float.valueOf(fM12645f)));
        arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, fM12645f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo6363q2.endsWith(".ai") || "ai".equals(strMo6363q3)) {
            lottieComposition.m12640a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer2(arrayList3, lottieComposition, strMo6363q2, jMo6356e0, aVar, jMo6356e1, strMo6363q, arrayList2, animatableTransformM6069g, iMo6356e0, iMo6356e1, color, fMo6352O, fMo6352O3, iMo6356e2, iMo6356e3, animatableTextFrameM6073d, animatableTextPropertiesM6061a, arrayList, bVar2, animatableFloatValueM6075f, zMo6364u, blurEffectM6082b, dropShadowEffectM6093b);
    }

    /* JADX INFO: renamed from: b */
    public static Layer2 m6123b(LottieComposition lottieComposition) {
        Rect rectM12641b = lottieComposition.m12641b();
        return new Layer2(Collections.emptyList(), lottieComposition, "__container", -1L, Layer2.a.PRE_COMP, -1L, null, Collections.emptyList(), new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rectM12641b.width(), rectM12641b.height(), null, null, Collections.emptyList(), Layer2.b.NONE, null, false, null, null);
    }
}
