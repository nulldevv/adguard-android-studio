package p167S4;

import com.airbnb.lottie.LottieComposition;
import p104L4.PathKeyframe;
import p176T4.JsonReader;
import p185U4.Utils2;

/* JADX INFO: renamed from: S4.z, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframeParser {
    /* JADX INFO: renamed from: a */
    public static PathKeyframe m6132a(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new PathKeyframe(lottieComposition, KeyframeParser.m6114c(jsonReader, lottieComposition, Utils2.m6574e(), PathParser2.f5265a, jsonReader.mo6350J() == JsonReader.b.BEGIN_OBJECT, false));
    }
}
