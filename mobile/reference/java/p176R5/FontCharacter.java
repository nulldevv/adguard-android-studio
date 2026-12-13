package p176R5;

import androidx.annotation.RestrictTo;
import java.util.List;
import p196T5.ShapeGroup;

/* JADX INFO: renamed from: R5.d, reason: use source file name */
/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FontCharacter {

    /* JADX INFO: renamed from: a */
    public final List<ShapeGroup> f8871a;

    /* JADX INFO: renamed from: b */
    public final char f8872b;

    /* JADX INFO: renamed from: c */
    public final double f8873c;

    /* JADX INFO: renamed from: d */
    public final double f8874d;

    /* JADX INFO: renamed from: e */
    public final String f8875e;

    /* JADX INFO: renamed from: f */
    public final String f8876f;

    public FontCharacter(List<ShapeGroup> list, char c10, double d10, double d11, String str, String str2) {
        this.f8871a = list;
        this.f8872b = c10;
        this.f8873c = d10;
        this.f8874d = d11;
        this.f8875e = str;
        this.f8876f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m10347c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List<ShapeGroup> m10348a() {
        return this.f8871a;
    }

    /* JADX INFO: renamed from: b */
    public double m10349b() {
        return this.f8874d;
    }

    public int hashCode() {
        return m10347c(this.f8872b, this.f8876f, this.f8875e);
    }
}
