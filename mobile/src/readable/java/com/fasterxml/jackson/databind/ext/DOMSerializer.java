package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.lang.reflect.Type;
import org.w3c.dom.Node;
import org.w3c.dom.bootstrap.DOMImplementationRegistry;
import org.w3c.dom.ls.DOMImplementationLS;

public class DOMSerializer extends StdSerializer {
    protected final DOMImplementationLS _domImpl;

    public DOMSerializer() {
        super(Node.class);

        DOMImplementationRegistry dOMImplementationRegistry;
        try {
            dOMImplementationRegistry = DOMImplementationRegistry.newInstance();
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Could not instantiate DOMImplementationRegistry: ");
            builder.append(error.getMessage());
            throw new IllegalStateException(builder.toString(), error);
        }

        this._domImpl = (DOMImplementationLS)dOMImplementationRegistry.getDOMImplementation("LS");
    }

    public void acceptJsonFormatVisitor(JsonFormatVisitorWrapper jsonFormatVisitorWrapper, JavaType javaType) {
        if (jsonFormatVisitorWrapper != null) {
            jsonFormatVisitorWrapper.expectAnyFormat(javaType);
        }
    }

    public JsonNode getSchema(SerializerProvider serializerProvider, Type type) {
        return this.createSchemaNode("string", true);
    }

    public void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        this.serialize((Node)value, jsonGenerator, serializerProvider);
    }

    public void serialize(Node node, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        DOMImplementationLS dOMImplementationLS = this._domImpl;
        if (dOMImplementationLS != null) {
            jsonGenerator.writeString(dOMImplementationLS.createLSSerializer().writeToString(node));
        } else {
            throw new IllegalStateException("Could not find DOM LS");
        }
    }
}
