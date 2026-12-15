package androidx.core.net;

import android.net.Uri;

public final class UriCompat {
    private UriCompat() {
    }

    public static String toSafeString(Uri uri) {
        String host;
        String scheme = uri.getScheme();
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        host = schemeSpecificPart;
        label74:
        if (scheme != null) {
            if (scheme.equalsIgnoreCase("tel")
                || scheme.equalsIgnoreCase("sip")
                || scheme.equalsIgnoreCase("sms")
                || scheme.equalsIgnoreCase("smsto")
                || scheme.equalsIgnoreCase("mailto")
                || scheme.equalsIgnoreCase("nfc")) {
                StringBuilder builder = new StringBuilder(64);
                builder.append(scheme);
                builder.append(':');
                if (schemeSpecificPart != null) {
                    for (int index = 0; index < schemeSpecificPart.length(); index++) {
                        char character = schemeSpecificPart.charAt(index);
                        if (character != '-' && character != '@' && character != '.') {
                            builder.append('x');
                        } else {
                            builder.append(character);
                        }
                    }
                }

                return builder.toString();
            }

            if (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https") && !scheme.equalsIgnoreCase("ftp")) {
                host = schemeSpecificPart;
                if (!scheme.equalsIgnoreCase("rtsp")) {
                    break label74;
                }
            }

            StringBuilder builder2 = new StringBuilder();
            builder2.append("//");
            host = uri.getHost();
            schemeSpecificPart = "";
            if (host != null) {
                host = uri.getHost();
            } else {
                host = "";
            }

            builder2.append(host);
            host = schemeSpecificPart;
            if (uri.getPort() != -1) {
                StringBuilder builder3 = new StringBuilder();
                builder3.append(":");
                builder3.append(uri.getPort());
                host = builder3.toString();
            }

            builder2.append(host);
            builder2.append("/...");
            host = builder2.toString();
        }

        StringBuilder builder4 = new StringBuilder(64);
        if (scheme != null) {
            builder4.append(scheme);
            builder4.append(':');
        }

        if (host != null) {
            builder4.append(host);
        }

        return builder4.toString();
    }
}
