package p167S4;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p131O4.AnimatableColorValue;
import p131O4.AnimatableFloatValue;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.k, reason: use source file name */
/* JADX INFO: compiled from: DropShadowEffectParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class DropShadowEffectParser {

    /* JADX INFO: renamed from: f */
    public static final JsonReader.a f5297f = JsonReader.a.m6366a("ef");

    /* JADX INFO: renamed from: g */
    public static final JsonReader.a f5298g = JsonReader.a.m6366a("nm", "v");

    /* JADX INFO: renamed from: a */
    public AnimatableColorValue f5299a;

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue f5300b;

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue f5301c;

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue f5302d;

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue f5303e;

    /* JADX INFO: renamed from: a */
    public final void m6092a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo6360l();
        String strMo6363q = "";
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5298g);
            if (iMo6353S != 0) {
                if (iMo6353S == 1) {
                    strMo6363q.hashCode();
                    switch (strMo6363q) {
                        case "Distance":
                            this.f5302d = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                            break;
                        case "Opacity":
                            this.f5300b = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                            break;
                        case "Direction":
                            this.f5301c = AnimatableValueParser.m6075f(jsonReader, lottieComposition, false);
                            break;
                        case "Shadow Color":
                            this.f5299a = AnimatableValueParser.m6072c(jsonReader, lottieComposition);
                            break;
                        case "Softness":
                            this.f5303e = AnimatableValueParser.m6074e(jsonReader, lottieComposition);
                            break;
                        default:
                            jsonReader.mo6365w();
                            break;
                    }
                } else {
                    jsonReader.mo6354T();
                    jsonReader.mo6365w();
                }
            } else {
                strMo6363q = jsonReader.mo6363q();
            }
        }
        jsonReader.mo6359j();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public DropShadowEffect m6093b(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        while (jsonReader.mo6362o()) {
            if (jsonReader.mo6353S(f5297f) != 0) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                jsonReader.mo6358i();
                while (jsonReader.mo6362o()) {
                    m6092a(jsonReader, lottieComposition);
                }
                jsonReader.mo6361m();
            }
        }
        AnimatableColorValue animatableColorValue = this.f5299a;
        if (animatableColorValue == null || (animatableFloatValue = this.f5300b) == null || (animatableFloatValue2 = this.f5301c) == null || (animatableFloatValue3 = this.f5302d) == null || (animatableFloatValue4 = this.f5303e) == null) {
            return null;
        }
        return new DropShadowEffect(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
    }
}
