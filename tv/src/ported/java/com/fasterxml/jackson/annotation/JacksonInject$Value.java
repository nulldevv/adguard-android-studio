package com.fasterxml.jackson.annotation;

/** JacksonInject.java */
public class JacksonInject$Value implements com.fasterxml.jackson.annotation.JacksonAnnotationValue, java.io.Serializable {
    protected static final com.fasterxml.jackson.annotation.JacksonInject$Value EMPTY;
    private static final long serialVersionUID = 1L;
    protected final Object _id;
    protected final Boolean _useInput;

    static {
        com.fasterxml.jackson.annotation.JacksonInject$Value value = new com.fasterxml.jackson.annotation.JacksonInject$Value((Object) null, (Boolean) null);
        EMPTY = value;
    }

    public JacksonInject$Value(Object object, Boolean item) {
        this._id = object;
        this._useInput = item;
    }

    private static boolean _empty(Object object, Boolean item) {
        if (object != null) {
            return false;
        }
        if (item != null) {
            return false;
        }
        return true;
    }

    public static com.fasterxml.jackson.annotation.JacksonInject$Value construct(Object object, Boolean item) {
        boolean flag = "".equals(object);
        if (!flag) {
            boolean flag2 = com.fasterxml.jackson.annotation.JacksonInject$Value._empty(object, item);
            if (!flag2) {
                return new com.fasterxml.jackson.annotation.JacksonInject$Value(object, item);
            }
            return com.fasterxml.jackson.annotation.JacksonInject$Value.EMPTY;
        }
        boolean flag3 = com.fasterxml.jackson.annotation.JacksonInject$Value._empty((Object) null, item);
        if (!flag3) {
            return new com.fasterxml.jackson.annotation.JacksonInject$Value((Object) null, item);
        }
        return com.fasterxml.jackson.annotation.JacksonInject$Value.EMPTY;
    }

    public static com.fasterxml.jackson.annotation.JacksonInject$Value empty() {
        return com.fasterxml.jackson.annotation.JacksonInject$Value.EMPTY;
    }

    public static com.fasterxml.jackson.annotation.JacksonInject$Value forId(Object object) {
        return com.fasterxml.jackson.annotation.JacksonInject$Value.construct(object, (Boolean) null);
    }

    public static com.fasterxml.jackson.annotation.JacksonInject$Value from(com.fasterxml.jackson.annotation.JacksonInject jacksonInject) {
        if (jacksonInject != null) {
            String text = jacksonInject.value();
            com.fasterxml.jackson.annotation.OptBoolean optBoolean = jacksonInject.useInput();
            Boolean item = optBoolean.asBoolean();
            return com.fasterxml.jackson.annotation.JacksonInject$Value.construct((Object) text, item);
        }
        return com.fasterxml.jackson.annotation.JacksonInject$Value.EMPTY;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = this.getClass();
                if (type != type2) {
                    return false;
                }
                com.fasterxml.jackson.annotation.JacksonInject$Value value = (com.fasterxml.jackson.annotation.JacksonInject$Value) object;
                Boolean item = this._useInput;
                Boolean item2 = value._useInput;
                boolean flag = com.fasterxml.jackson.annotation.OptBoolean.equals(item, item2);
                if (!flag) {
                    return false;
                }
                Object object2 = this._id;
                if (object2 != null) {
                    Object object3 = value._id;
                    return object2.equals(object3);
                }
                Object object4 = value._id;
                if (object4 != null) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public Object getId() {
        return this._id;
    }

    public Boolean getUseInput() {
        return this._useInput;
    }

    public boolean hasId() {
        Object object = this._id;
        if (object == null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object object = this._id;
        if (object == null) {
            Boolean item = this._useInput;
            if (item == null) {
                return 1;
            }
            int value = item.hashCode();
            return (1 + value);
        }
        int value2 = object.hashCode();
        int value3 = (1 + value2);
        Boolean item2 = this._useInput;
        if (item2 == null) {
            return value3;
        }
        int value4 = item2.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        Object object = this._id;
        Boolean item = this._useInput;
        Object[] array = new Object[] {object, item};
        return String.format("JacksonInject.Value(id=%s,useInput=%s)", array);
    }

    public Class valueFor() {
        return com.fasterxml.jackson.annotation.JacksonInject.class;
    }

    public boolean willUseInput(boolean flag) {
        Boolean item = this._useInput;
        if (item != null) {
            return item.booleanValue();
        }
        return flag;
    }

    public com.fasterxml.jackson.annotation.JacksonInject$Value withId(Object object) {
        if (object != null) {
            Object object2 = this._id;
            boolean flag = object.equals(object2);
            if (!flag) {
                Boolean item = this._useInput;
                return new com.fasterxml.jackson.annotation.JacksonInject$Value(object, item);
            }
            return this;
        }
        Object object3 = this._id;
        if (object3 != null) {
            Boolean item2 = this._useInput;
            return new com.fasterxml.jackson.annotation.JacksonInject$Value(object, item2);
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JacksonInject$Value withUseInput(Boolean item) {
        if (item != null) {
            Boolean item2 = this._useInput;
            boolean flag = item.equals((Object) item2);
            if (!flag) {
                Object object = this._id;
                return new com.fasterxml.jackson.annotation.JacksonInject$Value(object, item);
            }
            return this;
        }
        Boolean item3 = this._useInput;
        if (item3 != null) {
            Object object2 = this._id;
            return new com.fasterxml.jackson.annotation.JacksonInject$Value(object2, item);
        }
        return this;
    }
}
