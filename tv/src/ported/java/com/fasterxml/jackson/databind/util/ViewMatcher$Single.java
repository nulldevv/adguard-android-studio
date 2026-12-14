package com.fasterxml.jackson.databind.util;

/** ViewMatcher.java */
final class ViewMatcher$Single extends com.fasterxml.jackson.databind.util.ViewMatcher {
    private static final long serialVersionUID = 1L;
    private final Class _view;

    public ViewMatcher$Single(Class type) {
        super();
        this._view = type;
    }

    public boolean isVisibleForView(Class type) {
        Class type2 = this._view;
        if (type == type2) {
            return true;
        }
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            return false;
        }
        return true;
    }
}
