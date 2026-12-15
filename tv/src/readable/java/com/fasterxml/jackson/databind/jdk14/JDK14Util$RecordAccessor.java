package com.fasterxml.jackson.databind.jdk14;

import com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Method;

/** JDK14Util.java */
class JDK14Util$RecordAccessor {
    private static final JDK14Util$RecordAccessor INSTANCE;
    private static final RuntimeException PROBLEM;
    private final Method RECORD_COMPONENT_GET_NAME;
    private final Method RECORD_COMPONENT_GET_TYPE;
    private final Method RECORD_GET_RECORD_COMPONENTS;

    static {
        JDK14Util$RecordAccessor recordAccessor = null;

        RuntimeException runtimeException;
        label13: {
            JDK14Util$RecordAccessor recordAccessor2;
            try {
                recordAccessor2 = new JDK14Util$RecordAccessor();
            } catch (RuntimeException runtimeException2) {
                runtimeException = runtimeException2;
                break label13;
            }

            runtimeException = null;
            recordAccessor = recordAccessor2;
        }

        INSTANCE = recordAccessor;
        PROBLEM = runtimeException;
    }

    private JDK14Util$RecordAccessor() {
        try {
            this.RECORD_GET_RECORD_COMPONENTS = Class.class.getMethod("getRecordComponents", null);
            Class type = Class.forName("java.lang.reflect.RecordComponent");
            this.RECORD_COMPONENT_GET_NAME = type.getMethod("getName", null);
            this.RECORD_COMPONENT_GET_TYPE = type.getMethod("getType", null);
        } catch (Exception error) {
            throw new RuntimeException(
                String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", error.getClass().getName(), error.getMessage()), error
            );
        }
    }

    public static JDK14Util$RecordAccessor instance() {
        RuntimeException runtimeException = PROBLEM;
        if (runtimeException == null) {
            return INSTANCE;
        } else {
            throw runtimeException;
        }
    }

    public String[] getRecordFieldNames(Class type) {
        Object[] items = this.recordComponents(type);
        String[] strings = new String[items.length];

        for (int index = 0; index < items.length; index++) {
            try {
                strings[index] = (String)this.RECORD_COMPONENT_GET_NAME.invoke(items[index], null);
            } catch (Exception error) {
                throw new IllegalArgumentException(
                    String.format("Failed to access name of field #%d (of %d) of Record type %s", index, items.length, ClassUtil.nameOf(type)), error
                );
            }
        }

        return strings;
    }

    public JDK14Util$RawTypeName[] getRecordFields(Class type) {
        Object[] items = this.recordComponents(type);
        JDK14Util$RawTypeName[] values = new JDK14Util$RawTypeName[items.length];

        for (int index = 0; index < items.length; index++) {
            String text;
            try {
                text = (String)this.RECORD_COMPONENT_GET_NAME.invoke(items[index], null);
            } catch (Exception error) {
                throw new IllegalArgumentException(
                    String.format("Failed to access name of field #%d (of %d) of Record type %s", index, items.length, ClassUtil.nameOf(type)), error
                );
            }

            Class type2;
            try {
                type2 = (Class)this.RECORD_COMPONENT_GET_TYPE.invoke(items[index], null);
            } catch (Exception error2) {
                throw new IllegalArgumentException(
                    String.format("Failed to access type of field #%d (of %d) of Record type %s", index, items.length, ClassUtil.nameOf(type)), error2
                );
            }

            values[index] = new JDK14Util$RawTypeName(type2, text);
        }

        return values;
    }

    public Object[] recordComponents(Class type) {
        try {
            return (Object[])this.RECORD_GET_RECORD_COMPONENTS.invoke(type, null);
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Failed to access RecordComponents of type ");
            builder.append(ClassUtil.nameOf(type));
            throw new IllegalArgumentException(builder.toString());
        }
    }
}
