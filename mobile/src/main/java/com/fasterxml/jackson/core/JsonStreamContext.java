package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.CharTypes;

public abstract class JsonStreamContext {
    public static final int TYPE_ARRAY = 1;
    public static final int TYPE_OBJECT = 2;
    public static final int TYPE_ROOT = 0;
    protected int _index;
    protected int _type;

    public JsonStreamContext() {
    }

    public JsonStreamContext(int number, int number2) {
        this._type = number;
        this._index = number2;
    }

    public JsonStreamContext(JsonStreamContext jsonStreamContext) {
        this._type = jsonStreamContext._type;
        this._index = jsonStreamContext._index;
    }

    public final int getCurrentIndex() {
        int number = this._index;
        int number2 = number;
        if (number < 0) {
            number2 = 0;
        }

        return number2;
    }

    public abstract String getCurrentName();

    public Object getCurrentValue() {
        return null;
    }

    public final int getEntryCount() {
        return this._index + 1;
    }

    public abstract JsonStreamContext getParent();

    public JsonLocation getStartLocation(Object value) {
        return JsonLocation.NA;
    }

    public final String getTypeDesc() {
        int number = this._type;
        if (number != 0) {
            if (number != 1) {
                return number != 2 ? "?" : "OBJECT";
            } else {
                return "ARRAY";
            }
        } else {
            return "ROOT";
        }
    }

    public boolean hasCurrentIndex() {
        boolean flag = this._index >= 0;

        return flag;
    }

    public boolean hasCurrentName() {
        boolean flag = this.getCurrentName() != null;

        return flag;
    }

    public boolean hasPathSegment() {
        int number = this._type;
        if (number == 2) {
            return this.hasCurrentName();
        } else {
            return number == 1 ? this.hasCurrentIndex() : false;
        }
    }

    public final boolean inArray() {
        int number = this._type;
        boolean flag = true;
        if (number != 1) {
            flag = false;
        }

        return flag;
    }

    public final boolean inObject() {
        boolean flag = this._type == 2;

        return flag;
    }

    public final boolean inRoot() {
        boolean flag = this._type == 0;

        return flag;
    }

    public JsonPointer pathAsPointer() {
        return JsonPointer.forPath(this, false);
    }

    public JsonPointer pathAsPointer(boolean flag) {
        return JsonPointer.forPath(this, flag);
    }

    public void setCurrentValue(Object value) {
    }

    public String toString() {
        StringBuilder builder = new StringBuilder(64);
        int number = this._type;
        if (number != 0) {
            if (number != 1) {
                builder.append('{');
                String currentName = this.getCurrentName();
                if (currentName != null) {
                    builder.append('"');
                    CharTypes.appendQuoted(builder, currentName);
                    builder.append('"');
                } else {
                    builder.append('?');
                }

                builder.append('}');
            } else {
                builder.append('[');
                builder.append(this.getCurrentIndex());
                builder.append(']');
            }
        } else {
            builder.append("/");
        }

        return builder.toString();
    }

    public String typeDesc() {
        int number = this._type;
        if (number != 0) {
            if (number != 1) {
                return number != 2 ? "?" : "Object";
            } else {
                return "Array";
            }
        } else {
            return "root";
        }
    }
}
