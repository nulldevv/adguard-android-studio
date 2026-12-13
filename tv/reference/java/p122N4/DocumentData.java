package p122N4;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: N4.b, reason: use source file name */
/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {

    /* JADX INFO: renamed from: a */
    public String f3804a;

    /* JADX INFO: renamed from: b */
    public String f3805b;

    /* JADX INFO: renamed from: c */
    public float f3806c;

    /* JADX INFO: renamed from: d */
    public a f3807d;

    /* JADX INFO: renamed from: e */
    public int f3808e;

    /* JADX INFO: renamed from: f */
    public float f3809f;

    /* JADX INFO: renamed from: g */
    public float f3810g;

    /* JADX INFO: renamed from: h */
    @ColorInt
    public int f3811h;

    /* JADX INFO: renamed from: i */
    @ColorInt
    public int f3812i;

    /* JADX INFO: renamed from: j */
    public float f3813j;

    /* JADX INFO: renamed from: k */
    public boolean f3814k;

    /* JADX INFO: renamed from: N4.b$a */
    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f9, a aVar, int i9, float f10, float f11, @ColorInt int i10, @ColorInt int i11, float f12, boolean z9) {
        m4546a(str, str2, f9, aVar, i9, f10, f11, i10, i11, f12, z9);
    }

    /* JADX INFO: renamed from: a */
    public void m4546a(String str, String str2, float f9, a aVar, int i9, float f10, float f11, @ColorInt int i10, @ColorInt int i11, float f12, boolean z9) {
        this.f3804a = str;
        this.f3805b = str2;
        this.f3806c = f9;
        this.f3807d = aVar;
        this.f3808e = i9;
        this.f3809f = f10;
        this.f3810g = f11;
        this.f3811h = i10;
        this.f3812i = i11;
        this.f3813j = f12;
        this.f3814k = z9;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f3804a.hashCode() * 31) + this.f3805b.hashCode()) * 31) + this.f3806c)) * 31) + this.f3807d.ordinal()) * 31) + this.f3808e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f3809f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f3811h;
    }

    public DocumentData() {
    }
}
