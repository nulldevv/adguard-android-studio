package p455u5;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.net.SyslogConstants;
import p395o5.Dimension2;

/* JADX INFO: renamed from: u5.l, reason: use source file name */
/* JADX INFO: compiled from: SymbolInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class SymbolInfo {

    /* JADX INFO: renamed from: i */
    public static final SymbolInfo[] f20998i;

    /* JADX INFO: renamed from: j */
    public static SymbolInfo[] f20999j;

    /* JADX INFO: renamed from: a */
    public final boolean f21000a;

    /* JADX INFO: renamed from: b */
    public final int f21001b;

    /* JADX INFO: renamed from: c */
    public final int f21002c;

    /* JADX INFO: renamed from: d */
    public final int f21003d;

    /* JADX INFO: renamed from: e */
    public final int f21004e;

    /* JADX INFO: renamed from: f */
    public final int f21005f;

    /* JADX INFO: renamed from: g */
    public final int f21006g;

    /* JADX INFO: renamed from: h */
    public final int f21007h;

    static {
        SymbolInfo[] symbolInfoArr = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, 114, 48, 18, 18, 4), new SymbolInfo(false, SyslogConstants.LOG_LOCAL2, 56, 20, 20, 4), new SymbolInfo(false, 174, 68, 22, 22, 4), new SymbolInfo(false, 204, 84, 24, 24, 4, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 42), new SymbolInfo(false, 280, SyslogConstants.LOG_ALERT, 14, 14, 16, 140, 56), new SymbolInfo(false, 368, SyslogConstants.LOG_LOCAL2, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, 192, 18, 18, 16, 114, 48), new SymbolInfo(false, 576, 224, 20, 20, 16, SyslogConstants.LOG_LOCAL2, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, 174, 68), new SymbolInfo(false, 816, 336, 24, 24, 16, SyslogConstants.LOG_LOCAL1, 56), new SymbolInfo(false, 1050, 408, 18, 18, 36, 175, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, 163, 62), new DataMatrixSymbolInfo144()};
        f20998i = symbolInfoArr;
        f20999j = symbolInfoArr;
    }

    public SymbolInfo(boolean z9, int i9, int i10, int i11, int i12, int i13) {
        this(z9, i9, i10, i11, i12, i13, i9, i10);
    }

    /* JADX INFO: renamed from: l */
    public static SymbolInfo m25242l(int i9, SymbolShapeHint symbolShapeHint, Dimension2 dimension2, Dimension2 dimension3, boolean z9) {
        for (SymbolInfo symbolInfo : f20999j) {
            if (!(symbolShapeHint == SymbolShapeHint.FORCE_SQUARE && symbolInfo.f21000a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || symbolInfo.f21000a) && ((dimension2 == null || (symbolInfo.m25250j() >= dimension2.m22640b() && symbolInfo.m25249i() >= dimension2.m22639a())) && ((dimension3 == null || (symbolInfo.m25250j() <= dimension3.m22640b() && symbolInfo.m25249i() <= dimension3.m22639a())) && i9 <= symbolInfo.f21001b)))) {
                return symbolInfo;
            }
        }
        if (!z9) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i9);
    }

    /* JADX INFO: renamed from: a */
    public final int m25243a() {
        return this.f21001b;
    }

    /* JADX INFO: renamed from: b */
    public int mo25139b(int i9) {
        return this.f21006g;
    }

    /* JADX INFO: renamed from: c */
    public final int m25244c() {
        return this.f21002c;
    }

    /* JADX INFO: renamed from: d */
    public final int m25245d(int i9) {
        return this.f21007h;
    }

    /* JADX INFO: renamed from: e */
    public final int m25246e() {
        int i9 = this.f21005f;
        int i10 = 1;
        if (i9 != 1) {
            i10 = 2;
            if (i9 != 2 && i9 != 4) {
                if (i9 == 16) {
                    return 4;
                }
                if (i9 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public int mo25140f() {
        return this.f21001b / this.f21006g;
    }

    /* JADX INFO: renamed from: g */
    public final int m25247g() {
        return m25251k() * this.f21004e;
    }

    /* JADX INFO: renamed from: h */
    public final int m25248h() {
        return m25246e() * this.f21003d;
    }

    /* JADX INFO: renamed from: i */
    public final int m25249i() {
        return m25247g() + (m25251k() * 2);
    }

    /* JADX INFO: renamed from: j */
    public final int m25250j() {
        return m25248h() + (m25246e() * 2);
    }

    /* JADX INFO: renamed from: k */
    public final int m25251k() {
        int i9 = this.f21005f;
        if (i9 == 1 || i9 == 2) {
            return 1;
        }
        if (i9 == 4) {
            return 2;
        }
        if (i9 == 16) {
            return 4;
        }
        if (i9 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21000a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f21003d);
        sb.append('x');
        sb.append(this.f21004e);
        sb.append(", symbol size ");
        sb.append(m25250j());
        sb.append('x');
        sb.append(m25249i());
        sb.append(", symbol data size ");
        sb.append(m25248h());
        sb.append('x');
        sb.append(m25247g());
        sb.append(", codewords ");
        sb.append(this.f21001b);
        sb.append('+');
        sb.append(this.f21002c);
        return sb.toString();
    }

    public SymbolInfo(boolean z9, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f21000a = z9;
        this.f21001b = i9;
        this.f21002c = i10;
        this.f21003d = i11;
        this.f21004e = i12;
        this.f21005f = i13;
        this.f21006g = i14;
        this.f21007h = i15;
    }
}
