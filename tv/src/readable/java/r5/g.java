package r5;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/** StringUtils.java */
public final class g {
    private g() {}

    public static final Charset a = Charset.defaultCharset();
    public static final Charset b = Charset.forName("SJIS");
    public static final Charset c;
    public static final Charset d;
    public static final boolean e;

    static {
        Charset charset;
        try {
            charset = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unsupportedCharsetException) {
            charset = null;
        }

        c = charset;
        Charset charset2 = Charset.forName("EUC_JP");
        d = charset2;
        Charset charset3 = b;
        charset = a;
        boolean flag;
        if (!charset3.equals(charset) && !charset2.equals(charset)) {
            flag = false;
        } else {
            flag = true;
        }

        e = flag;
    }
}
