package p226W5;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p176R5.Font;
import p176R5.FontCharacter;
import p176R5.Marker;
import p206U5.Layer2;
import p236X5.JsonReader;
import p246Y5.Logger3;
import p246Y5.Utils2;

/* JADX INFO: renamed from: W5.w, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieCompositionMoshiParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11807a = JsonReader.a.m13549a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    public static JsonReader.a f11808b = JsonReader.a.m13549a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f11809c = JsonReader.a.m13549a("list");

    /* JADX INFO: renamed from: d */
    public static final JsonReader.a f11810d = JsonReader.a.m13549a("cm", "tm", "dr");

    /* JADX INFO: renamed from: a */
    public static LottieComposition m13116a(JsonReader jsonReader) {
        float fM13865e = Utils2.m13865e();
        LongSparseArray<Layer2> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat<FontCharacter> sparseArrayCompat = new SparseArrayCompat<>();
        LottieComposition lottieComposition = new LottieComposition();
        jsonReader.mo13543m();
        float fMo13535O = 0.0f;
        float fMo13535O2 = 0.0f;
        float fMo13535O3 = 0.0f;
        int iMo13539e0 = 0;
        int iMo13539e1 = 0;
        while (jsonReader.mo13545p()) {
            switch (jsonReader.mo13536R(f11807a)) {
                case 0:
                    iMo13539e0 = jsonReader.mo13539e0();
                    continue;
                case 1:
                    iMo13539e1 = jsonReader.mo13539e0();
                    continue;
                case 2:
                    fMo13535O = (float) jsonReader.mo13535O();
                    continue;
                case 3:
                    fMo13535O2 = ((float) jsonReader.mo13535O()) - 0.01f;
                    break;
                case 4:
                    fMo13535O3 = (float) jsonReader.mo13535O();
                    break;
                case 5:
                    String[] strArrSplit = jsonReader.mo13546s().split("\\.");
                    if (!Utils2.m13870j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        lottieComposition.m24618a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case 6:
                    m13120e(jsonReader, lottieComposition, arrayList, longSparseArray);
                    continue;
                case 7:
                    m13117b(jsonReader, lottieComposition, map, map2);
                    continue;
                case 8:
                    m13119d(jsonReader, map3);
                    continue;
                case 9:
                    m13118c(jsonReader, lottieComposition, sparseArrayCompat);
                    continue;
                case 10:
                    m13121f(jsonReader, arrayList2);
                    continue;
                default:
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        lottieComposition.m24636s(new Rect(0, 0, (int) (iMo13539e0 * fM13865e), (int) (iMo13539e1 * fM13865e)), fMo13535O, fMo13535O2, fMo13535O3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return lottieComposition;
    }

    /* JADX INFO: renamed from: b */
    public static void m13117b(JsonReader jsonReader, LottieComposition lottieComposition, Map<String, List<Layer2>> map, Map<String, LottieImageAsset> map2) {
        jsonReader.mo13540i();
        while (jsonReader.mo13545p()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo13543m();
            int iMo13539e0 = 0;
            int iMo13539e1 = 0;
            String strMo13546s = null;
            String strMo13546s2 = null;
            String strMo13546s3 = null;
            while (jsonReader.mo13545p()) {
                int iMo13536R = jsonReader.mo13536R(f11808b);
                if (iMo13536R == 0) {
                    strMo13546s = jsonReader.mo13546s();
                } else if (iMo13536R == 1) {
                    jsonReader.mo13540i();
                    while (jsonReader.mo13545p()) {
                        Layer2 layer2M13114a = LayerParser.m13114a(jsonReader, lottieComposition);
                        longSparseArray.put(layer2M13114a.m11828d(), layer2M13114a);
                        arrayList.add(layer2M13114a);
                    }
                    jsonReader.mo13544n();
                } else if (iMo13536R == 2) {
                    iMo13539e0 = jsonReader.mo13539e0();
                } else if (iMo13536R == 3) {
                    iMo13539e1 = jsonReader.mo13539e0();
                } else if (iMo13536R == 4) {
                    strMo13546s2 = jsonReader.mo13546s();
                } else if (iMo13536R != 5) {
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                } else {
                    strMo13546s3 = jsonReader.mo13546s();
                }
            }
            jsonReader.mo13541k();
            if (strMo13546s2 != null) {
                LottieImageAsset lottieImageAsset = new LottieImageAsset(iMo13539e0, iMo13539e1, strMo13546s, strMo13546s2, strMo13546s3);
                map2.put(lottieImageAsset.m24562d(), lottieImageAsset);
            } else {
                map.put(strMo13546s, arrayList);
            }
        }
        jsonReader.mo13544n();
    }

    /* JADX INFO: renamed from: c */
    public static void m13118c(JsonReader jsonReader, LottieComposition lottieComposition, SparseArrayCompat<FontCharacter> sparseArrayCompat) {
        jsonReader.mo13540i();
        while (jsonReader.mo13545p()) {
            FontCharacter fontCharacterM13087a = FontCharacterParser.m13087a(jsonReader, lottieComposition);
            sparseArrayCompat.put(fontCharacterM13087a.hashCode(), fontCharacterM13087a);
        }
        jsonReader.mo13544n();
    }

    /* JADX INFO: renamed from: d */
    public static void m13119d(JsonReader jsonReader, Map<String, Font> map) {
        jsonReader.mo13543m();
        while (jsonReader.mo13545p()) {
            if (jsonReader.mo13536R(f11809c) != 0) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                jsonReader.mo13540i();
                while (jsonReader.mo13545p()) {
                    Font fontM13088a = FontParser.m13088a(jsonReader);
                    map.put(fontM13088a.m10344b(), fontM13088a);
                }
                jsonReader.mo13544n();
            }
        }
        jsonReader.mo13541k();
    }

    /* JADX INFO: renamed from: e */
    public static void m13120e(JsonReader jsonReader, LottieComposition lottieComposition, List<Layer2> list, LongSparseArray<Layer2> longSparseArray) {
        jsonReader.mo13540i();
        int i10 = 0;
        while (jsonReader.mo13545p()) {
            Layer2 layer2M13114a = LayerParser.m13114a(jsonReader, lottieComposition);
            if (layer2M13114a.m11830f() == Layer2.a.IMAGE) {
                i10++;
            }
            list.add(layer2M13114a);
            longSparseArray.put(layer2M13114a.m11828d(), layer2M13114a);
            if (i10 > 4) {
                Logger3.m13824c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo13544n();
    }

    /* JADX INFO: renamed from: f */
    public static void m13121f(JsonReader jsonReader, List<Marker> list) {
        jsonReader.mo13540i();
        while (jsonReader.mo13545p()) {
            jsonReader.mo13543m();
            float fMo13535O = 0.0f;
            String strMo13546s = null;
            float fMo13535O2 = 0.0f;
            while (jsonReader.mo13545p()) {
                int iMo13536R = jsonReader.mo13536R(f11810d);
                if (iMo13536R == 0) {
                    strMo13546s = jsonReader.mo13546s();
                } else if (iMo13536R == 1) {
                    fMo13535O = (float) jsonReader.mo13535O();
                } else if (iMo13536R != 2) {
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                } else {
                    fMo13535O2 = (float) jsonReader.mo13535O();
                }
            }
            jsonReader.mo13541k();
            list.add(new Marker(strMo13546s, fMo13535O, fMo13535O2));
        }
        jsonReader.mo13544n();
    }
}
