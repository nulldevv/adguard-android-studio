package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.TypeParser */
public final class TypeParser {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public Object _factory;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeFactory;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._factory = arg1;
        return;
    }

    /** _problem(Lcom/fasterxml/jackson/databind/type/TypeParser$MyTokenizer;Ljava/lang/String;)Ljava/lang/IllegalArgumentException; */
    public static Object _problem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).getAllInput();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).getRemainingInput();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        arg2 = "Failed to parse type \'%s\' (remaining: \'%s\'): %s";
        arg1 = api.java.lang.String.format(arg2, arg1);
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        return o0;
    }

    /** findClass(Ljava/lang/String;Lcom/fasterxml/jackson/databind/type/TypeParser$MyTokenizer;)Ljava/lang/Class; */
    public static Object findClass(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._factory;
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findClass(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot locate class \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\', problem: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._problem(arg2, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object parse(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer.$allocate();
                    arg1 = ((api.java.lang.String) arg1).trim();
                    ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) o0).$init(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self).parseType(o0);
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) o0).hasMoreTokens();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = "Unexpected tokens after complete type";
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._problem(o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseType(Lcom/fasterxml/jackson/databind/type/TypeParser$MyTokenizer;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object parseType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).hasMoreTokens();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).nextToken();
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self).findClass(o0, arg1);
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).hasMoreTokens();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).nextToken();
                    o3 = "<";
                    i3 = ((api.java.lang.String) o3).$equals(o1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self).parseTypes(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$4(o0, arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._factory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1)._fromClass(o2, o0, arg1);
                    return arg1;
                case 4:
                    ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).pushBack(o1);
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._factory;
                    o1 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1)._fromClass(o2, o0, o1);
                    return arg1;
                case 6:
                    o0 = "Unexpected end-of-string";
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._problem(arg1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseTypes(Lcom/fasterxml/jackson/databind/type/TypeParser$MyTokenizer;)Ljava/util/List; */
    public static Object parseTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).hasMoreTokens();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self).parseType(arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).hasMoreTokens();
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeParser$MyTokenizer) arg1).nextToken();
                    o2 = ">";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o2 = ",";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Unexpected token \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\', expected \',\' or \'>\')";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._problem(arg1, o0);
                    throw (Throwable) arg1;
                case 8:
                    o0 = "Unexpected end-of-string";
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._problem(arg1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withFactory(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/type/TypeParser; */
    public static Object withFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeParser) self)._factory;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeParser.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.TypeParser) o0).$init(arg1);
                case 3:
                    return o0;
            }
        }
    }
}
