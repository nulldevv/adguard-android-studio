package com.fasterxml.jackson.databind.cfg;

/** ConstructorDetector.java */
public final class ConstructorDetector implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.cfg.ConstructorDetector DEFAULT;
    public static final com.fasterxml.jackson.databind.cfg.ConstructorDetector EXPLICIT_ONLY;
    public static final com.fasterxml.jackson.databind.cfg.ConstructorDetector USE_DELEGATING;
    public static final com.fasterxml.jackson.databind.cfg.ConstructorDetector USE_PROPERTIES_BASED;
    private static final long serialVersionUID = 1L;
    protected final boolean _allowJDKTypeCtors;
    protected final boolean _requireCtorAnnotation;
    protected final com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor _singleArgMode;

    static {
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.HEURISTIC;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector constructorDetector = new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor);
        DEFAULT = constructorDetector;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor2 = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.PROPERTIES;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector constructorDetector2 = new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor2);
        USE_PROPERTIES_BASED = constructorDetector2;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor3 = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.DELEGATING;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector constructorDetector3 = new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor3);
        USE_DELEGATING = constructorDetector3;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor4 = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.REQUIRE_MODE;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector constructorDetector4 = new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor4);
        EXPLICIT_ONLY = constructorDetector4;
    }

    public ConstructorDetector(com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor) {
        this(singleArgConstructor, false, false);
    }

    public ConstructorDetector(com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor, boolean flag, boolean flag2) {
        this._singleArgMode = singleArgConstructor;
        this._requireCtorAnnotation = flag;
        this._allowJDKTypeCtors = flag2;
    }

    public boolean allowJDKTypeConstructors() {
        return this._allowJDKTypeCtors;
    }

    public boolean requireCtorAnnotation() {
        return this._requireCtorAnnotation;
    }

    public boolean shouldIntrospectorImplicitConstructors(Class type) {
        boolean flag = this._requireCtorAnnotation;
        if (!flag) {
            boolean flag2 = this._allowJDKTypeCtors;
            if (flag2) {
                return true;
            }
            boolean flag3 = com.fasterxml.jackson.databind.util.ClassUtil.isJDKClass(type);
            if (!flag3) {
                return true;
            }
            Class type2 = Throwable.class;
            boolean flag4 = type2.isAssignableFrom(type);
            if (flag4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean singleArgCreatorDefaultsToDelegating() {
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor = this._singleArgMode;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor2 = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.DELEGATING;
        if (singleArgConstructor != singleArgConstructor2) {
            return false;
        }
        return true;
    }

    public boolean singleArgCreatorDefaultsToProperties() {
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor = this._singleArgMode;
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor2 = com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.PROPERTIES;
        if (singleArgConstructor != singleArgConstructor2) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgMode() {
        return this._singleArgMode;
    }

    public com.fasterxml.jackson.databind.cfg.ConstructorDetector withAllowJDKTypeConstructors(boolean flag) {
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor = this._singleArgMode;
        boolean flag2 = this._requireCtorAnnotation;
        return new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor, flag2, flag);
    }

    public com.fasterxml.jackson.databind.cfg.ConstructorDetector withRequireAnnotation(boolean flag) {
        com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor = this._singleArgMode;
        boolean flag2 = this._allowJDKTypeCtors;
        return new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor, flag, flag2);
    }

    public com.fasterxml.jackson.databind.cfg.ConstructorDetector withSingleArgMode(com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor singleArgConstructor) {
        boolean flag = this._requireCtorAnnotation;
        boolean flag2 = this._allowJDKTypeCtors;
        return new com.fasterxml.jackson.databind.cfg.ConstructorDetector(singleArgConstructor, flag, flag2);
    }
}
