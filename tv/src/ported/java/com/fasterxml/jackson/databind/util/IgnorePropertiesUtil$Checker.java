package com.fasterxml.jackson.databind.util;

/** IgnorePropertiesUtil.java */
public final class IgnorePropertiesUtil$Checker implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final java.util.Set _toIgnore;
    private final java.util.Set _toInclude;

    private IgnorePropertiesUtil$Checker(java.util.Set set, java.util.Set set2) {
        if (set != null) {
            this._toIgnore = set;
            this._toInclude = set2;
            return;
        }
        java.util.Set set3 = java.util.Collections.emptySet();
        this._toIgnore = set3;
        this._toInclude = set2;
    }

    public static com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker construct(java.util.Set set, java.util.Set set2) {
        return new com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker(set, set2);
    }

    public boolean shouldIgnore(Object object) {
        java.util.Set set = this._toInclude;
        if (set == null) {
            java.util.Set set2 = this._toIgnore;
            boolean flag = set2.contains(object);
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag2 = set.contains(object);
        if (!flag2) {
            return true;
        }
        java.util.Set set3 = this._toIgnore;
        boolean flag3 = set3.contains(object);
        if (!flag3) {
            return false;
        }
        return true;
    }
}
