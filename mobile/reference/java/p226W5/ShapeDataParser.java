package p226W5;

import android.graphics.PointF;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p176R5.CubicCurveData;
import p196T5.ShapeData;
import p236X5.JsonReader;
import p246Y5.MiscUtils;

/* JADX INFO: renamed from: W5.H, reason: use source file name */
/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {

    /* JADX INFO: renamed from: a */
    public static final ShapeDataParser f11753a = new ShapeDataParser();

    /* JADX INFO: renamed from: b */
    public static final JsonReader.a f11754b = JsonReader.a.m13549a("c", "v", IntegerTokenConverter.CONVERTER_KEY, "o");

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ShapeData mo13037a(JsonReader jsonReader, float f10) {
        if (jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo13540i();
        }
        jsonReader.mo13543m();
        List<PointF> listM13102f = null;
        List<PointF> listM13102f2 = null;
        List<PointF> listM13102f3 = null;
        boolean zMo13547v = false;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11754b);
            if (iMo13536R == 0) {
                zMo13547v = jsonReader.mo13547v();
            } else if (iMo13536R == 1) {
                listM13102f = JsonUtils.m13102f(jsonReader, f10);
            } else if (iMo13536R == 2) {
                listM13102f2 = JsonUtils.m13102f(jsonReader, f10);
            } else if (iMo13536R != 3) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                listM13102f3 = JsonUtils.m13102f(jsonReader, f10);
            }
        }
        jsonReader.mo13541k();
        if (jsonReader.mo13533K() == JsonReader.b.END_ARRAY) {
            jsonReader.mo13544n();
        }
        if (listM13102f == null || listM13102f2 == null || listM13102f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM13102f.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
        }
        int size = listM13102f.size();
        PointF pointF = listM13102f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listM13102f.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m13850a(listM13102f.get(i11), listM13102f3.get(i11)), MiscUtils.m13850a(pointF2, listM13102f2.get(i10)), pointF2));
        }
        if (zMo13547v) {
            PointF pointF3 = listM13102f.get(0);
            int i12 = size - 1;
            arrayList.add(new CubicCurveData(MiscUtils.m13850a(listM13102f.get(i12), listM13102f3.get(i12)), MiscUtils.m13850a(pointF3, listM13102f2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zMo13547v, arrayList);
    }
}
