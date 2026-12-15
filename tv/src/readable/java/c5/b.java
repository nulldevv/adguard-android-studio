package c5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/** TinkFipsUtil.java */
public final class b {
    public static final Logger a = Logger.getLogger(b.class.getName());
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static Boolean a() {
        try {
            return (Boolean)Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception error) {
            a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a();
    }

    public static boolean c() {
        boolean flag;
        if (!c5.a.a() && !b.get()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}
