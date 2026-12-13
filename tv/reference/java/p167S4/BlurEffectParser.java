package p167S4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p140P4.BlurEffect;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.e, reason: use source file name */
/* JADX INFO: compiled from: BlurEffectParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class BlurEffectParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5285a = JsonReader.a.m6366a("ef");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5286b = JsonReader.a.m6366a("ty", "v");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static BlurEffect m6081a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        BlurEffect blurEffect = null;
        while (true) {
            boolean z9 = false;
            while (true) {
                if (!jsonReader.mo6362o()) {
                    jsonReader.mo6359j();
                    return blurEffect;
                }
                int iMo6353S = jsonReader.mo6353S(f5286b);
                if (iMo6353S != 0) {
                    if (iMo6353S != 1) {
                        jsonReader.mo6354T();
                        jsonReader.mo6365w();
                    } else if (z9) {
                        blurEffect = new BlurEffect(AnimatableValueParser.m6074e(jsonReader, lottieComposition));
                    } else {
                        jsonReader.mo6365w();
                    }
                } else if (jsonReader.mo6356e0() == 0) {
                    z9 = true;
                }
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static BlurEffect m6082b(JsonReader jsonReader, LottieComposition lottieComposition) {
        BlurEffect blurEffect = null;
        while (jsonReader.mo6362o()) {
            if (jsonReader.mo6353S(f5285a) != 0) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                jsonReader.mo6358i();
                while (jsonReader.mo6362o()) {
                    BlurEffect blurEffectM6081a = m6081a(jsonReader, lottieComposition);
                    if (blurEffectM6081a != null) {
                        blurEffect = blurEffectM6081a;
                    }
                }
                jsonReader.mo6361m();
            }
        }
        return blurEffect;
    }
}
