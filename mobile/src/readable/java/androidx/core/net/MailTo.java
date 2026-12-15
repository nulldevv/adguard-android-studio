package androidx.core.net;

import android.net.Uri;
import androidx.core.util.Preconditions;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class MailTo {
    private static final String BCC = "bcc";
    private static final String BODY = "body";
    private static final String CC = "cc";
    private static final String MAILTO = "mailto";
    public static final String MAILTO_SCHEME = "mailto:";
    private static final String SUBJECT = "subject";
    private static final String TO = "to";
    private HashMap mHeaders = new HashMap();

    private MailTo() {
    }

    public static boolean isMailTo(Uri uri) {
        boolean flag = uri != null && "mailto".equals(uri.getScheme());

        return flag;
    }

    public static boolean isMailTo(String text) {
        boolean flag = text != null && text.startsWith("mailto:");

        return flag;
    }

    public static MailTo parse(Uri uri) {
        return parse(uri.toString());
    }

    public static MailTo parse(String text) {
        Preconditions.checkNotNull(text);
        if (!isMailTo(text)) {
            throw new ParseException("Not a mailto scheme");
        } else {
            int number = text.indexOf(35);
            String text2 = text;
            if (number != -1) {
                text2 = text.substring(0, number);
            }

            number = text2.indexOf(63);
            if (number == -1) {
                text = Uri.decode(text2.substring(7));
                text2 = null;
            } else {
                text = Uri.decode(text2.substring(7, number));
                text2 = text2.substring(number + 1);
            }

            MailTo mailTo = new MailTo();
            if (text2 != null) {
                String[] strings = text2.split("&");
                int number2 = strings.length;

                for (int index = 0; index < number2; index++) {
                    String[] strings2 = strings[index].split("=", 2);
                    if (strings2.length != 0) {
                        String text3 = Uri.decode(strings2[0]).toLowerCase(Locale.ROOT);
                        if (strings2.length > 1) {
                            text2 = Uri.decode(strings2[1]);
                        } else {
                            text2 = null;
                        }

                        mailTo.mHeaders.put(text3, text2);
                    }
                }
            }

            String to = mailTo.getTo();
            text2 = text;
            if (to != null) {
                StringBuilder builder = new StringBuilder();
                builder.append(text);
                builder.append(", ");
                builder.append(to);
                text2 = builder.toString();
            }

            mailTo.mHeaders.put("to", text2);
            return mailTo;
        }
    }

    public String getBcc() {
        return (String)this.mHeaders.get("bcc");
    }

    public String getBody() {
        return (String)this.mHeaders.get("body");
    }

    public String getCc() {
        return (String)this.mHeaders.get("cc");
    }

    public Map getHeaders() {
        return this.mHeaders;
    }

    public String getSubject() {
        return (String)this.mHeaders.get("subject");
    }

    public String getTo() {
        return (String)this.mHeaders.get("to");
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("mailto:");
        builder.append('?');

        for (Object elementOfvar2 : this.mHeaders.entrySet()) {
            Entry entry = (Entry) elementOfvar2;
            builder.append(Uri.encode((String)entry.getKey()));
            builder.append('=');
            builder.append(Uri.encode((String)entry.getValue()));
            builder.append('&');
        }

        return builder.toString();
    }
}
