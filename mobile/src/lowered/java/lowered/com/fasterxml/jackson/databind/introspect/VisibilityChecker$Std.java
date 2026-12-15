package lowered.com.fasterxml.jackson.databind.introspect;

/** VisibilityChecker.java (com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) */
public final class VisibilityChecker$Std {
    /** Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object DEFAULT;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _creatorMinLevel;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _fieldMinLevel;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _getterMinLevel;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _isGetterMinLevel;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _setterMinLevel;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PUBLIC_ONLY;
        o4 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.ANY;
        o0 = o6;
        o1 = o5;
        o2 = o5;
        o3 = o4;
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
        api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT = o6;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._getterMinLevel;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._isGetterMinLevel;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._setterMinLevel;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._creatorMinLevel;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._fieldMinLevel;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel = arg1;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel = arg1;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel = arg3;
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel = arg4;
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonAutoDetect;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).getterVisibility();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel = o0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).isGetterVisibility();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel = o0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).setterVisibility();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel = o0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).creatorVisibility();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel = o0;
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).fieldVisibility();
        ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel = arg1;
        return;
    }

    /** _defaultOrOverride(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object _defaultOrOverride(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    return arg2;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object construct(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).withOverrides(arg1);
        return arg1;
    }

    /** defaultInstance()Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object defaultInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
        return o0;
    }

    /** _with(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object _with(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    if (arg1 != o0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    if (arg2 != o0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    if (arg3 != o0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    if (arg4 != o0) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    if (arg5 != o0) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** isCreatorVisible(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Z */
    public static int isCreatorVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg1).getMember();
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).isCreatorVisible(arg1);
        return iA1;
    }

    /** isCreatorVisible(Ljava/lang/reflect/Member;)Z */
    public static int isCreatorVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
        iA1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).isVisible(arg1);
        return iA1;
    }

    /** isFieldVisible(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Z */
    public static int isFieldVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) arg1).getAnnotated();
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).isFieldVisible(arg1);
        return iA1;
    }

    /** isFieldVisible(Ljava/lang/reflect/Field;)Z */
    public static int isFieldVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
        iA1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).isVisible(arg1);
        return iA1;
    }

    /** isGetterVisible(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isGetterVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getAnnotated();
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).isGetterVisible(arg1);
        return iA1;
    }

    /** isGetterVisible(Ljava/lang/reflect/Method;)Z */
    public static int isGetterVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
        iA1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).isVisible(arg1);
        return iA1;
    }

    /** isIsGetterVisible(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isIsGetterVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getAnnotated();
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).isIsGetterVisible(arg1);
        return iA1;
    }

    /** isIsGetterVisible(Ljava/lang/reflect/Method;)Z */
    public static int isIsGetterVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
        iA1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).isVisible(arg1);
        return iA1;
    }

    /** isSetterVisible(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isSetterVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getAnnotated();
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).isSetterVisible(arg1);
        return iA1;
    }

    /** isSetterVisible(Ljava/lang/reflect/Method;)Z */
    public static int isSetterVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
        iA1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).isVisible(arg1);
        return iA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
        o1 = "[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** with(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/annotation/JsonAutoDetect;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).getterVisibility();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).isGetterVisibility();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).setterVisibility();
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).creatorVisibility();
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).fieldVisibility();
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, arg1);
                    o2 = self;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o2)._with(o3, o4, o5, o6, o7);
                    return arg1;
                case 2:
                    return self;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/annotation/JsonAutoDetect;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object with$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).with$2(arg1);
        return arg1;
    }

    /** withCreatorVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withCreatorVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._creatorMinLevel;
                case 2:
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    if (arg1 != o4) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** withCreatorVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withCreatorVisibility$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withCreatorVisibility(arg1);
        return arg1;
    }

    /** withFieldVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withFieldVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._fieldMinLevel;
                case 2:
                    o5 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    if (arg1 != o5) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** withFieldVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withFieldVisibility$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withFieldVisibility(arg1);
        return arg1;
    }

    /** withGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withGetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._getterMinLevel;
                case 2:
                    o1 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    if (arg1 != o1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** withGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withGetterVisibility$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withGetterVisibility(arg1);
        return arg1;
    }

    /** withIsGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withIsGetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._isGetterMinLevel;
                case 2:
                    o2 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    if (arg1 != o2) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** withIsGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withIsGetterVisibility$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withIsGetterVisibility(arg1);
        return arg1;
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).getGetterVisibility();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).getIsGetterVisibility();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).getSetterVisibility();
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).getCreatorVisibility();
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).getFieldVisibility();
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._defaultOrOverride(o0, arg1);
                    o2 = self;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o2)._with(o3, o4, o5, o6, o7);
                    return arg1;
                case 2:
                    return self;
            }
        }
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withOverrides$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withOverrides(arg1);
        return arg1;
    }

    /** withSetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withSetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) arg1)._setterMinLevel;
                case 2:
                    o3 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._setterMinLevel;
                    if (arg1 != o3) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._getterMinLevel;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._isGetterMinLevel;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._creatorMinLevel;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self)._fieldMinLevel;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** withSetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withSetterVisibility$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withSetterVisibility(arg1);
        return arg1;
    }

    /** withVisibility(Lcom/fasterxml/jackson/annotation/PropertyAccessor;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker$Std; */
    public static Object withVisibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    return self;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).with(arg2);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withIsGetterVisibility(arg2);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withFieldVisibility(arg2);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withCreatorVisibility(arg2);
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withSetterVisibility(arg2);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withGetterVisibility(arg2);
                    return arg1;
            }
        }
    }

    /** withVisibility(Lcom/fasterxml/jackson/annotation/PropertyAccessor;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object withVisibility$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std) self).withVisibility(arg1, arg2);
        return arg1;
    }
}
