package p226W5;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p196T5.GradientColor;
import p236X5.JsonReader;
import p246Y5.MiscUtils;

/* JADX INFO: renamed from: W5.o, reason: use source file name */
/* JADX INFO: compiled from: GradientColorParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColorParser implements ValueParser<GradientColor> {

    /* JADX INFO: renamed from: a */
    public int f11789a;

    public GradientColorParser(int i10) {
        this.f11789a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m13089e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i13] = f10;
                i11++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i13] = f11;
                i12++;
            } else {
                fArr3[i13] = f10;
                i11++;
                i12++;
                i10++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }

    /* JADX INFO: renamed from: b */
    public final GradientColor m13090b(GradientColor gradientColor, List<Float> list) {
        int i10 = this.f11789a * 4;
        if (list.size() <= i10) {
            return gradientColor;
        }
        float[] fArrM11540b = gradientColor.m11540b();
        int[] iArrM11539a = gradientColor.m11539a();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = list.get(i10).floatValue();
            } else {
                fArr2[i11] = list.get(i10).floatValue();
                i11++;
            }
            i10++;
        }
        float[] fArrM13089e = m13089e(gradientColor.m11540b(), fArr);
        int length = fArrM13089e.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrM13089e[i12];
            int iBinarySearch = Arrays.binarySearch(fArrM11540b, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i12] = m13091c(f10, fArr2[iBinarySearch2], fArrM11540b, iArrM11539a);
            } else {
                iArr[i12] = m13092d(f10, iArrM11539a[iBinarySearch], fArr, fArr2);
            }
        }
        return new GradientColor(fArrM13089e, iArr);
    }

    /* JADX INFO: renamed from: c */
    public final int m13091c(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f12 = fArr[i10];
            if (f12 >= f10 || i10 == fArr.length - 1) {
                int i11 = i10 - 1;
                float f13 = fArr[i11];
                float f14 = (f10 - f13) / (f12 - f13);
                int i12 = iArr[i10];
                int i13 = iArr[i11];
                return Color.argb((int) (f11 * 255.0f), MiscUtils.m13859j(Color.red(i13), Color.red(i12), f14), MiscUtils.m13859j(Color.green(i13), Color.green(i12), f14), MiscUtils.m13859j(Color.blue(i13), Color.blue(i12), f14));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: d */
    public final int m13092d(float f10, int i10, float[] fArr, float[] fArr2) {
        float fM13858i;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 >= f10 || i11 == fArr.length - 1) {
                if (f11 <= f10) {
                    fM13858i = fArr2[i11];
                } else {
                    int i12 = i11 - 1;
                    float f12 = fArr[i12];
                    fM13858i = MiscUtils.m13858i(fArr2[i12], fArr2[i11], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fM13858i * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public GradientColor mo13037a(JsonReader jsonReader, float f10) {
        ArrayList arrayList = new ArrayList();
        boolean z9 = jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo13540i();
        }
        while (jsonReader.mo13545p()) {
            arrayList.add(Float.valueOf((float) jsonReader.mo13535O()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f11789a = 2;
        }
        if (z9) {
            jsonReader.mo13544n();
        }
        if (this.f11789a == -1) {
            this.f11789a = arrayList.size() / 4;
        }
        int i10 = this.f11789a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f11789a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = arrayList.get(i13).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        return m13090b(new GradientColor(fArr, iArr), arrayList);
    }
}
