package p226W5;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import p186S5.AnimatableColorValue;
import p186S5.AnimatableFloatValue;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.k, reason: use source file name */
/* JADX INFO: compiled from: DropShadowEffectParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class DropShadowEffectParser {

    /* JADX INFO: renamed from: f */
    public static final JsonReader.a f11778f = JsonReader.a.m13549a("ef");

    /* JADX INFO: renamed from: g */
    public static final JsonReader.a f11779g = JsonReader.a.m13549a("nm", "v");

    /* JADX INFO: renamed from: a */
    public AnimatableColorValue f11780a;

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue f11781b;

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue f11782c;

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue f11783d;

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue f11784e;

    /* JADX INFO: renamed from: a */
    public final void m13084a(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.mo13543m();
        String strMo13546s = "";
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11779g);
            if (iMo13536R != 0) {
                if (iMo13536R == 1) {
                    strMo13546s.hashCode();
                    switch (strMo13546s) {
                        case "Distance":
                            this.f11783d = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                            break;
                        case "Opacity":
                            this.f11781b = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                            break;
                        case "Direction":
                            this.f11782c = AnimatableValueParser.m13067f(jsonReader, lottieComposition, false);
                            break;
                        case "Shadow Color":
                            this.f11780a = AnimatableValueParser.m13064c(jsonReader, lottieComposition);
                            break;
                        case "Softness":
                            this.f11784e = AnimatableValueParser.m13066e(jsonReader, lottieComposition);
                            break;
                        default:
                            jsonReader.mo13548x();
                            break;
                    }
                } else {
                    jsonReader.mo13537X();
                    jsonReader.mo13548x();
                }
            } else {
                strMo13546s = jsonReader.mo13546s();
            }
        }
        jsonReader.mo13541k();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public DropShadowEffect m13085b(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        while (jsonReader.mo13545p()) {
            if (jsonReader.mo13536R(f11778f) != 0) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                jsonReader.mo13540i();
                while (jsonReader.mo13545p()) {
                    m13084a(jsonReader, lottieComposition);
                }
                jsonReader.mo13544n();
            }
        }
        AnimatableColorValue animatableColorValue = this.f11780a;
        if (animatableColorValue == null || (animatableFloatValue = this.f11781b) == null || (animatableFloatValue2 = this.f11782c) == null || (animatableFloatValue3 = this.f11783d) == null || (animatableFloatValue4 = this.f11784e) == null) {
            return null;
        }
        return new DropShadowEffect(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
    }
}
