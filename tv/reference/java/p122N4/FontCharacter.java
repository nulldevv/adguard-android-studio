package p122N4;

import androidx.annotation.RestrictTo;
import java.util.List;
import p140P4.ShapeGroup;

/* JADX INFO: renamed from: N4.d, reason: use source file name */
/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FontCharacter {

    /* JADX INFO: renamed from: a */
    public final List<ShapeGroup> f3820a;

    /* JADX INFO: renamed from: b */
    public final char f3821b;

    /* JADX INFO: renamed from: c */
    public final double f3822c;

    /* JADX INFO: renamed from: d */
    public final double f3823d;

    /* JADX INFO: renamed from: e */
    public final String f3824e;

    /* JADX INFO: renamed from: f */
    public final String f3825f;

    public FontCharacter(List<ShapeGroup> list, char c9, double d9, double d10, String str, String str2) {
        this.f3820a = list;
        this.f3821b = c9;
        this.f3822c = d9;
        this.f3823d = d10;
        this.f3824e = str;
        this.f3825f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m4551c(char c9, String str, String str2) {
        return (((c9 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List<ShapeGroup> m4552a() {
        return this.f3820a;
    }

    /* JADX INFO: renamed from: b */
    public double m4553b() {
        return this.f3823d;
    }

    public int hashCode() {
        return m4551c(this.f3821b, this.f3825f, this.f3824e);
    }
}
