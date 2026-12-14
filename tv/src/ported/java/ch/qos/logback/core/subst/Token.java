package ch.qos.logback.core.subst;

public class Token {
    public static final ch.qos.logback.core.subst.Token CURLY_LEFT_TOKEN;
    public static final ch.qos.logback.core.subst.Token CURLY_RIGHT_TOKEN;
    public static final ch.qos.logback.core.subst.Token DEFAULT_SEP_TOKEN;
    public static final ch.qos.logback.core.subst.Token START_TOKEN;
    String payload;
    ch.qos.logback.core.subst.Token$Type type;

    static {
        ch.qos.logback.core.subst.Token$Type type = ch.qos.logback.core.subst.Token$Type.START;
        ch.qos.logback.core.subst.Token token = new ch.qos.logback.core.subst.Token(type, (String) null);
        START_TOKEN = token;
        ch.qos.logback.core.subst.Token$Type type2 = ch.qos.logback.core.subst.Token$Type.CURLY_LEFT;
        ch.qos.logback.core.subst.Token token2 = new ch.qos.logback.core.subst.Token(type2, (String) null);
        CURLY_LEFT_TOKEN = token2;
        ch.qos.logback.core.subst.Token$Type type3 = ch.qos.logback.core.subst.Token$Type.CURLY_RIGHT;
        ch.qos.logback.core.subst.Token token3 = new ch.qos.logback.core.subst.Token(type3, (String) null);
        CURLY_RIGHT_TOKEN = token3;
        ch.qos.logback.core.subst.Token$Type type4 = ch.qos.logback.core.subst.Token$Type.DEFAULT;
        ch.qos.logback.core.subst.Token token4 = new ch.qos.logback.core.subst.Token(type4, (String) null);
        DEFAULT_SEP_TOKEN = token4;
    }

    public Token(ch.qos.logback.core.subst.Token$Type type, String text) {
        this.type = type;
        this.payload = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = this.getClass();
            Class type2 = object.getClass();
            if (type == type2) {
                ch.qos.logback.core.subst.Token token = (ch.qos.logback.core.subst.Token) object;
                ch.qos.logback.core.subst.Token$Type type3 = this.type;
                ch.qos.logback.core.subst.Token$Type type4 = token.type;
                if (type3 == type4) {
                    String text = this.payload;
                    String text2 = token.payload;
                    if (text == null) {
                        if (text2 == null) {
                            return true;
                        }
                        return false;
                    }
                    boolean flag = text.equals((Object) text2);
                    if (flag) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        ch.qos.logback.core.subst.Token$Type type2 = this.type;
        if (type2 == null) {
            int value = (0 * 31);
            String text = this.payload;
            if (text == null) {
                return (value + 0);
            }
            int value2 = text.hashCode();
            return (value + value2);
        }
        int value3 = type2.hashCode();
        int value4 = (value3 * 31);
        String text2 = this.payload;
        if (text2 == null) {
            return (value4 + 0);
        }
        int value5 = text2.hashCode();
        return (value4 + value5);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Token{type=");
        ch.qos.logback.core.subst.Token$Type type2 = this.type;
        stringBuilder.append((Object) type2);
        String text = stringBuilder.toString();
        String text2 = this.payload;
        if (text2 == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text);
            stringBuilder2.append((char) 125);
            return stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(text);
        stringBuilder3.append(", payload=\'");
        String text3 = this.payload;
        stringBuilder3.append(text3);
        stringBuilder3.append((char) 39);
        String text4 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(text4);
        stringBuilder4.append((char) 125);
        return stringBuilder4.toString();
    }
}
