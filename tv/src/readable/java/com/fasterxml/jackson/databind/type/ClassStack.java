package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.ArrayList;
import java.util.Iterator;

public final class ClassStack {
    protected final Class _current;
    protected final ClassStack _parent;
    private ArrayList _selfRefs;

    private ClassStack(ClassStack classStack, Class type) {
        this._parent = classStack;
        this._current = type;
    }

    public ClassStack(Class type) {
        this(null, type);
    }

    public void addSelfReference(ResolvedRecursiveType resolvedRecursiveType) {
        if (this._selfRefs == null) {
            this._selfRefs = new ArrayList();
        }

        this._selfRefs.add(resolvedRecursiveType);
    }

    public ClassStack child(Class type) {
        return new ClassStack(this, type);
    }

    public ClassStack find(Class type) {
        if (this._current == type) {
            return this;
        } else {
            for (ClassStack classStack = this._parent; classStack != null; classStack = classStack._parent) {
                if (classStack._current == type) {
                    return classStack;
                }
            }

            return null;
        }
    }

    public void resolveSelfReferences(JavaType javaType) {
        ArrayList arrayList = this._selfRefs;
        if (arrayList != null) {
            Iterator iterator = arrayList.iterator();

            while (iterator.hasNext()) {
                ((ResolvedRecursiveType)iterator.next()).setReference(javaType);
            }
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[ClassStack (self-refs: ");
        ArrayList arrayList = this._selfRefs;
        String text;
        if (arrayList == null) {
            text = "0";
        } else {
            text = String.valueOf(arrayList.size());
        }

        builder.append(text);
        builder.append(')');

        for (ClassStack classStack = this; classStack != null; classStack = classStack._parent) {
            builder.append(' ');
            builder.append(classStack._current.getName());
        }

        builder.append(']');
        return builder.toString();
    }
}
