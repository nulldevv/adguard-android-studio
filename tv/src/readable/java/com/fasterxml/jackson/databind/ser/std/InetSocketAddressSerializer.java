package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class InetSocketAddressSerializer extends StdScalarSerializer {
    public InetSocketAddressSerializer() {
        super(InetSocketAddress.class);
    }

    public void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        this.serialize((InetSocketAddress)value, jsonGenerator, serializerProvider);
    }

    public void serialize(InetSocketAddress inetSocketAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        InetAddress address = inetSocketAddress.getAddress();
        String hostName;
        if (address == null) {
            hostName = inetSocketAddress.getHostName();
        } else {
            hostName = address.toString().trim();
        }

        int number = hostName.indexOf(47);
        String text = hostName;
        if (number >= 0) {
            if (number == 0) {
                if (address instanceof Inet6Address) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("[");
                    builder.append(hostName.substring(1));
                    builder.append("]");
                    text = builder.toString();
                } else {
                    text = hostName.substring(1);
                }
            } else {
                text = hostName.substring(0, number);
            }
        }

        StringBuilder builder2 = new StringBuilder();
        builder2.append(text);
        builder2.append(":");
        builder2.append(inetSocketAddress.getPort());
        jsonGenerator.writeString(builder2.toString());
    }

    public void serializeWithType(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        this.serializeWithType((InetSocketAddress)value, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(InetSocketAddress inetSocketAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeId = typeSerializer.writeTypePrefix(jsonGenerator, typeSerializer.typeId(inetSocketAddress, InetSocketAddress.class, JsonToken.VALUE_STRING));
        this.serialize(inetSocketAddress, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId);
    }
}
