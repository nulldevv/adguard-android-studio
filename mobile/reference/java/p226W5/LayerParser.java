package p226W5;

import android.graphics.Color;
import android.graphics.Rect;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.Collections;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableTextFrame;
import p186S5.AnimatableTextProperties;
import p186S5.AnimatableTransform;
import p196T5.BlurEffect;
import p196T5.ContentModel;
import p206U5.Layer2;
import p236X5.JsonReader;
import p246Y5.Utils2;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.v, reason: use source file name */
/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class LayerParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11803a = JsonReader.a.m13549a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11804b = JsonReader.a.m13549a(DateTokenConverter.CONVERTER_KEY, "a");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f11805c = JsonReader.a.m13549a("ty", "nm");

    /* JADX INFO: renamed from: W5.v$a */
    /* JADX INFO: compiled from: LayerParser.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11806a;

        static {
            int[] iArr = new int[Layer2.b.values().length];
            f11806a = iArr;
            try {
                iArr[Layer2.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11806a[Layer2.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Layer2 m13114a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList;
        float f10;
        Layer2.b bVar = Layer2.b.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.mo13543m();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer2.b bVar2 = bVar;
        Layer2.a aVar = null;
        String strMo13546s = null;
        AnimatableTransform animatableTransformM13061g = null;
        AnimatableTextFrame animatableTextFrameM13065d = null;
        AnimatableTextProperties animatableTextPropertiesM13053a = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        BlurEffect blurEffectM13074b = null;
        DropShadowEffect dropShadowEffectM13085b = null;
        long jMo13539e0 = 0;
        int iMo13539e0 = 0;
        int iMo13539e1 = 0;
        int color = 0;
        int iMo13539e2 = 0;
        int iMo13539e3 = 0;
        boolean zMo13547v = false;
        float fMo13535O = 1.0f;
        long jMo13539e1 = -1;
        float fMo13535O2 = 0.0f;
        float fMo13535O3 = 0.0f;
        float fM24623f = 0.0f;
        String strMo13546s2 = "UNSET";
        String strMo13546s3 = null;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11803a)) {
                case 0:
                    strMo13546s2 = jsonReader.mo13546s();
                    break;
                case 1:
                    jMo13539e0 = jsonReader.mo13539e0();
                    break;
                case 2:
                    strMo13546s = jsonReader.mo13546s();
                    break;
                case 3:
                    int iMo13539e4 = jsonReader.mo13539e0();
                    aVar = Layer2.a.UNKNOWN;
                    if (iMo13539e4 < aVar.ordinal()) {
                        aVar = Layer2.a.values()[iMo13539e4];
                    }
                    break;
                case 4:
                    jMo13539e1 = jsonReader.mo13539e0();
                    break;
                case 5:
                    iMo13539e0 = (int) (jsonReader.mo13539e0() * Utils2.m13865e());
                    break;
                case 6:
                    iMo13539e1 = (int) (jsonReader.mo13539e0() * Utils2.m13865e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo13546s());
                    break;
                case 8:
                    animatableTransformM13061g = AnimatableTransformParser.m13061g(jsonReader, lottieComposition);
                    break;
                case 9:
                    int iMo13539e5 = jsonReader.mo13539e0();
                    if (iMo13539e5 < Layer2.b.values().length) {
                        bVar2 = Layer2.b.values()[iMo13539e5];
                        int i10 = a.f11806a[bVar2.ordinal()];
                        if (i10 == 1) {
                            lottieComposition.m24618a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            lottieComposition.m24618a("Unsupported matte type: Luma Inverted");
                        }
                        lottieComposition.m24635r(1);
                    } else {
                        lottieComposition.m24618a("Unsupported matte type: " + iMo13539e5);
                    }
                    break;
                case 10:
                    jsonReader.mo13540i();
                    while (jsonReader.mo13545p()) {
                        arrayList2.add(MaskParser.m13122a(jsonReader, lottieComposition));
                    }
                    lottieComposition.m24635r(arrayList2.size());
                    jsonReader.mo13544n();
                    break;
                case 11:
                    jsonReader.mo13540i();
                    while (jsonReader.mo13545p()) {
                        ContentModel contentModelM13077a = ContentModelParser.m13077a(jsonReader, lottieComposition);
                        if (contentModelM13077a != null) {
                            arrayList3.add(contentModelM13077a);
                        }
                    }
                    jsonReader.mo13544n();
                    break;
                case 12:
                    jsonReader.mo13543m();
                    while (jsonReader.mo13545p()) {
                        int iMo13536R = jsonReader.mo13536R(f11804b);
                        if (iMo13536R == 0) {
                            animatableTextFrameM13065d = AnimatableValueParser.m13065d(jsonReader, lottieComposition);
                        } else if (iMo13536R != 1) {
                            jsonReader.mo13537X();
                            jsonReader.mo13548x();
                        } else {
                            jsonReader.mo13540i();
                            if (jsonReader.mo13545p()) {
                                animatableTextPropertiesM13053a = AnimatableTextPropertiesParser.m13053a(jsonReader, lottieComposition);
                            }
                            while (jsonReader.mo13545p()) {
                                jsonReader.mo13548x();
                            }
                            jsonReader.mo13544n();
                        }
                    }
                    jsonReader.mo13541k();
                    break;
                case 13:
                    jsonReader.mo13540i();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.mo13545p()) {
                        jsonReader.mo13543m();
                        while (jsonReader.mo13545p()) {
                            int iMo13536R2 = jsonReader.mo13536R(f11805c);
                            if (iMo13536R2 == 0) {
                                int iMo13539e6 = jsonReader.mo13539e0();
                                if (iMo13539e6 == 29) {
                                    blurEffectM13074b = BlurEffectParser.m13074b(jsonReader, lottieComposition);
                                } else if (iMo13539e6 == 25) {
                                    dropShadowEffectM13085b = new DropShadowEffectParser().m13085b(jsonReader, lottieComposition);
                                }
                            } else if (iMo13536R2 != 1) {
                                jsonReader.mo13537X();
                                jsonReader.mo13548x();
                            } else {
                                arrayList4.add(jsonReader.mo13546s());
                            }
                        }
                        jsonReader.mo13541k();
                    }
                    jsonReader.mo13544n();
                    lottieComposition.m24618a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fMo13535O = (float) jsonReader.mo13535O();
                    break;
                case 15:
                    fMo13535O3 = (float) jsonReader.mo13535O();
                    break;
                case 16:
                    iMo13539e2 = (int) (jsonReader.mo13539e0() * Utils2.m13865e());
                    break;
                case 17:
                    iMo13539e3 = (int) (jsonReader.mo13539e0() * Utils2.m13865e());
                    break;
                case 18:
                    fMo13535O2 = (float) jsonReader.mo13535O();
                    break;
                case 19:
                    fM24623f = (float) jsonReader.mo13535O();
                    break;
                case 20:
                    animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                    break;
                case 21:
                    strMo13546s3 = jsonReader.mo13546s();
                    break;
                case 22:
                    zMo13547v = jsonReader.mo13547v();
                    break;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    break;
            }
        }
        jsonReader.mo13541k();
        ArrayList arrayList5 = new ArrayList();
        if (fMo13535O2 > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fMo13535O2)));
            f10 = 0.0f;
        } else {
            arrayList = arrayList5;
            f10 = 0.0f;
        }
        if (fM24623f <= f10) {
            fM24623f = lottieComposition.m24623f();
        }
        arrayList.add(new Keyframe(lottieComposition, fValueOf, fValueOf, null, fMo13535O2, Float.valueOf(fM24623f)));
        arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, fM24623f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo13546s2.endsWith(".ai") || "ai".equals(strMo13546s3)) {
            lottieComposition.m24618a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer2(arrayList3, lottieComposition, strMo13546s2, jMo13539e0, aVar, jMo13539e1, strMo13546s, arrayList2, animatableTransformM13061g, iMo13539e0, iMo13539e1, color, fMo13535O, fMo13535O3, iMo13539e2, iMo13539e3, animatableTextFrameM13065d, animatableTextPropertiesM13053a, arrayList, bVar2, animatableFloatValueM13067f, zMo13547v, blurEffectM13074b, dropShadowEffectM13085b);
    }

    /* JADX INFO: renamed from: b */
    public static Layer2 m13115b(LottieComposition lottieComposition) {
        Rect rectM24619b = lottieComposition.m24619b();
        return new Layer2(Collections.emptyList(), lottieComposition, "__container", -1L, Layer2.a.PRE_COMP, -1L, null, Collections.emptyList(), new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rectM24619b.width(), rectM24619b.height(), null, null, Collections.emptyList(), Layer2.b.NONE, null, false, null, null);
    }
}
