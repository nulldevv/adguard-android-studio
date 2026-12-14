package ch.qos.logback.classic.spi;

public class LoggerComparator implements java.util.Comparator, java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public LoggerComparator() {}

    public int compare(ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Logger logger2) {
        String text = logger.getName();
        String text2 = logger2.getName();
        boolean flag = text.equals((Object) text2);
        if (!flag) {
            String text3 = logger.getName();
            boolean flag2 = text3.equals((Object) "ROOT");
            if (!flag2) {
                String text4 = logger2.getName();
                boolean flag3 = text4.equals((Object) "ROOT");
                if (!flag3) {
                    String text5 = logger.getName();
                    String text6 = logger2.getName();
                    return text5.compareTo(text6);
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public int compare(Object object, Object object2) {
        ch.qos.logback.classic.Logger logger = (ch.qos.logback.classic.Logger) object;
        ch.qos.logback.classic.Logger logger2 = (ch.qos.logback.classic.Logger) object2;
        return this.compare(logger, logger2);
    }
}
