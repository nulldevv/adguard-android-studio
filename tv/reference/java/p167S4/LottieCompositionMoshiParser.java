package p167S4;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p122N4.Font;
import p122N4.FontCharacter;
import p122N4.Marker;
import p149Q4.Layer2;
import p176T4.JsonReader;
import p185U4.Logger3;
import p185U4.Utils2;

/* JADX INFO: renamed from: S4.w, reason: use source file name */
/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieCompositionMoshiParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5326a = JsonReader.a.m6366a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    public static JsonReader.a f5327b = JsonReader.a.m6366a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    public static final JsonReader.a f5328c = JsonReader.a.m6366a("list");

    /* JADX INFO: renamed from: d */
    public static final JsonReader.a f5329d = JsonReader.a.m6366a("cm", "tm", "dr");

    /* JADX INFO: renamed from: a */
    public static LottieComposition m6124a(JsonReader jsonReader) {
        float fM6574e = Utils2.m6574e();
        LongSparseArray<Layer2> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat<FontCharacter> sparseArrayCompat = new SparseArrayCompat<>();
        LottieComposition lottieComposition = new LottieComposition();
        jsonReader.mo6360l();
        float fMo6352O = 0.0f;
        float fMo6352O2 = 0.0f;
        float fMo6352O3 = 0.0f;
        int iMo6356e0 = 0;
        int iMo6356e1 = 0;
        while (jsonReader.mo6362o()) {
            switch (jsonReader.mo6353S(f5326a)) {
                case 0:
                    iMo6356e0 = jsonReader.mo6356e0();
                    continue;
                case 1:
                    iMo6356e1 = jsonReader.mo6356e0();
                    continue;
                case 2:
                    fMo6352O = (float) jsonReader.mo6352O();
                    continue;
                case 3:
                    fMo6352O2 = ((float) jsonReader.mo6352O()) - 0.01f;
                    break;
                case 4:
                    fMo6352O3 = (float) jsonReader.mo6352O();
                    break;
                case 5:
                    String[] strArrSplit = jsonReader.mo6363q().split("\\.");
                    if (!Utils2.m6579j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        lottieComposition.m12640a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case 6:
                    m6128e(jsonReader, lottieComposition, arrayList, longSparseArray);
                    continue;
                case 7:
                    m6125b(jsonReader, lottieComposition, map, map2);
                    continue;
                case 8:
                    m6127d(jsonReader, map3);
                    continue;
                case 9:
                    m6126c(jsonReader, lottieComposition, sparseArrayCompat);
                    continue;
                case 10:
                    m6129f(jsonReader, arrayList2);
                    continue;
                default:
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        lottieComposition.m12658s(new Rect(0, 0, (int) (iMo6356e0 * fM6574e), (int) (iMo6356e1 * fM6574e)), fMo6352O, fMo6352O2, fMo6352O3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return lottieComposition;
    }

    /* JADX INFO: renamed from: b */
    public static void m6125b(JsonReader jsonReader, LottieComposition lottieComposition, Map<String, List<Layer2>> map, Map<String, LottieImageAsset> map2) {
        jsonReader.mo6358i();
        while (jsonReader.mo6362o()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo6360l();
            int iMo6356e0 = 0;
            int iMo6356e1 = 0;
            String strMo6363q = null;
            String strMo6363q2 = null;
            String strMo6363q3 = null;
            while (jsonReader.mo6362o()) {
                int iMo6353S = jsonReader.mo6353S(f5327b);
                if (iMo6353S == 0) {
                    strMo6363q = jsonReader.mo6363q();
                } else if (iMo6353S == 1) {
                    jsonReader.mo6358i();
                    while (jsonReader.mo6362o()) {
                        Layer2 layer2M6122a = LayerParser.m6122a(jsonReader, lottieComposition);
                        longSparseArray.put(layer2M6122a.m5480d(), layer2M6122a);
                        arrayList.add(layer2M6122a);
                    }
                    jsonReader.mo6361m();
                } else if (iMo6353S == 2) {
                    iMo6356e0 = jsonReader.mo6356e0();
                } else if (iMo6353S == 3) {
                    iMo6356e1 = jsonReader.mo6356e0();
                } else if (iMo6353S == 4) {
                    strMo6363q2 = jsonReader.mo6363q();
                } else if (iMo6353S != 5) {
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                } else {
                    strMo6363q3 = jsonReader.mo6363q();
                }
            }
            jsonReader.mo6359j();
            if (strMo6363q2 != null) {
                LottieImageAsset lottieImageAsset = new LottieImageAsset(iMo6356e0, iMo6356e1, strMo6363q, strMo6363q2, strMo6363q3);
                map2.put(lottieImageAsset.m12585d(), lottieImageAsset);
            } else {
                map.put(strMo6363q, arrayList);
            }
        }
        jsonReader.mo6361m();
    }

    /* JADX INFO: renamed from: c */
    public static void m6126c(JsonReader jsonReader, LottieComposition lottieComposition, SparseArrayCompat<FontCharacter> sparseArrayCompat) {
        jsonReader.mo6358i();
        while (jsonReader.mo6362o()) {
            FontCharacter fontCharacterM6095a = FontCharacterParser.m6095a(jsonReader, lottieComposition);
            sparseArrayCompat.put(fontCharacterM6095a.hashCode(), fontCharacterM6095a);
        }
        jsonReader.mo6361m();
    }

    /* JADX INFO: renamed from: d */
    public static void m6127d(JsonReader jsonReader, Map<String, Font> map) {
        jsonReader.mo6360l();
        while (jsonReader.mo6362o()) {
            if (jsonReader.mo6353S(f5328c) != 0) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                jsonReader.mo6358i();
                while (jsonReader.mo6362o()) {
                    Font fontM6096a = FontParser.m6096a(jsonReader);
                    map.put(fontM6096a.m4548b(), fontM6096a);
                }
                jsonReader.mo6361m();
            }
        }
        jsonReader.mo6359j();
    }

    /* JADX INFO: renamed from: e */
    public static void m6128e(JsonReader jsonReader, LottieComposition lottieComposition, List<Layer2> list, LongSparseArray<Layer2> longSparseArray) {
        jsonReader.mo6358i();
        int i9 = 0;
        while (jsonReader.mo6362o()) {
            Layer2 layer2M6122a = LayerParser.m6122a(jsonReader, lottieComposition);
            if (layer2M6122a.m5482f() == Layer2.a.IMAGE) {
                i9++;
            }
            list.add(layer2M6122a);
            longSparseArray.put(layer2M6122a.m5480d(), layer2M6122a);
            if (i9 > 4) {
                Logger3.m6533c("You have " + i9 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo6361m();
    }

    /* JADX INFO: renamed from: f */
    public static void m6129f(JsonReader jsonReader, List<Marker> list) {
        jsonReader.mo6358i();
        while (jsonReader.mo6362o()) {
            jsonReader.mo6360l();
            float fMo6352O = 0.0f;
            String strMo6363q = null;
            float fMo6352O2 = 0.0f;
            while (jsonReader.mo6362o()) {
                int iMo6353S = jsonReader.mo6353S(f5329d);
                if (iMo6353S == 0) {
                    strMo6363q = jsonReader.mo6363q();
                } else if (iMo6353S == 1) {
                    fMo6352O = (float) jsonReader.mo6352O();
                } else if (iMo6353S != 2) {
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                } else {
                    fMo6352O2 = (float) jsonReader.mo6352O();
                }
            }
            jsonReader.mo6359j();
            list.add(new Marker(strMo6363q, fMo6352O, fMo6352O2));
        }
        jsonReader.mo6361m();
    }
}
