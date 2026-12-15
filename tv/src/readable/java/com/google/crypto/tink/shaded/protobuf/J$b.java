package com.google.crypto.tink.shaded.protobuf;

/** ManifestSchemaFactory.java */
public class J$b implements Q {
    public Q[] a;

    public J$b(Q... value) {
        this.a = value;
    }

    public P a(Class type) {
        for (Object elementOfvar4 : this.a) {
            Q value = (Q) elementOfvar4;
            if (value.b(type)) {
                return value.a(type);
            }
        }

        StringBuilder builder = new StringBuilder();
        builder.append("No factory is available for message type: ");
        builder.append(type.getName());
        throw new UnsupportedOperationException(builder.toString());
    }

    public boolean b(Class type) {
        Q[] values = this.a;
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (values[index].b(type)) {
                return true;
            }
        }

        return false;
    }
}
