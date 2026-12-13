package p167S4;

import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableTextProperties;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.b, reason: use source file name */
/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTextPropertiesParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5281a = JsonReader.a.m6366a("a");

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5282b = JsonReader.a.m6366a("fc", "sc", "sw", "t");

    /* JADX INFO: renamed from: a */
    public static AnimatableTextProperties m6061a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        AnimatableTextProperties animatableTextPropertiesM6062b = null;
        while (jsonReader.mo6362o()) {
            if (jsonReader.mo6353S(f5281a) != 0) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                animatableTextPropertiesM6062b = m6062b(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo6359j();
        return animatableTextPropertiesM6062b == null ? new AnimatableTextProperties(null, null, null, null) : animatableTextPropertiesM6062b;
    }

    /* JADX INFO: renamed from: b */
    public static AnimatableTextProperties m6062b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        AnimatableColorValue animatableColorValueM6072c = null;
        AnimatableColorValue animatableColorValueM6072c2 = null;
        AnimatableFloatValue animatableFloatValueM6074e = null;
        AnimatableFloatValue animatableFloatValueM6074e2 = null;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5282b);
            if (iMo6353S == 0) {
                animatableColorValueM6072c = AnimatableValueParser.m6072c(jsonReader, lottieComposition);
            } else if (iMo6353S == 1) {
                animatableColorValueM6072c2 = AnimatableValueParser.m6072c(jsonReader, lottieComposition);
            } else if (iMo6353S == 2) {
                animatableFloatValueM6074e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
            } else if (iMo6353S != 3) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                animatableFloatValueM6074e2 = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
            }
        }
        jsonReader.mo6359j();
        return new AnimatableTextProperties(animatableColorValueM6072c, animatableColorValueM6072c2, animatableFloatValueM6074e, animatableFloatValueM6074e2);
    }
}
