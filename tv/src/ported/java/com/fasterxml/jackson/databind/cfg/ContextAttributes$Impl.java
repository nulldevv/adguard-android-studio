package com.fasterxml.jackson.databind.cfg;

/** ContextAttributes.java */
public class ContextAttributes$Impl extends com.fasterxml.jackson.databind.cfg.ContextAttributes implements java.io.Serializable {
    protected static final com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl EMPTY;
    protected static final Object NULL_SURROGATE;
    private static final long serialVersionUID = 1L;
    protected transient java.util.Map _nonShared;
    protected final java.util.Map _shared;

    static {
        java.util.Map map = java.util.Collections.emptyMap();
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map);
        EMPTY = impl;
        Object object = new Object();
        NULL_SURROGATE = object;
    }

    public ContextAttributes$Impl(java.util.Map map) {
        super();
        this._shared = map;
        this._nonShared = null;
    }

    public ContextAttributes$Impl(java.util.Map map, java.util.Map map2) {
        super();
        this._shared = map;
        this._nonShared = map2;
    }

    private java.util.Map _copy(java.util.Map map) {
        java.util.HashMap hashMap = new java.util.HashMap(map);
        return hashMap;
    }

    public static com.fasterxml.jackson.databind.cfg.ContextAttributes getEmpty() {
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.EMPTY;
        return impl;
    }

    public Object getAttribute(Object object) {
        java.util.Map map = this._nonShared;
        if (map == null) {
            java.util.Map map2 = this._shared;
            return map2.get(object);
        }
        Object object2 = map.get(object);
        if (object2 == null) {
            java.util.Map map3 = this._shared;
            return map3.get(object);
        }
        Object object3 = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.NULL_SURROGATE;
        if (object2 != object3) {
            return object2;
        }
        return null;
    }

    public com.fasterxml.jackson.databind.cfg.ContextAttributes nonSharedInstance(Object object, Object object2) {
        java.util.HashMap hashMap = new java.util.HashMap();
        if (object2 != null) {
            ((java.util.Map) hashMap).put(object, object2);
            java.util.Map map = this._shared;
            com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map, (java.util.Map) hashMap);
            return impl;
        }
        Object object3 = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.NULL_SURROGATE;
        ((java.util.Map) hashMap).put(object, object3);
        java.util.Map map2 = this._shared;
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl2 = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map2, (java.util.Map) hashMap);
        return impl2;
    }

    public com.fasterxml.jackson.databind.cfg.ContextAttributes withPerCallAttribute(Object object, Object object2) {
        if (object2 != null) {
            java.util.Map map = this._nonShared;
            if (map != null) {
                map.put(object, object2);
                return this;
            }
            return this.nonSharedInstance(object, object2);
        }
        java.util.Map map2 = this._shared;
        boolean flag = map2.containsKey(object);
        if (!flag) {
            java.util.Map map3 = this._nonShared;
            if (map3 == null) {
                return this;
            }
            boolean flag2 = map3.containsKey(object);
            if (flag2) {
                java.util.Map map4 = this._nonShared;
                map4.remove(object);
                return this;
            }
            return this;
        }
        Object object3 = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.NULL_SURROGATE;
        java.util.Map map5 = this._nonShared;
        if (map5 != null) {
            map5.put(object, object3);
            return this;
        }
        return this.nonSharedInstance(object, object3);
    }

    public com.fasterxml.jackson.databind.cfg.ContextAttributes withSharedAttribute(Object object, Object object2) {
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.EMPTY;
        if (this != impl) {
            java.util.Map map = this._shared;
            java.util.Map map2 = this._copy(map);
            map2.put(object, object2);
            com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl2 = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map2);
            return impl2;
        }
        java.util.HashMap hashMap = new java.util.HashMap(8);
        ((java.util.Map) hashMap).put(object, object2);
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl3 = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl((java.util.Map) hashMap);
        return impl3;
    }

    public com.fasterxml.jackson.databind.cfg.ContextAttributes withSharedAttributes(java.util.Map map) {
        com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map);
        return impl;
    }

    public com.fasterxml.jackson.databind.cfg.ContextAttributes withoutSharedAttribute(Object object) {
        java.util.Map map = this._shared;
        boolean flag = map.isEmpty();
        if (!flag) {
            java.util.Map map2 = this._shared;
            boolean flag2 = map2.containsKey(object);
            if (!flag2) {
                return this;
            }
            java.util.Map map3 = this._shared;
            int value = map3.size();
            if (value != 1) {
                java.util.Map map4 = this._shared;
                java.util.Map map5 = this._copy(map4);
                map5.remove(object);
                com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl = new com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl(map5);
                return impl;
            }
            com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl impl2 = com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.EMPTY;
            return impl2;
        }
        return this;
    }
}
