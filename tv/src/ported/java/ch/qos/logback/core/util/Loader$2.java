package ch.qos.logback.core.util;

final class Loader$2 implements java.security.PrivilegedAction {
    final Class val$clazz;

    public Loader$2(Class type) {
        this.val$clazz = type;
    }

    public ClassLoader runTyped() {
        Class type = this.val$clazz;
        return type.getClassLoader();
    }

    public Object run() {
        ClassLoader classLoader = this.runTyped();
        return classLoader;
    }
}
