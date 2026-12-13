package p226W5;

import com.airbnb.lottie.LottieComposition;
import p156P5.PathKeyframe;
import p236X5.JsonReader;
import p246Y5.Utils2;

/* JADX INFO: renamed from: W5.z, reason: use source file name */
/* JADX INFO: compiled from: PathKeyframeParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframeParser {
    /* JADX INFO: renamed from: a */
    public static PathKeyframe m13124a(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new PathKeyframe(lottieComposition, KeyframeParser.m13106c(jsonReader, lottieComposition, Utils2.m13865e(), PathParser2.f11746a, jsonReader.mo13533K() == JsonReader.b.BEGIN_OBJECT, false));
    }
}
