package ch.qos.logback.core.helpers;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class Transform {
    private static final String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    private static final String CDATA_END = "]]>";
    private static final int CDATA_END_LEN = 3;
    private static final String CDATA_PSEUDO_END = "]]&gt;";
    private static final String CDATA_START = "<![CDATA[";
    private static final Pattern UNSAFE_XML_CHARS = Pattern.compile("[\u0000-\b\u000b\f\u000e-\u001f<>&'\"]");

    public static void appendEscapingCDATA(StringBuilder sb, String str) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(CDATA_END);
        if (iIndexOf < 0) {
            sb.append(str);
            return;
        }
        int i9 = 0;
        while (iIndexOf > -1) {
            sb.append(str.substring(i9, iIndexOf));
            sb.append(CDATA_EMBEDED_END);
            i9 = CDATA_END_LEN + iIndexOf;
            if (i9 >= str.length()) {
                return;
            } else {
                iIndexOf = str.indexOf(CDATA_END, i9);
            }
        }
        sb.append(str.substring(i9));
    }

    public static String escapeTags(String str) {
        return (str == null || str.length() == 0 || !UNSAFE_XML_CHARS.matcher(str).find()) ? str : escapeTags(new StringBuffer(str));
    }

    public static String escapeTags(StringBuffer stringBuffer) {
        int i9;
        String str;
        for (int i10 = 0; i10 < stringBuffer.length(); i10++) {
            char cCharAt = stringBuffer.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                if (cCharAt == '\"') {
                    i9 = i10 + 1;
                    str = "&quot;";
                } else if (cCharAt == '<') {
                    i9 = i10 + 1;
                    str = "&lt;";
                } else if (cCharAt == '>') {
                    i9 = i10 + 1;
                    str = "&gt;";
                } else if (cCharAt == '&') {
                    i9 = i10 + 1;
                    str = "&amp;";
                } else if (cCharAt == '\'') {
                    i9 = i10 + 1;
                    str = "&#39;";
                } else if (cCharAt < ' ') {
                    i9 = i10 + 1;
                    str = "�";
                }
                stringBuffer.replace(i10, i9, str);
            }
        }
        return stringBuffer.toString();
    }
}
