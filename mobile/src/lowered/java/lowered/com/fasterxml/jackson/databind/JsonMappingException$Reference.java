package lowered.com.fasterxml.jackson.databind;

/** JsonMappingException.java (com.fasterxml.jackson.databind.JsonMappingException$Reference) */
public final class JsonMappingException$Reference {
    public static final long serialVersionUID = 2L;
    public String _desc;
    public String _fieldName;
    /** Ljava/lang/Object; */
    public transient Object _from;
    public int _index;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index = i0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index = i0;
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._from = arg1;
        return;
    }

    /** <init>(Ljava/lang/Object;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._from = arg1;
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index = arg2;
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index = i0;
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._from = arg1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._fieldName = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "Cannot pass null fieldName";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._desc;
                    if (o0 != null) { block = 18; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._from;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = "UNKNOWN";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 12; continue;
                case 3:
                    i2 = (o1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    block = 6; continue;
                case 5:
                    o1 = ((api.java.lang.Object) o1).$getClass();
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    i3 = ((api.java.lang.Class) o1).isArray();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.lang.Class) o1).getComponentType();
                    i2 = i2 + 1;
                    block = 7; continue;
                case 9:
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 10:
                    i2 = i2 + -1;
                    if (i2 < 0) { block = 12; continue; }
                case 11:
                    o1 = "[]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 10; continue;
                case 12:
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._fieldName;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    i1 = 34;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o2 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._fieldName;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    block = 17; continue;
                case 14:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index;
                    if (i1 < 0) { block = 16; continue; }
                case 15:
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    block = 17; continue;
                case 16:
                    i1 = 63;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                case 17:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._desc = o0;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._desc;
                    return o0;
            }
        }
    }

    /** getFieldName()Ljava/lang/String; */
    public static Object getFieldName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._fieldName;
        return o0;
    }

    /** getFrom()Ljava/lang/Object; */
    public static Object getFrom(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._from;
        return o0;
    }

    /** getIndex()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index;
        return i0;
    }

    /** setDescription(Ljava/lang/String;)V */
    public static void setDescription(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._desc = arg1;
        return;
    }

    /** setFieldName(Ljava/lang/String;)V */
    public static void setFieldName(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._fieldName = arg1;
        return;
    }

    /** setIndex(I)V */
    public static void setIndex(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self)._index = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self).getDescription();
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) self).getDescription();
        return self;
    }
}
