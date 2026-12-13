package p226W5;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p196T5.ContentModel;
import p196T5.ShapeGroup;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.J, reason: use source file name */
/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeGroupParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11756a = JsonReader.a.m13549a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    public static ShapeGroup m13047a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        String strMo13546s = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11756a);
            if (iMo13536R == 0) {
                strMo13546s = jsonReader.mo13546s();
            } else if (iMo13536R == 1) {
                zMo13547v = jsonReader.mo13547v();
            } else if (iMo13536R != 2) {
                jsonReader.mo13548x();
            } else {
                jsonReader.mo13540i();
                while (jsonReader.mo13545p()) {
                    ContentModel contentModelM13077a = ContentModelParser.m13077a(jsonReader, lottieComposition);
                    if (contentModelM13077a != null) {
                        arrayList.add(contentModelM13077a);
                    }
                }
                jsonReader.mo13544n();
            }
        }
        return new ShapeGroup(strMo13546s, arrayList, zMo13547v);
    }
}
