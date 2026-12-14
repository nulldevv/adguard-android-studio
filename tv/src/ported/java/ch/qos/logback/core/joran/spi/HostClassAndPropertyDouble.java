package ch.qos.logback.core.joran.spi;

public class HostClassAndPropertyDouble {
    final Class hostClass;
    final String propertyName;

    public HostClassAndPropertyDouble(Class type, String text) {
        this.hostClass = type;
        this.propertyName = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = this.getClass();
                Class type2 = object.getClass();
                if (type == type2) {
                    ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble hostClassAndPropertyDouble = (ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble) object;
                    Class type3 = this.hostClass;
                    if (type3 != null) {
                        Class type4 = hostClassAndPropertyDouble.hostClass;
                        boolean flag = type3.equals((Object) type4);
                        if (flag) {
                            String text = this.propertyName;
                            String text2 = hostClassAndPropertyDouble.propertyName;
                            if (text != null) {
                                boolean flag2 = text.equals((Object) text2);
                                if (flag2) {
                                    return true;
                                }
                                return false;
                            }
                            if (text2 == null) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    Class type5 = hostClassAndPropertyDouble.hostClass;
                    if (type5 == null) {
                        String text3 = this.propertyName;
                        String text4 = hostClassAndPropertyDouble.propertyName;
                        if (text3 != null) {
                            boolean flag3 = text3.equals((Object) text4);
                            if (flag3) {
                                return true;
                            }
                            return false;
                        }
                        if (text4 == null) {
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

    public Class getHostClass() {
        return this.hostClass;
    }

    public String getPropertyName() {
        return this.propertyName;
    }

    public int hashCode() {
        Class type = this.hostClass;
        if (type != null) {
            int value = type.hashCode();
            int value2 = (value + 31);
            int value3 = (value2 * 31);
            String text = this.propertyName;
            if (text != null) {
                int value4 = text.hashCode();
                return (value3 + value4);
            }
            return (value3 + 0);
        }
        int value5 = (0 + 31);
        int value6 = (value5 * 31);
        String text2 = this.propertyName;
        if (text2 != null) {
            int value7 = text2.hashCode();
            return (value6 + value7);
        }
        return (value6 + 0);
    }
}
