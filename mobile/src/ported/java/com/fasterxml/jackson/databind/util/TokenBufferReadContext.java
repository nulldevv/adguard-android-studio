package com.fasterxml.jackson.databind.util;

/** TokenBufferReadContext.java */
public class TokenBufferReadContext extends com.fasterxml.jackson.core.JsonStreamContext {
    protected String _currentName;
    protected Object _currentValue;
    protected final com.fasterxml.jackson.core.JsonStreamContext _parent;
    protected final com.fasterxml.jackson.core.JsonLocation _startLocation;

    public TokenBufferReadContext() {
        super(0, -1);
        this._parent = null;
        com.fasterxml.jackson.core.JsonLocation jsonLocation = com.fasterxml.jackson.core.JsonLocation.NA;
        this._startLocation = jsonLocation;
    }

    public TokenBufferReadContext(com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext, com.fasterxml.jackson.core.JsonLocation jsonLocation) {
        super(jsonStreamContext);
        com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext2 = jsonStreamContext.getParent();
        this._parent = jsonStreamContext2;
        String text = jsonStreamContext.getCurrentName();
        this._currentName = text;
        Object object = jsonStreamContext.getCurrentValue();
        this._currentValue = object;
        this._startLocation = jsonLocation;
    }

    public TokenBufferReadContext(com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext, Object object) {
        super(jsonStreamContext);
        com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext2 = jsonStreamContext.getParent();
        this._parent = jsonStreamContext2;
        String text = jsonStreamContext.getCurrentName();
        this._currentName = text;
        Object object2 = jsonStreamContext.getCurrentValue();
        this._currentValue = object2;
        boolean flag = jsonStreamContext instanceof com.fasterxml.jackson.core.json.JsonReadContext;
        if (!flag) {
            com.fasterxml.jackson.core.JsonLocation jsonLocation = com.fasterxml.jackson.core.JsonLocation.NA;
            this._startLocation = jsonLocation;
            return;
        }
        com.fasterxml.jackson.core.json.JsonReadContext jsonReadContext = (com.fasterxml.jackson.core.json.JsonReadContext) jsonStreamContext;
        com.fasterxml.jackson.core.JsonLocation jsonLocation2 = jsonReadContext.getStartLocation(object);
        this._startLocation = jsonLocation2;
    }

    public TokenBufferReadContext(com.fasterxml.jackson.databind.util.TokenBufferReadContext tokenBufferReadContext, int value, int value2) {
        super(value, value2);
        this._parent = tokenBufferReadContext;
        com.fasterxml.jackson.core.JsonLocation jsonLocation = tokenBufferReadContext._startLocation;
        this._startLocation = jsonLocation;
    }

    public static com.fasterxml.jackson.databind.util.TokenBufferReadContext createRootContext(com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext) {
        if (jsonStreamContext != null) {
            return new com.fasterxml.jackson.databind.util.TokenBufferReadContext(jsonStreamContext, (com.fasterxml.jackson.core.JsonLocation) null);
        }
        return new com.fasterxml.jackson.databind.util.TokenBufferReadContext();
    }

    public com.fasterxml.jackson.databind.util.TokenBufferReadContext createChildArrayContext() {
        int value = this._index;
        int value2 = (value + 1);
        this._index = value2;
        return new com.fasterxml.jackson.databind.util.TokenBufferReadContext(this, 1, -1);
    }

    public com.fasterxml.jackson.databind.util.TokenBufferReadContext createChildObjectContext() {
        int value = this._index;
        int value2 = (value + 1);
        this._index = value2;
        return new com.fasterxml.jackson.databind.util.TokenBufferReadContext(this, 2, -1);
    }

    public String getCurrentName() {
        return this._currentName;
    }

    public Object getCurrentValue() {
        return this._currentValue;
    }

    public com.fasterxml.jackson.core.JsonStreamContext getParent() {
        return this._parent;
    }

    public boolean hasCurrentName() {
        String text = this._currentName;
        if (text == null) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.util.TokenBufferReadContext parentOrCopy() {
        com.fasterxml.jackson.core.JsonStreamContext jsonStreamContext = this._parent;
        boolean flag = jsonStreamContext instanceof com.fasterxml.jackson.databind.util.TokenBufferReadContext;
        if (!flag) {
            if (jsonStreamContext != null) {
                com.fasterxml.jackson.core.JsonLocation jsonLocation = this._startLocation;
                return new com.fasterxml.jackson.databind.util.TokenBufferReadContext(jsonStreamContext, jsonLocation);
            }
            return new com.fasterxml.jackson.databind.util.TokenBufferReadContext();
        }
        return (com.fasterxml.jackson.databind.util.TokenBufferReadContext) jsonStreamContext;
    }

    public void setCurrentName(String text) {
        this._currentName = text;
    }

    public void setCurrentValue(Object object) {
        this._currentValue = object;
    }

    public void updateForValue() {
        int value = this._index;
        int value2 = (value + 1);
        this._index = value2;
    }
}
