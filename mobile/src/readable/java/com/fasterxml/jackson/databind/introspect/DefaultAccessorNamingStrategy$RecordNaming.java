package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jdk14.JDK14Util;
import java.util.HashSet;
import java.util.Set;

/** DefaultAccessorNamingStrategy.java */
public class DefaultAccessorNamingStrategy$RecordNaming extends DefaultAccessorNamingStrategy {
    protected final Set _fieldNames = new HashSet();

    public DefaultAccessorNamingStrategy$RecordNaming(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        super(mapperConfig, annotatedClass, null, "get", "is", null);

        for (Object elementOfvar5 : JDK14Util.getRecordFieldNames(annotatedClass.getRawType())) {
            String text = (String) elementOfvar5;
            this._fieldNames.add(text);
        }
    }

    public String findNameForRegularGetter(AnnotatedMethod annotatedMethod, String text) {
        return this._fieldNames.contains(text) ? text : super.findNameForRegularGetter(annotatedMethod, text);
    }
}
