package ch.qos.logback.core.util;

import java.security.AccessController;
import java.security.PrivilegedAction;

final class Loader$1 implements PrivilegedAction {
    public Loader$1() {
    }

    public Boolean run() {
        try {
            RuntimePermission runtimePermission = new RuntimePermission("getClassLoader");
            AccessController.checkPermission(runtimePermission);
            return Boolean.TRUE;
        } catch (SecurityException securityException) {
            return Boolean.FALSE;
        }
    }

}
