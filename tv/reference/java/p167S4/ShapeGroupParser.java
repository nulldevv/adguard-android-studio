package p167S4;

import com.airbnb.lottie.LottieComposition;
import java.util.ArrayList;
import p140P4.ContentModel;
import p140P4.ShapeGroup;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.J, reason: use source file name */
/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeGroupParser {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5275a = JsonReader.a.m6366a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    public static ShapeGroup m6055a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        String strMo6363q = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5275a);
            if (iMo6353S == 0) {
                strMo6363q = jsonReader.mo6363q();
            } else if (iMo6353S == 1) {
                zMo6364u = jsonReader.mo6364u();
            } else if (iMo6353S != 2) {
                jsonReader.mo6365w();
            } else {
                jsonReader.mo6358i();
                while (jsonReader.mo6362o()) {
                    ContentModel contentModelM6085a = ContentModelParser.m6085a(jsonReader, lottieComposition);
                    if (contentModelM6085a != null) {
                        arrayList.add(contentModelM6085a);
                    }
                }
                jsonReader.mo6361m();
            }
        }
        return new ShapeGroup(strMo6363q, arrayList, zMo6364u);
    }
}
