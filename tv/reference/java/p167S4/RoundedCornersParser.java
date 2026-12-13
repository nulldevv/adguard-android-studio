package p167S4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableFloatValue;
import p140P4.RoundedCorners;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.F, reason: use source file name */
/* JADX INFO: compiled from: RoundedCornersParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornersParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5270a = JsonReader.a.m6366a("nm", "r", "hd");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static RoundedCorners m6051a(JsonReader jsonReader, LottieComposition lottieComposition) {
        boolean zMo6364u = false;
        String strMo6363q = null;
        AnimatableFloatValue animatableFloatValueM6075f = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5270a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                animatableFloatValueM6075f = AnimatableValueParser.m6075f(jsonReader, lottieComposition, true);
            } else if (iMo6353S != 2) {
                jsonReader.mo6365w();
            } else {
                zMo6364u = jsonReader.mo6364u();
            }
        }
        if (zMo6364u) {
            return null;
        }
        return new RoundedCorners(strMo6363q, animatableFloatValueM6075f);
    }
}
