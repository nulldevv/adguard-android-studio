package com.fasterxml.jackson.databind.util;

import java.io.Serializable;

/** ViewMatcher.java */
final class ViewMatcher$Multi extends ViewMatcher implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Class[] _views;

    public ViewMatcher$Multi(Class[] values) {
        this._views = values;
    }

    public boolean isVisibleForView(Class type) {
        int number = this._views.length;

        for (int index = 0; index < number; index++) {
            Class type2 = this._views[index];
            if (type == type2 || type2.isAssignableFrom(type)) {
                return true;
            }
        }

        return false;
    }
}
