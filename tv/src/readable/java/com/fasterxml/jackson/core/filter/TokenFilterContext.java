package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;

public class TokenFilterContext extends JsonStreamContext {
    protected TokenFilterContext _child;
    protected String _currentName;
    protected TokenFilter _filter;
    protected boolean _needToHandleName;
    protected final TokenFilterContext _parent;
    protected boolean _startHandled;

    public TokenFilterContext(int number, TokenFilterContext tokenFilterContext, TokenFilter tokenFilter, boolean flag) {
        super._type = number;
        this._parent = tokenFilterContext;
        this._filter = tokenFilter;
        super._index = -1;
        this._startHandled = flag;
        this._needToHandleName = false;
    }

    private void _writePath(JsonGenerator jsonGenerator) {
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            TokenFilterContext tokenFilterContext = this._parent;
            if (tokenFilterContext != null) {
                tokenFilterContext._writePath(jsonGenerator);
            }

            if (this._startHandled) {
                if (this._needToHandleName) {
                    this._needToHandleName = false;
                    jsonGenerator.writeFieldName(this._currentName);
                }
            } else {
                this._startHandled = true;
                int number = super._type;
                if (number == 2) {
                    jsonGenerator.writeStartObject();
                    if (this._needToHandleName) {
                        this._needToHandleName = false;
                        jsonGenerator.writeFieldName(this._currentName);
                    }
                } else if (number == 1) {
                    jsonGenerator.writeStartArray();
                }
            }
        }
    }

    public static TokenFilterContext createRootContext(TokenFilter tokenFilter) {
        return new TokenFilterContext(0, null, tokenFilter, true);
    }

    public void appendDesc(StringBuilder builder) {
        TokenFilterContext tokenFilterContext = this._parent;
        if (tokenFilterContext != null) {
            tokenFilterContext.appendDesc(builder);
        }

        int number = super._type;
        if (number == 2) {
            builder.append('{');
            if (this._currentName != null) {
                builder.append('"');
                builder.append(this._currentName);
                builder.append('"');
            } else {
                builder.append('?');
            }

            builder.append('}');
        } else if (number == 1) {
            builder.append('[');
            builder.append(this.getCurrentIndex());
            builder.append(']');
        } else {
            builder.append("/");
        }
    }

    public TokenFilter checkValue(TokenFilter tokenFilter) {
        int number = super._type;
        if (number == 2) {
            return tokenFilter;
        } else {
            int number2 = super._index + 1;
            super._index = number2;
            return number == 1 ? tokenFilter.includeElement(number2) : tokenFilter.includeRootValue(number2);
        }
    }

    public TokenFilterContext closeArray(JsonGenerator jsonGenerator) {
        if (this._startHandled) {
            jsonGenerator.writeEndArray();
        }

        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            tokenFilter.filterFinishArray();
        }

        return this._parent;
    }

    public TokenFilterContext closeObject(JsonGenerator jsonGenerator) {
        if (this._startHandled) {
            jsonGenerator.writeEndObject();
        }

        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            tokenFilter.filterFinishObject();
        }

        return this._parent;
    }

    public TokenFilterContext createChildArrayContext(TokenFilter tokenFilter, boolean flag) {
        TokenFilterContext tokenFilterContext = this._child;
        if (tokenFilterContext == null) {
            TokenFilterContext tokenFilterContext2 = new TokenFilterContext(1, this, tokenFilter, flag);
            this._child = tokenFilterContext2;
            return tokenFilterContext2;
        } else {
            return tokenFilterContext.reset(1, tokenFilter, flag);
        }
    }

    public TokenFilterContext createChildObjectContext(TokenFilter tokenFilter, boolean flag) {
        TokenFilterContext tokenFilterContext = this._child;
        if (tokenFilterContext == null) {
            TokenFilterContext tokenFilterContext2 = new TokenFilterContext(2, this, tokenFilter, flag);
            this._child = tokenFilterContext2;
            return tokenFilterContext2;
        } else {
            return tokenFilterContext.reset(2, tokenFilter, flag);
        }
    }

    public void ensureFieldNameWritten(JsonGenerator jsonGenerator) {
        if (this._needToHandleName) {
            this._needToHandleName = false;
            jsonGenerator.writeFieldName(this._currentName);
        }
    }

    public TokenFilterContext findChildOf(TokenFilterContext tokenFilterContext) {
        TokenFilterContext tokenFilterContext2 = this._parent;
        TokenFilterContext tokenFilterContext3 = tokenFilterContext2;
        if (tokenFilterContext2 == tokenFilterContext) {
            return this;
        } else {
            while (tokenFilterContext3 != null) {
                tokenFilterContext2 = tokenFilterContext3._parent;
                if (tokenFilterContext2 == tokenFilterContext) {
                    return tokenFilterContext3;
                }

                tokenFilterContext3 = tokenFilterContext2;
            }

            return null;
        }
    }

    public final String getCurrentName() {
        return this._currentName;
    }

    public Object getCurrentValue() {
        return null;
    }

    public TokenFilter getFilter() {
        return this._filter;
    }

    public final TokenFilterContext getParent() {
        return this._parent;
    }

    public boolean hasCurrentName() {
        boolean flag = this._currentName != null;

        return flag;
    }

    public boolean isStartHandled() {
        return this._startHandled;
    }

    public JsonToken nextTokenToRead() {
        if (!this._startHandled) {
            this._startHandled = true;
            return super._type == 2 ? JsonToken.START_OBJECT : JsonToken.START_ARRAY;
        } else if (this._needToHandleName && super._type == 2) {
            this._needToHandleName = false;
            return JsonToken.FIELD_NAME;
        } else {
            return null;
        }
    }

    public TokenFilterContext reset(int number, TokenFilter tokenFilter, boolean flag) {
        super._type = number;
        this._filter = tokenFilter;
        super._index = -1;
        this._currentName = null;
        this._startHandled = flag;
        this._needToHandleName = false;
        return this;
    }

    public void setCurrentValue(Object value) {
    }

    public TokenFilter setFieldName(String text) {
        this._currentName = text;
        this._needToHandleName = true;
        return this._filter;
    }

    public void skipParentChecks() {
        this._filter = null;

        for (TokenFilterContext tokenFilterContext = this._parent; tokenFilterContext != null; tokenFilterContext = tokenFilterContext._parent) {
            this._parent._filter = null;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder(64);
        this.appendDesc(builder);
        return builder.toString();
    }

    public void writePath(JsonGenerator jsonGenerator) {
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            TokenFilterContext tokenFilterContext = this._parent;
            if (tokenFilterContext != null) {
                tokenFilterContext._writePath(jsonGenerator);
            }

            if (this._startHandled) {
                if (this._needToHandleName) {
                    jsonGenerator.writeFieldName(this._currentName);
                }
            } else {
                this._startHandled = true;
                int number = super._type;
                if (number == 2) {
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName(this._currentName);
                } else if (number == 1) {
                    jsonGenerator.writeStartArray();
                }
            }
        }
    }
}
