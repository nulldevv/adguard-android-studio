package ch.qos.logback.classic;

public final class Level implements java.io.Serializable {
    public static final ch.qos.logback.classic.Level ALL;
    public static final int ALL_INT = -2147483648;
    public static final Integer ALL_INTEGER;
    public static final ch.qos.logback.classic.Level DEBUG;
    public static final int DEBUG_INT = 10000;
    public static final Integer DEBUG_INTEGER;
    public static final ch.qos.logback.classic.Level ERROR;
    public static final int ERROR_INT = 40000;
    public static final Integer ERROR_INTEGER;
    public static final ch.qos.logback.classic.Level INFO;
    public static final int INFO_INT = 20000;
    public static final Integer INFO_INTEGER;
    public static final ch.qos.logback.classic.Level OFF;
    public static final int OFF_INT = 0x7fffffff;
    public static final Integer OFF_INTEGER;
    public static final ch.qos.logback.classic.Level TRACE;
    public static final int TRACE_INT = 5000;
    public static final Integer TRACE_INTEGER;
    public static final ch.qos.logback.classic.Level WARN;
    public static final int WARN_INT = 30000;
    public static final Integer WARN_INTEGER;
    private static final long serialVersionUID = -814092767334282137L;
    public final int levelInt;
    public final String levelStr;

    static {
        Integer integer = Integer.valueOf(0x7fffffff);
        OFF_INTEGER = integer;
        Integer integer2 = Integer.valueOf(40000);
        ERROR_INTEGER = integer2;
        Integer integer3 = Integer.valueOf(30000);
        WARN_INTEGER = integer3;
        Integer integer4 = Integer.valueOf(20000);
        INFO_INTEGER = integer4;
        Integer integer5 = Integer.valueOf(10000);
        DEBUG_INTEGER = integer5;
        Integer integer6 = Integer.valueOf(5000);
        TRACE_INTEGER = integer6;
        Integer integer7 = Integer.valueOf(-2147483648);
        ALL_INTEGER = integer7;
        ch.qos.logback.classic.Level level = new ch.qos.logback.classic.Level(0x7fffffff, "OFF");
        OFF = level;
        ch.qos.logback.classic.Level level2 = new ch.qos.logback.classic.Level(40000, "ERROR");
        ERROR = level2;
        ch.qos.logback.classic.Level level3 = new ch.qos.logback.classic.Level(30000, "WARN");
        WARN = level3;
        ch.qos.logback.classic.Level level4 = new ch.qos.logback.classic.Level(20000, "INFO");
        INFO = level4;
        ch.qos.logback.classic.Level level5 = new ch.qos.logback.classic.Level(10000, "DEBUG");
        DEBUG = level5;
        ch.qos.logback.classic.Level level6 = new ch.qos.logback.classic.Level(5000, "TRACE");
        TRACE = level6;
        ch.qos.logback.classic.Level level7 = new ch.qos.logback.classic.Level(-2147483648, "ALL");
        ALL = level7;
    }

    private Level(int value, String text) {
        this.levelInt = value;
        this.levelStr = text;
    }

    public static ch.qos.logback.classic.Level fromLocationAwareLoggerInteger(int value) {
        if (value == 0) {
            return ch.qos.logback.classic.Level.TRACE;
        }
        if (value == 10) {
            ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.DEBUG;
            return level;
        }
        if (value == 20) {
            ch.qos.logback.classic.Level level2 = ch.qos.logback.classic.Level.INFO;
            return level2;
        }
        if (value == 30) {
            ch.qos.logback.classic.Level level3 = ch.qos.logback.classic.Level.WARN;
            return level3;
        }
        if (value != 40) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(value);
            stringBuilder.append(" not a valid level value");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        ch.qos.logback.classic.Level level4 = ch.qos.logback.classic.Level.ERROR;
        return level4;
    }

    private Object readResolve() {
        int value = this.levelInt;
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.toLevel(value);
        return level;
    }

    public static ch.qos.logback.classic.Level toLevel(int value) {
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.DEBUG;
        return ch.qos.logback.classic.Level.toLevel(value, level);
    }

    public static ch.qos.logback.classic.Level toLevel(int value, ch.qos.logback.classic.Level level) {
        if (value == -2147483648) {
            return ch.qos.logback.classic.Level.ALL;
        }
        if (value == 5000) {
            return ch.qos.logback.classic.Level.TRACE;
        }
        if (value == 10000) {
            return ch.qos.logback.classic.Level.DEBUG;
        }
        if (value == 20000) {
            return ch.qos.logback.classic.Level.INFO;
        }
        if (value == 30000) {
            return ch.qos.logback.classic.Level.WARN;
        }
        if (value == 40000) {
            return ch.qos.logback.classic.Level.ERROR;
        }
        if (value == 0x7fffffff) {
            return ch.qos.logback.classic.Level.OFF;
        }
        return level;
    }

    public static ch.qos.logback.classic.Level toLevel(String text) {
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.DEBUG;
        return ch.qos.logback.classic.Level.toLevel(text, level);
    }

    public static ch.qos.logback.classic.Level toLevel(String text, ch.qos.logback.classic.Level level) {
        if (text != null) {
            String text2 = text.trim();
            boolean flag = text2.equalsIgnoreCase("ALL");
            if (!flag) {
                boolean flag2 = text2.equalsIgnoreCase("TRACE");
                if (!flag2) {
                    boolean flag3 = text2.equalsIgnoreCase("DEBUG");
                    if (!flag3) {
                        boolean flag4 = text2.equalsIgnoreCase("INFO");
                        if (!flag4) {
                            boolean flag5 = text2.equalsIgnoreCase("WARN");
                            if (!flag5) {
                                boolean flag6 = text2.equalsIgnoreCase("ERROR");
                                if (!flag6) {
                                    boolean flag7 = text2.equalsIgnoreCase("OFF");
                                    if (!flag7) {
                                        return level;
                                    }
                                    return ch.qos.logback.classic.Level.OFF;
                                }
                                return ch.qos.logback.classic.Level.ERROR;
                            }
                            return ch.qos.logback.classic.Level.WARN;
                        }
                        return ch.qos.logback.classic.Level.INFO;
                    }
                    return ch.qos.logback.classic.Level.DEBUG;
                }
                return ch.qos.logback.classic.Level.TRACE;
            }
            return ch.qos.logback.classic.Level.ALL;
        }
        return level;
    }

    public static int toLocationAwareLoggerInteger(ch.qos.logback.classic.Level level) {
        if (level == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("null level parameter is not admitted");
            throw illegalArgumentException;
        }
        int value = level.toInt();
        if (value == 5000) {
            return 0;
        }
        if (value == 10000) {
            return 10;
        }
        if (value == 20000) {
            return 20;
        }
        if (value == 30000) {
            return 30;
        }
        if (value != 40000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object) level);
            stringBuilder.append(" not a valid level value");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text);
            throw illegalArgumentException2;
        }
        return 40;
    }

    public static ch.qos.logback.classic.Level valueOf(String text) {
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.DEBUG;
        return ch.qos.logback.classic.Level.toLevel(text, level);
    }

    public boolean isGreaterOrEqual(ch.qos.logback.classic.Level level) {
        int value = this.levelInt;
        int value2 = level.levelInt;
        if (value < value2) {
            return false;
        }
        return true;
    }

    public int toInt() {
        return this.levelInt;
    }

    public Integer toInteger() {
        int value = this.levelInt;
        if (value == -2147483648) {
            return ch.qos.logback.classic.Level.ALL_INTEGER;
        }
        if (value == 5000) {
            return ch.qos.logback.classic.Level.TRACE_INTEGER;
        }
        if (value == 10000) {
            return ch.qos.logback.classic.Level.DEBUG_INTEGER;
        }
        if (value == 20000) {
            return ch.qos.logback.classic.Level.INFO_INTEGER;
        }
        if (value == 30000) {
            return ch.qos.logback.classic.Level.WARN_INTEGER;
        }
        if (value == 40000) {
            return ch.qos.logback.classic.Level.ERROR_INTEGER;
        }
        if (value != 0x7fffffff) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Level ");
            String text = this.levelStr;
            stringBuilder.append(text);
            stringBuilder.append(", ");
            int value2 = this.levelInt;
            stringBuilder.append(value2);
            stringBuilder.append(" is unknown.");
            String text2 = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text2);
            throw illegalStateException;
        }
        return ch.qos.logback.classic.Level.OFF_INTEGER;
    }

    public String toString() {
        return this.levelStr;
    }
}
