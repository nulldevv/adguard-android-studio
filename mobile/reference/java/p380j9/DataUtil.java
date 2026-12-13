package p380j9;

import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.parser.C9907g;
import p369i9.UncheckedIOException;
import p391k9.ConstrainableInputStream;
import p391k9.StringUtil2;
import p402l9.Comment;
import p402l9.Document2;
import p402l9.Element;
import p402l9.Node3;
import p402l9.XmlDeclaration;

/* JADX INFO: renamed from: j9.b, reason: use source file name */
/* JADX INFO: compiled from: DataUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DataUtil {

    /* JADX INFO: renamed from: a */
    public static final Pattern f36108a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* JADX INFO: renamed from: b */
    public static final char[] f36109b = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: j9.b$a */
    /* JADX INFO: compiled from: DataUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f36110a;

        /* JADX INFO: renamed from: b */
        public final boolean f36111b;

        public a(String str, boolean z9) {
            this.f36110a = str;
            this.f36111b = z9;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33171a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m33172b(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        byte b10 = bArr[0];
        if ((b10 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b10 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return new a("UTF-32", false);
        }
        if ((b10 == -2 && bArr[1] == -1) || (b10 == -1 && bArr[1] == -2)) {
            return new a("UTF-16", false);
        }
        if (b10 == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return new a("UTF-8", true);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static ByteBuffer m33173c() {
        return ByteBuffer.allocate(0);
    }

    /* JADX INFO: renamed from: d */
    public static String m33174d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f36108a.matcher(str);
        if (matcher.find()) {
            return m33178h(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m33175e() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        Random random = new Random();
        for (int i10 = 0; i10 < 32; i10++) {
            char[] cArr = f36109b;
            sbM34192b.append(cArr[random.nextInt(cArr.length)]);
        }
        return StringUtil2.m34204n(sbM34192b);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX INFO: renamed from: f */
    public static Document2 m33176f(InputStream inputStream, String str, String str2, C9907g c9907g) throws IOException {
        XmlDeclaration xmlDeclarationM34696U;
        if (inputStream == null) {
            return new Document2(str2);
        }
        ConstrainableInputStream constrainableInputStreamM34184p = ConstrainableInputStream.m34184p(inputStream, 32768, 0);
        constrainableInputStreamM34184p.mark(32768);
        ByteBuffer byteBufferM33177g = m33177g(constrainableInputStreamM34184p, 5119);
        boolean z9 = constrainableInputStreamM34184p.read() == -1;
        constrainableInputStreamM34184p.reset();
        a aVarM33172b = m33172b(byteBufferM33177g);
        String strReplaceAll = aVarM33172b != null ? aVarM33172b.f36110a : str;
        Document2 document2M36991c = null;
        if (strReplaceAll == null) {
            try {
                CharBuffer charBufferDecode = Charset.forName("UTF-8").decode(byteBufferM33177g);
                Document2 document2M36991c2 = charBufferDecode.hasArray() ? c9907g.m36991c(new CharArrayReader(charBufferDecode.array()), str2) : c9907g.m36992d(charBufferDecode.toString(), str2);
                String strMo34701c = null;
                for (Element element : document2M36991c2.m34749E0("meta[http-equiv=content-type], meta[charset]")) {
                    if (element.mo34705p("http-equiv")) {
                        strMo34701c = m33174d(element.mo34701c("content"));
                    }
                    if (strMo34701c == null && element.mo34705p("charset")) {
                        strMo34701c = element.mo34701c("charset");
                    }
                    if (strMo34701c != null) {
                        break;
                    }
                }
                if (strMo34701c == null && document2M36991c2.mo34703i() > 0) {
                    Node3 node3M34820h = document2M36991c2.m34820h(0);
                    if (node3M34820h instanceof XmlDeclaration) {
                        xmlDeclarationM34696U = (XmlDeclaration) node3M34820h;
                    } else if (node3M34820h instanceof Comment) {
                        Comment comment = (Comment) node3M34820h;
                        if (comment.m34699Y()) {
                            xmlDeclarationM34696U = comment.m34696U();
                        } else {
                            xmlDeclarationM34696U = null;
                        }
                    } else {
                        xmlDeclarationM34696U = null;
                    }
                    if (xmlDeclarationM34696U != null && xmlDeclarationM34696U.m34833W().equalsIgnoreCase("xml")) {
                        strMo34701c = xmlDeclarationM34696U.mo34701c("encoding");
                    }
                }
                String strM33178h = m33178h(strMo34701c);
                if (strM33178h != null && !strM33178h.equalsIgnoreCase("UTF-8")) {
                    strReplaceAll = strM33178h.trim().replaceAll("[\"']", "");
                } else if (z9) {
                    document2M36991c = document2M36991c2;
                }
            } catch (UncheckedIOException e10) {
                throw e10.m29973a();
            }
        } else {
            Validate.m33219i(strReplaceAll, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (document2M36991c == null) {
            if (strReplaceAll == null) {
                strReplaceAll = "UTF-8";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(constrainableInputStreamM34184p, strReplaceAll), 32768);
            if (aVarM33172b != null && aVarM33172b.f36111b) {
                Validate.m33214d(bufferedReader.skip(1L) == 1);
            }
            try {
                document2M36991c = c9907g.m36991c(bufferedReader, str2);
                Charset charsetForName = Charset.forName(strReplaceAll);
                document2M36991c.m34714R0().m34725c(charsetForName);
                if (!charsetForName.canEncode()) {
                    document2M36991c.m34709M0(Charset.forName("UTF-8"));
                }
            } catch (UncheckedIOException e11) {
                throw e11.m29973a();
            }
        }
        constrainableInputStreamM34184p.close();
        return document2M36991c;
    }

    /* JADX INFO: renamed from: g */
    public static ByteBuffer m33177g(InputStream inputStream, int i10) {
        Validate.m33215e(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
        return ConstrainableInputStream.m34184p(inputStream, 32768, i10).m34186i(i10);
    }

    /* JADX INFO: renamed from: h */
    public static String m33178h(String str) {
        if (str != null && str.length() != 0) {
            String strReplaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(strReplaceAll)) {
                    return strReplaceAll;
                }
                String upperCase = strReplaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}
