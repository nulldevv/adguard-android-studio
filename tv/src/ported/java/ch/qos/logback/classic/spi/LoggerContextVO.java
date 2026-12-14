package ch.qos.logback.classic.spi;

public class LoggerContextVO implements java.io.Serializable {
    private static final long serialVersionUID = 5488023392483144387L;
    final long birthTime;
    final String name;
    final java.util.Map propertyMap;

    public LoggerContextVO(ch.qos.logback.classic.LoggerContext loggerContext) {
        String text = ((ch.qos.logback.core.ContextBase) loggerContext).getName();
        this.name = text;
        java.util.Map map = ((ch.qos.logback.core.ContextBase) loggerContext).getCopyOfPropertyMap();
        this.propertyMap = map;
        long value = ((ch.qos.logback.core.ContextBase) loggerContext).getBirthTime();
        this.birthTime = value;
    }

    public LoggerContextVO(String text, java.util.Map map, long value) {
        this.name = text;
        this.propertyMap = map;
        this.birthTime = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof ch.qos.logback.classic.spi.LoggerContextVO;
            if (flag) {
                ch.qos.logback.classic.spi.LoggerContextVO loggerContextVO = (ch.qos.logback.classic.spi.LoggerContextVO) object;
                long value = this.birthTime;
                long value2 = loggerContextVO.birthTime;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    String text = this.name;
                    if (text == null) {
                        String text2 = loggerContextVO.name;
                        if (text2 == null) {
                            java.util.Map map = this.propertyMap;
                            java.util.Map map2 = loggerContextVO.propertyMap;
                            if (map == null) {
                                if (map2 == null) {
                                    return true;
                                }
                                return false;
                            }
                            boolean flag2 = map.equals((Object) map2);
                            if (flag2) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    String text3 = loggerContextVO.name;
                    boolean flag3 = text.equals((Object) text3);
                    if (flag3) {
                        java.util.Map map3 = this.propertyMap;
                        java.util.Map map4 = loggerContextVO.propertyMap;
                        if (map3 == null) {
                            if (map4 == null) {
                                return true;
                            }
                            return false;
                        }
                        boolean flag4 = map3.equals((Object) map4);
                        if (flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public long getBirthTime() {
        return this.birthTime;
    }

    public String getName() {
        return this.name;
    }

    public java.util.Map getPropertyMap() {
        return this.propertyMap;
    }

    public int hashCode() {
        String text = this.name;
        if (text == null) {
            int value = (0 * 31);
            java.util.Map map = this.propertyMap;
            if (map == null) {
                int value2 = (value + 0);
                int value3 = (value2 * 31);
                long value4 = this.birthTime;
                long value5 = (value4 >>> 32);
                long value6 = (value4 ^ value5);
                int value7 = (int) value6;
                return (value3 + value7);
            }
            int value8 = map.hashCode();
            int value9 = (value + value8);
            int value10 = (value9 * 31);
            long value11 = this.birthTime;
            long value12 = (value11 >>> 32);
            long value13 = (value11 ^ value12);
            int value14 = (int) value13;
            return (value10 + value14);
        }
        int value15 = text.hashCode();
        int value16 = (value15 * 31);
        java.util.Map map2 = this.propertyMap;
        if (map2 == null) {
            int value17 = (value16 + 0);
            int value18 = (value17 * 31);
            long value19 = this.birthTime;
            long value20 = (value19 >>> 32);
            long value21 = (value19 ^ value20);
            int value22 = (int) value21;
            return (value18 + value22);
        }
        int value23 = map2.hashCode();
        int value24 = (value16 + value23);
        int value25 = (value24 * 31);
        long value26 = this.birthTime;
        long value27 = (value26 >>> 32);
        long value28 = (value26 ^ value27);
        int value29 = (int) value28;
        return (value25 + value29);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoggerContextVO{name=\'");
        String text = this.name;
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        stringBuilder.append(", propertyMap=");
        java.util.Map map = this.propertyMap;
        stringBuilder.append((Object) map);
        stringBuilder.append(", birthTime=");
        long value = this.birthTime;
        stringBuilder.append(value);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
