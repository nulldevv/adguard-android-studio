package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor;
import com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor;

abstract class NodeCursor extends JsonStreamContext {
    protected String _currentName;
    protected Object _currentValue;
    protected final NodeCursor _parent;

    public NodeCursor(int number, NodeCursor nodeCursor) {
        super._type = number;
        super._index = -1;
        this._parent = nodeCursor;
    }

    public abstract JsonNode currentNode();

    public final String getCurrentName() {
        return this._currentName;
    }

    public Object getCurrentValue() {
        return this._currentValue;
    }

    public final NodeCursor getParent() {
        return this._parent;
    }

    public final NodeCursor iterateChildren() {
        JsonNode jsonNode = this.currentNode();
        if (jsonNode != null) {
            if (jsonNode.isArray()) {
                return new NodeCursor$ArrayCursor(jsonNode, this);
            } else if (jsonNode.isObject()) {
                return new NodeCursor$ObjectCursor(jsonNode, this);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Current node of type ");
                builder.append(jsonNode.getClass().getName());
                throw new IllegalStateException(builder.toString());
            }
        } else {
            throw new IllegalStateException("No current node");
        }
    }

    public abstract JsonToken nextToken();

    public void overrideCurrentName(String text) {
        this._currentName = text;
    }

    public void setCurrentValue(Object value) {
        this._currentValue = value;
    }

    public abstract NodeCursor startArray();

    public abstract NodeCursor startObject();
}
