package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.ResolvedType;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public abstract class TypeBase extends JavaType implements JsonSerializable {
    private static final TypeBindings NO_BINDINGS = TypeBindings.emptyBindings();
    private static final JavaType[] NO_TYPES = new JavaType[0];
    private static final long serialVersionUID = 1L;
    protected final TypeBindings _bindings;
    transient volatile String _canonicalName;
    protected final JavaType _superClass;
    protected final JavaType[] _superInterfaces;

    public TypeBase(TypeBase typeBase) {
        super(typeBase);
        this._superClass = typeBase._superClass;
        this._superInterfaces = typeBase._superInterfaces;
        this._bindings = typeBase._bindings;
    }

    public TypeBase(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values, int number, Object value, Object value2, boolean flag) {
        super(type, number, value, value2, flag);
        TypeBindings typeBindings2 = typeBindings;
        if (typeBindings == null) {
            typeBindings2 = NO_BINDINGS;
        }

        this._bindings = typeBindings2;
        this._superClass = javaType;
        this._superInterfaces = values;
    }

    public static JavaType _bogusSuperClass(Class type) {
        return type.getSuperclass() == null ? null : TypeFactory.unknownType();
    }

    public static StringBuilder _classSignature(Class type, StringBuilder builder, boolean flag) {
        if (type.isPrimitive()) {
            if (type == boolean.class) {
                builder.append('Z');
            } else if (type == byte.class) {
                builder.append('B');
            } else if (type == short.class) {
                builder.append('S');
            } else if (type == char.class) {
                builder.append('C');
            } else if (type == int.class) {
                builder.append('I');
            } else if (type == long.class) {
                builder.append('J');
            } else if (type == float.class) {
                builder.append('F');
            } else if (type == double.class) {
                builder.append('D');
            } else {
                if (type != void.class) {
                    builder = new StringBuilder();
                    builder.append("Unrecognized primitive type: ");
                    builder.append(type.getName());
                    throw new IllegalStateException(builder.toString());
                }

                builder.append('V');
            }
        } else {
            builder.append('L');
            String name = type.getName();
            int number = name.length();

            for (int index = 0; index < number; index++) {
                char character = name.charAt(index);
                char character2 = character;
                if (character == '.') {
                    character2 = '/';
                }

                builder.append(character2);
            }

            if (flag) {
                builder.append(';');
            }
        }

        return builder;
    }

    public String buildCanonicalName() {
        return super._class.getName();
    }

    public JavaType containedType(int number) {
        return this._bindings.getBoundType(number);
    }

    public int containedTypeCount() {
        return this._bindings.size();
    }

    public String containedTypeName(int number) {
        return this._bindings.getBoundName(number);
    }

    public final JavaType findSuperType(Class type) {
        if (type == super._class) {
            return this;
        } else {
            if (type.isInterface()) {
                JavaType[] values = this._superInterfaces;
                if (values != null) {
                    int number = values.length;

                    for (int index = 0; index < number; index++) {
                        JavaType javaType = this._superInterfaces[index].findSuperType(type);
                        if (javaType != null) {
                            return javaType;
                        }
                    }
                }
            }

            JavaType javaType2 = this._superClass;
            if (javaType2 != null) {
                JavaType javaType3 = javaType2.findSuperType(type);
                if (javaType3 != null) {
                    return javaType3;
                }
            }

            return null;
        }
    }

    public JavaType[] findTypeParameters(Class type) {
        JavaType javaType = this.findSuperType(type);
        return javaType == null ? NO_TYPES : javaType.getBindings().typeParameterArray();
    }

    public TypeBindings getBindings() {
        return this._bindings;
    }

    public abstract StringBuilder getErasedSignature(StringBuilder builder);

    public abstract StringBuilder getGenericSignature(StringBuilder builder);

    public List getInterfaces() {
        JavaType[] values = this._superInterfaces;
        if (values == null) {
            return Collections.emptyList();
        } else {
            int number = values.length;
            if (number != 0) {
                return number != 1 ? Arrays.asList(values) : Collections.singletonList(values[0]);
            } else {
                return Collections.emptyList();
            }
        }
    }

    public JavaType getSuperClass() {
        return this._superClass;
    }

    public void serialize(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.writeString(this.toCanonical());
    }

    public void serializeWithType(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeId = new WritableTypeId(this, JsonToken.VALUE_STRING);
        typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId);
    }

    public String toCanonical() {
        String text = this._canonicalName;
        String text2 = text;
        if (text == null) {
            text2 = this.buildCanonicalName();
        }

        return text2;
    }
}
