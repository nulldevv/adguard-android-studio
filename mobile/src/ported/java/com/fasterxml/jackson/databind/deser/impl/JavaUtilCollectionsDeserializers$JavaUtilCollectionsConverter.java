package com.fasterxml.jackson.databind.deser.impl;

/** JavaUtilCollectionsDeserializers.java */
class JavaUtilCollectionsDeserializers$JavaUtilCollectionsConverter implements com.fasterxml.jackson.databind.util.Converter {
    private final com.fasterxml.jackson.databind.JavaType _inputType;
    private final int _kind;

    public JavaUtilCollectionsDeserializers$JavaUtilCollectionsConverter(int value, com.fasterxml.jackson.databind.JavaType javaType) {
        this._inputType = javaType;
        this._kind = value;
    }

    private void _checkSingleton(int value) {
        if (value != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can not deserialize Singleton container from ");
            stringBuilder.append(value);
            stringBuilder.append(" entries");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }

    public Object convert(Object object) {
        if (object != null) {
            int value = this._kind;
            switch (value) {
                case 1:
                {
                    java.util.Set set = (java.util.Set) object;
                    int value2 = set.size();
                    this._checkSingleton(value2);
                    java.util.Iterator iterator = set.iterator();
                    Object object2 = iterator.next();
                    java.util.Set set2 = java.util.Collections.singleton(object2);
                    return set2;
                }
                case 2:
                {
                    java.util.List list = (java.util.List) object;
                    int value3 = list.size();
                    this._checkSingleton(value3);
                    Object object3 = list.get(0);
                    java.util.List list2 = java.util.Collections.singletonList(object3);
                    return list2;
                }
                case 3:
                {
                    java.util.Map map = (java.util.Map) object;
                    int value4 = map.size();
                    this._checkSingleton(value4);
                    java.util.Set set3 = map.entrySet();
                    java.util.Iterator iterator2 = set3.iterator();
                    Object object4 = iterator2.next();
                    java.util.Map.Entry entry = (java.util.Map.Entry) object4;
                    Object object5 = entry.getKey();
                    Object object6 = entry.getValue();
                    java.util.Map map2 = java.util.Collections.singletonMap(object5, object6);
                    return map2;
                }
                case 4:
                {
                    java.util.Set set4 = (java.util.Set) object;
                    java.util.Set set5 = java.util.Collections.unmodifiableSet(set4);
                    return set5;
                }
                case 5:
                {
                    java.util.List list3 = (java.util.List) object;
                    java.util.List list4 = java.util.Collections.unmodifiableList(list3);
                    return list4;
                }
                case 6:
                {
                    java.util.Map map3 = (java.util.Map) object;
                    java.util.Map map4 = java.util.Collections.unmodifiableMap(map3);
                    return map4;
                }
            }
            return object;
        }
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType getInputType(com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        return this._inputType;
    }

    public com.fasterxml.jackson.databind.JavaType getOutputType(com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        return this._inputType;
    }
}
