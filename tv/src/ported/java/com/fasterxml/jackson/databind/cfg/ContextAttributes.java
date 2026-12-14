package com.fasterxml.jackson.databind.cfg;

/** ContextAttributes.java */
public abstract class ContextAttributes {
    public ContextAttributes() {}

    public static com.fasterxml.jackson.databind.cfg.ContextAttributes getEmpty() {
        return com.fasterxml.jackson.databind.cfg.ContextAttributes$Impl.getEmpty();
    }

    public abstract Object getAttribute(Object object);

    public abstract com.fasterxml.jackson.databind.cfg.ContextAttributes withPerCallAttribute(Object object, Object object2);

    public abstract com.fasterxml.jackson.databind.cfg.ContextAttributes withSharedAttribute(Object object, Object object2);

    public abstract com.fasterxml.jackson.databind.cfg.ContextAttributes withSharedAttributes(java.util.Map map);

    public abstract com.fasterxml.jackson.databind.cfg.ContextAttributes withoutSharedAttribute(Object object);
}
