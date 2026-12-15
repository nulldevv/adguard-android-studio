package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TypeParser implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final TypeFactory _factory;

    public TypeParser(TypeFactory typeFactory) {
        this._factory = typeFactory;
    }

    public IllegalArgumentException _problem(TypeParser$MyTokenizer myTokenizer, String text) {
        return new IllegalArgumentException(
            String.format("Failed to parse type '%s' (remaining: '%s'): %s", myTokenizer.getAllInput(), myTokenizer.getRemainingInput(), text)
        );
    }

    public Class findClass(String text, TypeParser$MyTokenizer myTokenizer) {
        try {
            return this._factory.findClass(text);
        } catch (Exception error) {
            ClassUtil.throwIfRTE(error);
            StringBuilder builder = new StringBuilder();
            builder.append("Cannot locate class '");
            builder.append(text);
            builder.append("', problem: ");
            builder.append(error.getMessage());
            throw this._problem(myTokenizer, builder.toString());
        }
    }

    public JavaType parse(String text) {
        TypeParser$MyTokenizer myTokenizer = new TypeParser$MyTokenizer(text.trim());
        JavaType javaType = this.parseType(myTokenizer);
        if (!myTokenizer.hasMoreTokens()) {
            return javaType;
        } else {
            throw this._problem(myTokenizer, "Unexpected tokens after complete type");
        }
    }

    public JavaType parseType(TypeParser$MyTokenizer myTokenizer) {
        if (myTokenizer.hasMoreTokens()) {
            Class type = this.findClass(myTokenizer.nextToken(), myTokenizer);
            if (myTokenizer.hasMoreTokens()) {
                String text = myTokenizer.nextToken();
                if ("<".equals(text)) {
                    TypeBindings typeBindings = TypeBindings.create(type, this.parseTypes(myTokenizer));
                    return this._factory._fromClass(null, type, typeBindings);
                }

                myTokenizer.pushBack(text);
            }

            return this._factory._fromClass(null, type, TypeBindings.emptyBindings());
        } else {
            throw this._problem(myTokenizer, "Unexpected end-of-string");
        }
    }

    public List parseTypes(TypeParser$MyTokenizer myTokenizer) {
        ArrayList arrayList = new ArrayList();

        while (myTokenizer.hasMoreTokens()) {
            arrayList.add(this.parseType(myTokenizer));
            if (!myTokenizer.hasMoreTokens()) {
                break;
            }

            String text = myTokenizer.nextToken();
            if (">".equals(text)) {
                return arrayList;
            }

            if (!",".equals(text)) {
                StringBuilder builder = new StringBuilder();
                builder.append("Unexpected token '");
                builder.append(text);
                builder.append("', expected ',' or '>')");
                throw this._problem(myTokenizer, builder.toString());
            }
        }

        throw this._problem(myTokenizer, "Unexpected end-of-string");
    }

    public TypeParser withFactory(TypeFactory typeFactory) {
        TypeParser typeParser;
        if (typeFactory == this._factory) {
            typeParser = this;
        } else {
            typeParser = new TypeParser(typeFactory);
        }

        return typeParser;
    }
}
