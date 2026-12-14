package com.fasterxml.jackson.databind.util;

/** ViewMatcher.java */
public class ViewMatcher implements java.io.Serializable {
    protected static final com.fasterxml.jackson.databind.util.ViewMatcher EMPTY;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.databind.util.ViewMatcher viewMatcher = new com.fasterxml.jackson.databind.util.ViewMatcher();
        EMPTY = viewMatcher;
    }

    public ViewMatcher() {}

    public static com.fasterxml.jackson.databind.util.ViewMatcher construct(Class[] array) {
        if (array != null) {
            int length = array.length;
            if (length == 0) {
                return com.fasterxml.jackson.databind.util.ViewMatcher.EMPTY;
            }
            if (length == 1) {
                Class type = array[0];
                com.fasterxml.jackson.databind.util.ViewMatcher$Single single = new com.fasterxml.jackson.databind.util.ViewMatcher$Single(type);
                return single;
            }
            com.fasterxml.jackson.databind.util.ViewMatcher$Multi multi = new com.fasterxml.jackson.databind.util.ViewMatcher$Multi(array);
            return multi;
        }
        return com.fasterxml.jackson.databind.util.ViewMatcher.EMPTY;
    }

    public boolean isVisibleForView(Class type) {
        return false;
    }
}
