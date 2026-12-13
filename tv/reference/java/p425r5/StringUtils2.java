package p425r5;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: renamed from: r5.g, reason: use source file name */
/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class StringUtils2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f20112a = Charset.defaultCharset();

    /* JADX INFO: renamed from: b */
    public static final Charset f20113b = Charset.forName("SJIS");

    /* JADX INFO: renamed from: c */
    public static final Charset f20114c;

    /* JADX INFO: renamed from: d */
    public static final Charset f20115d;

    /* JADX INFO: renamed from: e */
    public static final boolean f20116e;

    static {
        Charset charsetForName;
        try {
            charsetForName = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f20114c = charsetForName;
        Charset charsetForName2 = Charset.forName("EUC_JP");
        f20115d = charsetForName2;
        Charset charset = f20113b;
        Charset charset2 = f20112a;
        f20116e = charset.equals(charset2) || charsetForName2.equals(charset2);
    }
}
