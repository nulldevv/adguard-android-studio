package com.fasterxml.jackson.core;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.p278io.CharTypes;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JsonStreamContext {
    public static final int TYPE_ARRAY = 1;
    public static final int TYPE_OBJECT = 2;
    public static final int TYPE_ROOT = 0;
    protected int _index;
    protected int _type;

    public JsonStreamContext() {
    }

    public final int getCurrentIndex() {
        int i9 = this._index;
        if (i9 < 0) {
            return 0;
        }
        return i9;
    }

    public abstract String getCurrentName();

    public Object getCurrentValue() {
        return null;
    }

    public final int getEntryCount() {
        return this._index + 1;
    }

    public abstract JsonStreamContext getParent();

    public JsonLocation getStartLocation(Object obj) {
        return JsonLocation.f11527NA;
    }

    @Deprecated
    public final String getTypeDesc() {
        int i9 = this._type;
        if (i9 == 0) {
            return "ROOT";
        }
        if (i9 != 1) {
            return i9 != 2 ? CallerData.f8635NA : "OBJECT";
        }
        return "ARRAY";
    }

    public boolean hasCurrentIndex() {
        return this._index >= 0;
    }

    public boolean hasCurrentName() {
        return getCurrentName() != null;
    }

    public boolean hasPathSegment() {
        int i9 = this._type;
        if (i9 == 2) {
            return hasCurrentName();
        }
        if (i9 == 1) {
            return hasCurrentIndex();
        }
        return false;
    }

    public final boolean inArray() {
        return this._type == 1;
    }

    public final boolean inObject() {
        return this._type == 2;
    }

    public final boolean inRoot() {
        return this._type == 0;
    }

    public JsonPointer pathAsPointer() {
        return JsonPointer.forPath(this, false);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        int i9 = this._type;
        if (i9 == 0) {
            sb.append("/");
        } else if (i9 != 1) {
            sb.append(CoreConstants.CURLY_LEFT);
            String currentName = getCurrentName();
            if (currentName != null) {
                sb.append('\"');
                CharTypes.appendQuoted(sb, currentName);
                sb.append('\"');
            } else {
                sb.append('?');
            }
            sb.append(CoreConstants.CURLY_RIGHT);
        } else {
            sb.append('[');
            sb.append(getCurrentIndex());
            sb.append(']');
        }
        return sb.toString();
    }

    public String typeDesc() {
        int i9 = this._type;
        if (i9 == 0) {
            return "root";
        }
        if (i9 != 1) {
            return i9 != 2 ? CallerData.f8635NA : "Object";
        }
        return "Array";
    }

    public JsonStreamContext(JsonStreamContext jsonStreamContext) {
        this._type = jsonStreamContext._type;
        this._index = jsonStreamContext._index;
    }

    public JsonPointer pathAsPointer(boolean z9) {
        return JsonPointer.forPath(this, z9);
    }

    public JsonStreamContext(int i9, int i10) {
        this._type = i9;
        this._index = i10;
    }

    public void setCurrentValue(Object obj) {
    }
}
