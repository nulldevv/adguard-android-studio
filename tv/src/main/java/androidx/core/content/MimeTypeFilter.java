package androidx.core.content;

import java.util.ArrayList;

public final class MimeTypeFilter {
    private MimeTypeFilter() {
    }

    public static String matches(String text, String[] strings) {
        if (text == null) {
            return null;
        } else {
            String[] strings2 = text.split("/");

            for (String text2 : strings) {
                if (mimeTypeAgainstFilter(strings2, text2.split("/"))) {
                    return text2;
                }
            }

            return null;
        }
    }

    public static String matches(String[] strings, String text) {
        if (strings == null) {
            return null;
        } else {
            String[] strings2 = text.split("/");

            for (String text2 : strings) {
                if (mimeTypeAgainstFilter(text2.split("/"), strings2)) {
                    return text2;
                }
            }

            return null;
        }
    }

    public static boolean matches(String text, String text2) {
        return text == null ? false : mimeTypeAgainstFilter(text.split("/"), text2.split("/"));
    }

    public static String[] matchesMany(String[] strings, String text) {
        int number = 0;
        if (strings == null) {
            return new String[0];
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strings2 = text.split("/");

            for (int index = strings.length; number < index; number++) {
                String text2 = strings[number];
                if (mimeTypeAgainstFilter(text2.split("/"), strings2)) {
                    arrayList.add(text2);
                }
            }

            return (String[])arrayList.toArray(new String[arrayList.size()]);
        }
    }

    private static boolean mimeTypeAgainstFilter(String[] strings, String[] strings2) {
        if (strings2.length == 2) {
            if (!strings2[0].isEmpty() && !strings2[1].isEmpty()) {
                if (strings.length != 2) {
                    return false;
                } else {
                    return !"*".equals(strings2[0]) && !strings2[0].equals(strings[0]) ? false : "*".equals(strings2[1]) || strings2[1].equals(strings[1]);
                }
            } else {
                throw new IllegalArgumentException("Ill-formatted MIME type filter. Type or subtype empty.");
            }
        } else {
            throw new IllegalArgumentException("Ill-formatted MIME type filter. Must be type/subtype.");
        }
    }
}
