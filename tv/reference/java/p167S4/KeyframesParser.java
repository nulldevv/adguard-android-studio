package p167S4;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.List;
import p104L4.PathKeyframe;
import p176T4.JsonReader;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.u, reason: use source file name */
/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyframesParser {

    /* JADX INFO: renamed from: a */
    public static JsonReader.a f5321a = JsonReader.a.m6366a("k");

    /* JADX INFO: renamed from: a */
    public static <T> List<Keyframe<T>> m6120a(JsonReader jsonReader, LottieComposition lottieComposition, float f9, ValueParser<T> valueParser, boolean z9) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo6350J() == JsonReader.b.STRING) {
            lottieComposition.m12640a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo6360l();
        while (jsonReader.mo6362o()) {
            if (jsonReader.mo6353S(f5321a) != 0) {
                jsonReader.mo6365w();
            } else if (jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY) {
                jsonReader.mo6358i();
                if (jsonReader.mo6350J() == JsonReader.b.NUMBER) {
                    arrayList.add(KeyframeParser.m6114c(jsonReader, lottieComposition, f9, valueParser, false, z9));
                } else {
                    while (jsonReader.mo6362o()) {
                        arrayList.add(KeyframeParser.m6114c(jsonReader, lottieComposition, f9, valueParser, true, z9));
                    }
                }
                jsonReader.mo6361m();
            } else {
                arrayList.add(KeyframeParser.m6114c(jsonReader, lottieComposition, f9, valueParser, false, z9));
            }
        }
        jsonReader.mo6359j();
        m6121b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> void m6121b(List<? extends Keyframe<T>> list) {
        int i9;
        T t9;
        int size = list.size();
        int i10 = 0;
        while (true) {
            i9 = size - 1;
            if (i10 >= i9) {
                break;
            }
            Keyframe<T> keyframe = list.get(i10);
            i10++;
            Keyframe<T> keyframe2 = list.get(i10);
            keyframe.f5927h = Float.valueOf(keyframe2.f5926g);
            if (keyframe.f5922c == null && (t9 = keyframe2.f5921b) != null) {
                keyframe.f5922c = t9;
                if (keyframe instanceof PathKeyframe) {
                    ((PathKeyframe) keyframe).m3641i();
                }
            }
        }
        Keyframe<T> keyframe3 = list.get(i9);
        if ((keyframe3.f5921b == null || keyframe3.f5922c == null) && list.size() > 1) {
            list.remove(keyframe3);
        }
    }
}
