package p176R5;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: R5.b, reason: use source file name */
/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {

    /* JADX INFO: renamed from: a */
    public String f8855a;

    /* JADX INFO: renamed from: b */
    public String f8856b;

    /* JADX INFO: renamed from: c */
    public float f8857c;

    /* JADX INFO: renamed from: d */
    public a f8858d;

    /* JADX INFO: renamed from: e */
    public int f8859e;

    /* JADX INFO: renamed from: f */
    public float f8860f;

    /* JADX INFO: renamed from: g */
    public float f8861g;

    /* JADX INFO: renamed from: h */
    @ColorInt
    public int f8862h;

    /* JADX INFO: renamed from: i */
    @ColorInt
    public int f8863i;

    /* JADX INFO: renamed from: j */
    public float f8864j;

    /* JADX INFO: renamed from: k */
    public boolean f8865k;

    /* JADX INFO: renamed from: R5.b$a */
    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f10, a aVar, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z9) {
        m10342a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z9);
    }

    /* JADX INFO: renamed from: a */
    public void m10342a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z9) {
        this.f8855a = str;
        this.f8856b = str2;
        this.f8857c = f10;
        this.f8858d = aVar;
        this.f8859e = i10;
        this.f8860f = f11;
        this.f8861g = f12;
        this.f8862h = i11;
        this.f8863i = i12;
        this.f8864j = f13;
        this.f8865k = z9;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f8855a.hashCode() * 31) + this.f8856b.hashCode()) * 31) + this.f8857c)) * 31) + this.f8858d.ordinal()) * 31) + this.f8859e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f8860f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f8862h;
    }

    public DocumentData() {
    }
}
