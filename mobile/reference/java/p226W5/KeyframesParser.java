package p226W5;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import java.util.List;
import p156P5.PathKeyframe;
import p236X5.JsonReader;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.u, reason: use source file name */
/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyframesParser {

    /* JADX INFO: renamed from: a */
    public static JsonReader.a f11802a = JsonReader.a.m13549a("k");

    /* JADX INFO: renamed from: a */
    public static <T> List<Keyframe<T>> m13112a(JsonReader jsonReader, LottieComposition lottieComposition, float f10, ValueParser<T> valueParser, boolean z9) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo13533K() == JsonReader.b.STRING) {
            lottieComposition.m24618a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo13543m();
        while (jsonReader.mo13545p()) {
            if (jsonReader.mo13536R(f11802a) != 0) {
                jsonReader.mo13548x();
            } else if (jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY) {
                jsonReader.mo13540i();
                if (jsonReader.mo13533K() == JsonReader.b.NUMBER) {
                    arrayList.add(KeyframeParser.m13106c(jsonReader, lottieComposition, f10, valueParser, false, z9));
                } else {
                    while (jsonReader.mo13545p()) {
                        arrayList.add(KeyframeParser.m13106c(jsonReader, lottieComposition, f10, valueParser, true, z9));
                    }
                }
                jsonReader.mo13544n();
            } else {
                arrayList.add(KeyframeParser.m13106c(jsonReader, lottieComposition, f10, valueParser, false, z9));
            }
        }
        jsonReader.mo13541k();
        m13113b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> void m13113b(List<? extends Keyframe<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            Keyframe<T> keyframe = list.get(i11);
            i11++;
            Keyframe<T> keyframe2 = list.get(i11);
            keyframe.f12714h = Float.valueOf(keyframe2.f12713g);
            if (keyframe.f12709c == null && (t10 = keyframe2.f12708b) != null) {
                keyframe.f12709c = t10;
                if (keyframe instanceof PathKeyframe) {
                    ((PathKeyframe) keyframe).m9654i();
                }
            }
        }
        Keyframe<T> keyframe3 = list.get(i10);
        if ((keyframe3.f12708b == null || keyframe3.f12709c == null) && list.size() > 1) {
            list.remove(keyframe3);
        }
    }
}
