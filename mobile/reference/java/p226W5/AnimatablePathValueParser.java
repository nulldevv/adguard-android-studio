package p226W5;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatablePathValue;
import p186S5.AnimatableSplitDimensionPathValue;
import p186S5.AnimatableValue;
import p236X5.JsonReader;
import p246Y5.Utils2;
import p256Z5.Keyframe;

/* JADX INFO: renamed from: W5.a, reason: use source file name */
/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatablePathValueParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11761a = JsonReader.a.m13549a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static AnimatablePathValue m13051a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo13540i();
            while (jsonReader.mo13545p()) {
                arrayList.add(PathKeyframeParser.m13124a(jsonReader, lottieComposition));
            }
            jsonReader.mo13544n();
            KeyframesParser.m13113b(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.m13101e(jsonReader, Utils2.m13865e())));
        }
        return new AnimatablePathValue(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static AnimatableValue<PointF, PointF> m13052b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        AnimatablePathValue animatablePathValueM13051a = null;
        AnimatableFloatValue animatableFloatValueM13066e = null;
        boolean z9 = false;
        AnimatableFloatValue animatableFloatValueM13066e2 = null;
        while (jsonReader.mo13533K() != JsonReader.b.END_OBJECT) {
            int iMo13536R = jsonReader.mo13536R(f11761a);
            if (iMo13536R == 0) {
                animatablePathValueM13051a = m13051a(jsonReader, lottieComposition);
            } else if (iMo13536R != 1) {
                if (iMo13536R != 2) {
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                } else if (jsonReader.mo13533K() == JsonReader.b.STRING) {
                    jsonReader.mo13548x();
                    z9 = true;
                } else {
                    animatableFloatValueM13066e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                }
            } else if (jsonReader.mo13533K() == JsonReader.b.STRING) {
                jsonReader.mo13548x();
                z9 = true;
            } else {
                animatableFloatValueM13066e2 = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo13541k();
        if (z9) {
            lottieComposition.m24618a("Lottie doesn't support expressions.");
        }
        return animatablePathValueM13051a != null ? animatablePathValueM13051a : new AnimatableSplitDimensionPathValue(animatableFloatValueM13066e2, animatableFloatValueM13066e);
    }
}
