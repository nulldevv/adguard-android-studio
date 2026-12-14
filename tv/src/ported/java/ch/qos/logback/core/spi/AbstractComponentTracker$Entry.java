package ch.qos.logback.core.spi;

class AbstractComponentTracker$Entry {
    Object component;
    String key;
    long timestamp;

    public AbstractComponentTracker$Entry(String text, Object object, long value) {
        this.key = text;
        this.component = object;
        this.timestamp = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = this.getClass();
                Class type2 = object.getClass();
                if (type == type2) {
                    ch.qos.logback.core.spi.AbstractComponentTracker$Entry entry = (ch.qos.logback.core.spi.AbstractComponentTracker$Entry) object;
                    String text = this.key;
                    if (text != null) {
                        String text2 = entry.key;
                        boolean flag = text.equals((Object) text2);
                        if (flag) {
                            Object object2 = this.component;
                            Object object3 = entry.component;
                            if (object2 != null) {
                                boolean flag2 = object2.equals(object3);
                                if (flag2) {
                                    return true;
                                }
                                return false;
                            }
                            if (object3 == null) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    String text3 = entry.key;
                    if (text3 == null) {
                        Object object4 = this.component;
                        Object object5 = entry.component;
                        if (object4 != null) {
                            boolean flag3 = object4.equals(object5);
                            if (flag3) {
                                return true;
                            }
                            return false;
                        }
                        if (object5 == null) {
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

    public int hashCode() {
        String text = this.key;
        return text.hashCode();
    }

    public void setTimestamp(long value) {
        this.timestamp = value;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        String text = this.key;
        stringBuilder.append(text);
        stringBuilder.append(", ");
        Object object = this.component;
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
