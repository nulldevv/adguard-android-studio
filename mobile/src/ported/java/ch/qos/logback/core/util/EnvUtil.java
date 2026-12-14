package ch.qos.logback.core.util;

public class EnvUtil {
    private static final java.util.regex.Pattern versionPattern;

    static {
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("^(1\\.)?([0-9]+)");
        versionPattern = pattern;
    }

    private EnvUtil() {}

    public static boolean isAndroidOS() {
        String text = ch.qos.logback.core.util.OptionHelper.getSystemProperty("os.name");
        String text2 = ch.qos.logback.core.util.OptionHelper.getEnv("ANDROID_ROOT");
        String text3 = ch.qos.logback.core.util.OptionHelper.getEnv("ANDROID_DATA");
        if (text == null) {
            return false;
        }
        boolean flag = text.contains((CharSequence) "Linux");
        if (!flag) {
            return false;
        }
        if (text2 == null) {
            return false;
        }
        boolean flag2 = text2.contains((CharSequence) "/system");
        if (!flag2) {
            return false;
        }
        if (text3 == null) {
            return false;
        }
        boolean flag3 = text3.contains((CharSequence) "/data");
        if (!flag3) {
            return false;
        }
        return true;
    }

    public static boolean isJDK5() {
        return ch.qos.logback.core.util.EnvUtil.isJDK_N_OrHigher(5);
    }

    public static boolean isJDK7OrHigher() {
        return ch.qos.logback.core.util.EnvUtil.isJDK_N_OrHigher(7);
    }

    private static boolean isJDK_N_OrHigher(int value) {
        java.util.regex.Pattern pattern = ch.qos.logback.core.util.EnvUtil.versionPattern;
        String text = System.getProperty("java.version", "");
        java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text);
        boolean flag = matcher.find();
        if (!flag) {
            return false;
        }
        String text2 = matcher.group(2);
        int value2 = Integer.parseInt(text2);
        if (value > value2) {
            return false;
        }
        return true;
    }
}
