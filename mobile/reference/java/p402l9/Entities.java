package p402l9;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import org.jsoup.parser.CharacterReader;
import p380j9.Validate;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.i, reason: use source file name */
/* JADX INFO: compiled from: Entities.java */
/* JADX INFO: loaded from: classes3.dex */
public class Entities {

    /* JADX INFO: renamed from: a */
    public static final char[] f37145a = {CoreConstants.COMMA_CHAR, ';'};

    /* JADX INFO: renamed from: b */
    public static final HashMap<String, String> f37146b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static final Document2.a f37147c = new Document2.a();

    /* JADX INFO: renamed from: l9.i$a */
    /* JADX INFO: compiled from: Entities.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37148a;

        static {
            int[] iArr = new int[b.values().length];
            f37148a = iArr;
            try {
                iArr[b.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37148a[b.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: l9.i$b */
    /* JADX INFO: compiled from: Entities.java */
    public enum b {
        ascii,
        utf,
        fallback;

        public static b byName(String str) {
            if (str.equals("US-ASCII")) {
                return ascii;
            }
            return str.startsWith("UTF-") ? utf : fallback;
        }
    }

    /* JADX INFO: renamed from: l9.i$c */
    /* JADX INFO: compiled from: Entities.java */
    public enum c {
        xhtml(EntitiesData.f37149a, 4),
        base(EntitiesData.f37150b, 106),
        extended(EntitiesData.f37151c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        c(String str, int i10) {
            Entities.m34798h(this, str, i10);
        }

        private int size() {
            return this.nameKeys.length;
        }

        public int codepointForName(String str) {
            int iBinarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        public String nameForCodepoint(int i10) {
            int iBinarySearch = Arrays.binarySearch(this.codeKeys, i10);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i11 = iBinarySearch + 1;
                if (this.codeKeys[i11] == i10) {
                    return strArr[i11];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m34792b(Appendable appendable, c cVar, int i10) throws IOException {
        String strNameForCodepoint = cVar.nameForCodepoint(i10);
        if ("".equals(strNameForCodepoint)) {
            appendable.append("&#x").append(Integer.toHexString(i10)).append(';');
        } else {
            appendable.append('&').append(strNameForCodepoint).append(';');
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m34793c(b bVar, char c10, CharsetEncoder charsetEncoder) {
        int i10 = a.f37148a[bVar.ordinal()];
        if (i10 == 1) {
            return c10 < 128;
        }
        if (i10 != 2) {
            return charsetEncoder.canEncode(c10);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static int m34794d(String str, int[] iArr) {
        String str2 = f37146b.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iCodepointForName = c.extended.codepointForName(str);
        if (iCodepointForName == -1) {
            return 0;
        }
        iArr[0] = iCodepointForName;
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX INFO: renamed from: e */
    public static void m34795e(Appendable appendable, String str, Document2.a aVar, boolean z9, boolean z10, boolean z11) {
        String str2;
        char c10;
        c cVarM34728f = aVar.m34728f();
        CharsetEncoder charsetEncoderM34727e = aVar.m34727e();
        b bVar = aVar.f37130k;
        int length = str.length();
        int iCharCount = 0;
        boolean z12 = false;
        boolean z13 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z10) {
                if (!StringUtil2.m34199i(iCodePointAt)) {
                    z13 = false;
                    z12 = true;
                    if (iCodePointAt < 65536) {
                        c10 = (char) iCodePointAt;
                        if (c10 != '\"') {
                            if (c10 != '&') {
                                appendable.append("&amp;");
                            } else if (c10 != '<') {
                                if (c10 != '>') {
                                    if (c10 != 160) {
                                        if (m34793c(bVar, c10, charsetEncoderM34727e)) {
                                            appendable.append(c10);
                                        } else {
                                            m34792b(appendable, cVarM34728f, iCodePointAt);
                                        }
                                    } else if (cVarM34728f != c.xhtml) {
                                        appendable.append("&nbsp;");
                                    } else {
                                        appendable.append("&#xa0;");
                                    }
                                } else if (z9) {
                                    appendable.append(c10);
                                } else {
                                    appendable.append("&gt;");
                                }
                            } else if (z9) {
                                appendable.append("&lt;");
                            } else {
                                appendable.append("&lt;");
                            }
                        } else if (z9) {
                            appendable.append("&quot;");
                        } else {
                            appendable.append(c10);
                        }
                    } else {
                        str2 = new String(Character.toChars(iCodePointAt));
                        if (charsetEncoderM34727e.canEncode(str2)) {
                            appendable.append(str2);
                        } else {
                            m34792b(appendable, cVarM34728f, iCodePointAt);
                        }
                    }
                } else if ((!z11 || z12) && !z13) {
                    appendable.append(' ');
                    z13 = true;
                }
            } else if (iCodePointAt < 65536) {
                c10 = (char) iCodePointAt;
                if (c10 != '\"') {
                    if (c10 != '&') {
                        appendable.append("&amp;");
                    } else if (c10 != '<') {
                        if (c10 != '>') {
                            if (c10 != 160) {
                                if (m34793c(bVar, c10, charsetEncoderM34727e)) {
                                    appendable.append(c10);
                                } else {
                                    m34792b(appendable, cVarM34728f, iCodePointAt);
                                }
                            } else if (cVarM34728f != c.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z9) {
                            appendable.append("&gt;");
                        } else {
                            appendable.append(c10);
                        }
                    } else if (z9 || cVarM34728f == c.xhtml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c10);
                    }
                } else if (z9) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c10);
                }
            } else {
                str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderM34727e.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    m34792b(appendable, cVarM34728f, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m34796f(String str) {
        return c.base.codepointForName(str) != -1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m34797g(String str) {
        return c.extended.codepointForName(str) != -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m34798h(c cVar, String str, int i10) {
        int i11;
        cVar.nameKeys = new String[i10];
        cVar.codeVals = new int[i10];
        cVar.codeKeys = new int[i10];
        cVar.nameVals = new String[i10];
        CharacterReader characterReader = new CharacterReader(str);
        int i12 = 0;
        while (!characterReader.m36899t()) {
            String strM36892m = characterReader.m36892m('=');
            characterReader.m36881a();
            int i13 = Integer.parseInt(characterReader.m36894o(f37145a), 36);
            char cM36898s = characterReader.m36898s();
            characterReader.m36881a();
            if (cM36898s == ',') {
                i11 = Integer.parseInt(characterReader.m36892m(';'), 36);
                characterReader.m36881a();
            } else {
                i11 = -1;
            }
            int i14 = Integer.parseInt(characterReader.m36892m('&'), 36);
            characterReader.m36881a();
            cVar.nameKeys[i12] = strM36892m;
            cVar.codeVals[i12] = i13;
            cVar.codeKeys[i14] = i13;
            cVar.nameVals[i14] = strM36892m;
            if (i11 != -1) {
                f37146b.put(strM36892m, new String(new int[]{i13, i11}, 0, 2));
            }
            i12++;
        }
        Validate.m33215e(i12 == i10, "Unexpected count of entities loaded");
    }
}
