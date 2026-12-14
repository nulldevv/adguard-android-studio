package ch.qos.logback.classic.spi;

public class ClassPackagingData implements java.io.Serializable {
    private static final long serialVersionUID = -804643281218337001L;
    final String codeLocation;
    private final boolean exact;
    final String version;

    public ClassPackagingData(String text, String text2) {
        this.codeLocation = text;
        this.version = text2;
        this.exact = true;
    }

    public ClassPackagingData(String text, String text2, boolean flag) {
        this.codeLocation = text;
        this.version = text2;
        this.exact = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = this.getClass();
                Class type2 = object.getClass();
                if (type == type2) {
                    ch.qos.logback.classic.spi.ClassPackagingData classPackagingData = (ch.qos.logback.classic.spi.ClassPackagingData) object;
                    String text = this.codeLocation;
                    if (text != null) {
                        String text2 = classPackagingData.codeLocation;
                        boolean flag = text.equals((Object) text2);
                        if (flag) {
                            boolean flag2 = this.exact;
                            boolean flag3 = classPackagingData.exact;
                            if (flag2 == flag3) {
                                String text3 = this.version;
                                String text4 = classPackagingData.version;
                                if (text3 != null) {
                                    boolean flag4 = text3.equals((Object) text4);
                                    if (flag4) {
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
                    String text5 = classPackagingData.codeLocation;
                    if (text5 == null) {
                        boolean flag5 = this.exact;
                        boolean flag6 = classPackagingData.exact;
                        if (flag5 == flag6) {
                            String text6 = this.version;
                            String text7 = classPackagingData.version;
                            if (text6 != null) {
                                boolean flag7 = text6.equals((Object) text7);
                                if (flag7) {
                                    return true;
                                }
                                return false;
                            }
                            if (text7 == null) {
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
            return false;
        }
        return true;
    }

    public String getCodeLocation() {
        return this.codeLocation;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String text = this.codeLocation;
        if (text != null) {
            int value = text.hashCode();
            return (31 + value);
        }
        return (31 + 0);
    }

    public boolean isExact() {
        return this.exact;
    }
}
