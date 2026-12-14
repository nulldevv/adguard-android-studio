package ch.qos.logback.classic.util;

public class CopyOnInheritThreadLocal extends InheritableThreadLocal {
    public CopyOnInheritThreadLocal() {
        super();
    }

    public Object childValue(Object object) {
        java.util.HashMap hashMap = (java.util.HashMap) object;
        java.util.HashMap hashMap2 = this.childValue(hashMap);
        return hashMap2;
    }

    public java.util.HashMap childValue(java.util.HashMap hashMap) {
        if (hashMap != null) {
            return new java.util.HashMap((java.util.Map) hashMap);
        }
        return null;
    }
}
