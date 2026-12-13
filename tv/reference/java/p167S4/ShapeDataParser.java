package p167S4;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p122N4.CubicCurveData;
import p140P4.ShapeData;
import p176T4.JsonReader;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: S4.H, reason: use source file name */
/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {

    /* JADX INFO: renamed from: a */
    public static final ShapeDataParser f5272a = new ShapeDataParser();

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f5273b = JsonReader.a.m6366a("c", "v", IntegerTokenConverter.CONVERTER_KEY, "o");

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ShapeData mo6045a(JsonReader jsonReader, float f9) {
        if (jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo6358i();
        }
        jsonReader.mo6360l();
        List<PointF> listM6110f = null;
        List<PointF> listM6110f2 = null;
        List<PointF> listM6110f3 = null;
        boolean zMo6364u = false;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5273b);
            if (iMo6353S == 0) {
                zMo6364u = jsonReader.mo6364u();
            } else if (iMo6353S == 1) {
                listM6110f = JsonUtils.m6110f(jsonReader, f9);
            } else if (iMo6353S == 2) {
                listM6110f2 = JsonUtils.m6110f(jsonReader, f9);
            } else if (iMo6353S != 3) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                listM6110f3 = JsonUtils.m6110f(jsonReader, f9);
            }
        }
        jsonReader.mo6359j();
        if (jsonReader.mo6350J() == JsonReader.b.END_ARRAY) {
            jsonReader.mo6361m();
        }
        if (listM6110f == null || listM6110f2 == null || listM6110f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM6110f.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
        }
        int size = listM6110f.size();
        PointF pointF = listM6110f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i9 = 1; i9 < size; i9++) {
            PointF pointF2 = listM6110f.get(i9);
            int i10 = i9 - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m6559a(listM6110f.get(i10), listM6110f3.get(i10)), MiscUtils.m6559a(pointF2, listM6110f2.get(i9)), pointF2));
        }
        if (zMo6364u) {
            PointF pointF3 = listM6110f.get(0);
            int i11 = size - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m6559a(listM6110f.get(i11), listM6110f3.get(i11)), MiscUtils.m6559a(pointF3, listM6110f2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zMo6364u, arrayList);
    }
}
