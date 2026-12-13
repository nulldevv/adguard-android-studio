package p167S4;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p140P4.GradientColor;
import p176T4.JsonReader;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: S4.o, reason: use source file name */
/* JADX INFO: compiled from: GradientColorParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColorParser implements ValueParser<GradientColor> {

    /* JADX INFO: renamed from: a */
    public int f5308a;

    public GradientColorParser(int i9) {
        this.f5308a = i9;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m6097e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            float f9 = i10 < fArr.length ? fArr[i10] : Float.NaN;
            float f10 = i11 < fArr2.length ? fArr2[i11] : Float.NaN;
            if (Float.isNaN(f10) || f9 < f10) {
                fArr3[i12] = f9;
                i10++;
            } else if (Float.isNaN(f9) || f10 < f9) {
                fArr3[i12] = f10;
                i11++;
            } else {
                fArr3[i12] = f9;
                i10++;
                i11++;
                i9++;
            }
        }
        return i9 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i9);
    }

    /* JADX INFO: renamed from: b */
    public final GradientColor m6098b(GradientColor gradientColor, List<Float> list) {
        int i9 = this.f5308a * 4;
        if (list.size() <= i9) {
            return gradientColor;
        }
        float[] fArrM5137b = gradientColor.m5137b();
        int[] iArrM5136a = gradientColor.m5136a();
        int size = (list.size() - i9) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i10 = 0;
        while (i9 < list.size()) {
            if (i9 % 2 == 0) {
                fArr[i10] = list.get(i9).floatValue();
            } else {
                fArr2[i10] = list.get(i9).floatValue();
                i10++;
            }
            i9++;
        }
        float[] fArrM6097e = m6097e(gradientColor.m5137b(), fArr);
        int length = fArrM6097e.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            float f9 = fArrM6097e[i11];
            int iBinarySearch = Arrays.binarySearch(fArrM5137b, f9);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f9);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i11] = m6099c(f9, fArr2[iBinarySearch2], fArrM5137b, iArrM5136a);
            } else {
                iArr[i11] = m6100d(f9, iArrM5136a[iBinarySearch], fArr, fArr2);
            }
        }
        return new GradientColor(fArrM6097e, iArr);
    }

    /* JADX INFO: renamed from: c */
    public final int m6099c(float f9, float f10, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f9 == fArr[0]) {
            return iArr[0];
        }
        for (int i9 = 1; i9 < fArr.length; i9++) {
            float f11 = fArr[i9];
            if (f11 >= f9 || i9 == fArr.length - 1) {
                int i10 = i9 - 1;
                float f12 = fArr[i10];
                float f13 = (f9 - f12) / (f11 - f12);
                int i11 = iArr[i9];
                int i12 = iArr[i10];
                return Color.argb((int) (f10 * 255.0f), MiscUtils.m6568j(Color.red(i12), Color.red(i11), f13), MiscUtils.m6568j(Color.green(i12), Color.green(i11), f13), MiscUtils.m6568j(Color.blue(i12), Color.blue(i11), f13));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: d */
    public final int m6100d(float f9, int i9, float[] fArr, float[] fArr2) {
        float fM6567i;
        if (fArr2.length < 2 || f9 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f10 = fArr[i10];
            if (f10 >= f9 || i10 == fArr.length - 1) {
                if (f10 <= f9) {
                    fM6567i = fArr2[i10];
                } else {
                    int i11 = i10 - 1;
                    float f11 = fArr[i11];
                    fM6567i = MiscUtils.m6567i(fArr2[i11], fArr2[i10], (f9 - f11) / (f10 - f11));
                }
                return Color.argb((int) (fM6567i * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public GradientColor mo6045a(JsonReader jsonReader, float f9) {
        ArrayList arrayList = new ArrayList();
        boolean z9 = jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo6358i();
        }
        while (jsonReader.mo6362o()) {
            arrayList.add(Float.valueOf((float) jsonReader.mo6352O()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f5308a = 2;
        }
        if (z9) {
            jsonReader.mo6361m();
        }
        if (this.f5308a == -1) {
            this.f5308a = arrayList.size() / 4;
        }
        int i9 = this.f5308a;
        float[] fArr = new float[i9];
        int[] iArr = new int[i9];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f5308a * 4; i12++) {
            int i13 = i12 / 4;
            double dFloatValue = arrayList.get(i12).floatValue();
            int i14 = i12 % 4;
            if (i14 != 0) {
                if (i14 == 1) {
                    i10 = (int) (dFloatValue * 255.0d);
                } else if (i14 == 2) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i14 == 3) {
                    iArr[i13] = Color.argb(255, i10, i11, (int) (dFloatValue * 255.0d));
                }
            } else if (i13 > 0) {
                float f10 = (float) dFloatValue;
                if (fArr[i13 - 1] >= f10) {
                    fArr[i13] = f10 + 0.01f;
                } else {
                    fArr[i13] = (float) dFloatValue;
                }
            } else {
                fArr[i13] = (float) dFloatValue;
            }
        }
        return m6098b(new GradientColor(fArr, iArr), arrayList);
    }
}
