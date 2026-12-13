package p226W5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableFloatValue;
import p196T5.RoundedCorners;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.F, reason: use source file name */
/* JADX INFO: compiled from: RoundedCornersParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornersParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11751a = JsonReader.a.m13549a("nm", "r", "hd");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static RoundedCorners m13043a(JsonReader jsonReader, LottieComposition lottieComposition) {
        boolean zMo13547v = false;
        String strMo13546s = null;
        AnimatableFloatValue animatableFloatValueM13067f = null;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11751a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                animatableFloatValueM13067f = AnimatableValueParser.m13067f(jsonReader, lottieComposition, true);
            } else if (iMo13536R != 2) {
                jsonReader.mo13548x();
            } else {
                zMo13547v = jsonReader.mo13547v();
            }
        }
        if (zMo13547v) {
            return null;
        }
        return new RoundedCorners(strMo13546s, animatableFloatValueM13067f);
    }
}
