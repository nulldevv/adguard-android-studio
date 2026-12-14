package com.fasterxml.jackson.databind.cfg;

/** MapperBuilder.java */
final class MapperBuilder$1 implements java.security.PrivilegedAction {
    final ClassLoader val$classLoader;
    final Class val$clazz;

    public MapperBuilder$1(ClassLoader classLoader, Class type) {
        this.val$classLoader = classLoader;
        this.val$clazz = type;
    }

    public Object run() {
        java.util.ServiceLoader serviceLoader = this.runTyped();
        return serviceLoader;
    }

    public java.util.ServiceLoader runTyped() {
        ClassLoader classLoader = this.val$classLoader;
        if (classLoader != null) {
            Class type = this.val$clazz;
            return java.util.ServiceLoader.load(type, classLoader);
        }
        Class type2 = this.val$clazz;
        java.util.ServiceLoader serviceLoader = java.util.ServiceLoader.load(type2);
        return serviceLoader;
    }
}
