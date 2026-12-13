package p226W5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p196T5.BlurEffect;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.e, reason: use source file name */
/* JADX INFO: compiled from: BlurEffectParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class BlurEffectParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11766a = JsonReader.a.m13549a("ef");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11767b = JsonReader.a.m13549a("ty", "v");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static BlurEffect m13073a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        BlurEffect blurEffect = null;
        while (true) {
            boolean z9 = false;
            while (true) {
                if (!jsonReader.mo13545p()) {
                    jsonReader.mo13541k();
                    return blurEffect;
                }
                int iMo13536R = jsonReader.mo13536R(f11767b);
                if (iMo13536R != 0) {
                    if (iMo13536R != 1) {
                        jsonReader.mo13537X();
                        jsonReader.mo13548x();
                    } else if (z9) {
                        blurEffect = new BlurEffect(AnimatableValueParser.m13066e(jsonReader, lottieComposition));
                    } else {
                        jsonReader.mo13548x();
                    }
                } else if (jsonReader.mo13539e0() == 0) {
                    z9 = true;
                }
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static BlurEffect m13074b(JsonReader jsonReader, LottieComposition lottieComposition) {
        BlurEffect blurEffect = null;
        while (jsonReader.mo13545p()) {
            if (jsonReader.mo13536R(f11766a) != 0) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                jsonReader.mo13540i();
                while (jsonReader.mo13545p()) {
                    BlurEffect blurEffectM13073a = m13073a(jsonReader, lottieComposition);
                    if (blurEffectM13073a != null) {
                        blurEffect = blurEffectM13073a;
                    }
                }
                jsonReader.mo13544n();
            }
        }
        return blurEffect;
    }
}
