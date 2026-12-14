package com.fasterxml.jackson.databind.util;

/** RootNameLookup.java */
public class RootNameLookup implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected transient com.fasterxml.jackson.databind.util.LRUMap _rootNames;

    public RootNameLookup() {
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = new com.fasterxml.jackson.databind.util.LRUMap(20, 200);
        this._rootNames = lRUMap;
    }

    public com.fasterxml.jackson.databind.PropertyName findRootName(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        Class type = javaType.getRawClass();
        return this.findRootName(type, mapperConfig);
    }

    public com.fasterxml.jackson.databind.PropertyName findRootName(Class type, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this._rootNames;
        Object object = lRUMap.get((Object) classKey);
        com.fasterxml.jackson.databind.PropertyName propertyName = (com.fasterxml.jackson.databind.PropertyName) object;
        if (propertyName == null) {
            com.fasterxml.jackson.databind.BeanDescription beanDescription = mapperConfig.introspectClassAnnotations(type);
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
            com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass = beanDescription.getClassInfo();
            com.fasterxml.jackson.databind.PropertyName propertyName2 = annotationIntrospector.findRootName(annotatedClass);
            if (propertyName2 == null) {
                String text = type.getSimpleName();
                com.fasterxml.jackson.databind.PropertyName propertyName3 = com.fasterxml.jackson.databind.PropertyName.construct(text);
                com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this._rootNames;
                lRUMap2.put((Object) classKey, (Object) propertyName3);
                return propertyName3;
            }
            boolean flag = propertyName2.hasSimpleName();
            if (flag) {
                com.fasterxml.jackson.databind.util.LRUMap lRUMap3 = this._rootNames;
                lRUMap3.put((Object) classKey, (Object) propertyName2);
                return propertyName2;
            }
            String text2 = type.getSimpleName();
            com.fasterxml.jackson.databind.PropertyName propertyName4 = com.fasterxml.jackson.databind.PropertyName.construct(text2);
            com.fasterxml.jackson.databind.util.LRUMap lRUMap4 = this._rootNames;
            lRUMap4.put((Object) classKey, (Object) propertyName4);
            return propertyName4;
        }
        return propertyName;
    }

    public Object readResolve() {
        com.fasterxml.jackson.databind.util.RootNameLookup rootNameLookup = new com.fasterxml.jackson.databind.util.RootNameLookup();
        return rootNameLookup;
    }
}
