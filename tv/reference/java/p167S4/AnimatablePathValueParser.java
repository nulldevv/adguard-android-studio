package p167S4;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatablePathValue;
import p131O4.AnimatableSplitDimensionPathValue;
import p131O4.AnimatableValue;
import p176T4.JsonReader;
import p185U4.Utils2;
import p194V4.Keyframe;

/* JADX INFO: renamed from: S4.a, reason: use source file name */
/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatablePathValueParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5280a = JsonReader.a.m6366a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static AnimatablePathValue m6059a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo6358i();
            while (jsonReader.mo6362o()) {
                arrayList.add(PathKeyframeParser.m6132a(jsonReader, lottieComposition));
            }
            jsonReader.mo6361m();
            KeyframesParser.m6121b(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.m6109e(jsonReader, Utils2.m6574e())));
        }
        return new AnimatablePathValue(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static AnimatableValue<PointF, PointF> m6060b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        AnimatablePathValue animatablePathValueM6059a = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        boolean z9 = false;
        AnimatableFloatValue animatableFloatValueM6074e2 = null;
        while (jsonReader.mo6350J() != JsonReader.b.END_OBJECT) {
            int iMo6353S = jsonReader.mo6353S(f5280a);
            if (iMo6353S == 0) {
                animatablePathValueM6059a = m6059a(jsonReader, lottieComposition);
            } else if (iMo6353S != 1) {
                if (iMo6353S != 2) {
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                } else if (jsonReader.mo6350J() == JsonReader.b.STRING) {
                    jsonReader.mo6365w();
                    z9 = true;
                } else {
                    animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                }
            } else if (jsonReader.mo6350J() == JsonReader.b.STRING) {
                jsonReader.mo6365w();
                z9 = true;
            } else {
                animatableFloatValueM6074e2 = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo6359j();
        if (z9) {
            lottieComposition.m12640a("Lottie doesn't support expressions.");
        }
        return animatablePathValueM6059a != null ? animatablePathValueM6059a : new AnimatableSplitDimensionPathValue(animatableFloatValueM6074e2, animatableFloatValueM6074e);
    }
}
