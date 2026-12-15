package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.Serializable;

/** StdKeyDeserializer.java */
final class StdKeyDeserializer$DelegatingKD extends KeyDeserializer implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final JsonDeserializer _delegate;
    protected final Class _keyClass;

    public StdKeyDeserializer$DelegatingKD(Class clazz, JsonDeserializer jsonDeserializer) {
        this._keyClass = clazz;
        this._delegate = jsonDeserializer;
    }

    public final Object deserializeKey(String string2, DeserializationContext deserializationContext) {
        Object object;
        block4: {
            if (string2 == null) {
                return null;
            }
            object = new TokenBuffer(deserializationContext.getParser(), deserializationContext);
            ((TokenBuffer)object).writeString(string2);
            try {
                object = ((TokenBuffer)object).asParser();
                ((JsonParser)object).nextToken();
                object = this._delegate.deserialize((JsonParser)object, deserializationContext);
                if (object == null) break block4;
                return object;
            }
            catch (Exception exception) {
                return deserializationContext.handleWeirdKey(this._keyClass, string2, "not a valid representation: %s", exception.getMessage());
            }
        }
        object = deserializationContext.handleWeirdKey(this._keyClass, string2, "not a valid representation", new Object[0]);
        return object;
    }

    public Class getKeyClass() {
        return this._keyClass;
    }
}
