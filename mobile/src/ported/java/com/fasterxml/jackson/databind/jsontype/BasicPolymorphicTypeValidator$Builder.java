package com.fasterxml.jackson.databind.jsontype;

/** BasicPolymorphicTypeValidator.java */
public class BasicPolymorphicTypeValidator$Builder {
    protected java.util.List _baseTypeMatchers;
    protected java.util.Set _invalidBaseTypes;
    protected java.util.List _subTypeClassMatchers;
    protected java.util.List _subTypeNameMatchers;

    public BasicPolymorphicTypeValidator$Builder() {}

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder _appendBaseMatcher(com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher typeMatcher) {
        java.util.List list = this._baseTypeMatchers;
        if (list != null) {
            java.util.List list2 = this._baseTypeMatchers;
            list2.add((Object) typeMatcher);
            return this;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this._baseTypeMatchers = arrayList;
        java.util.List list3 = this._baseTypeMatchers;
        list3.add((Object) typeMatcher);
        return this;
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder _appendSubClassMatcher(com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher typeMatcher) {
        java.util.List list = this._subTypeClassMatchers;
        if (list != null) {
            java.util.List list2 = this._subTypeClassMatchers;
            list2.add((Object) typeMatcher);
            return this;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this._subTypeClassMatchers = arrayList;
        java.util.List list3 = this._subTypeClassMatchers;
        list3.add((Object) typeMatcher);
        return this;
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder _appendSubNameMatcher(com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher nameMatcher) {
        java.util.List list = this._subTypeNameMatchers;
        if (list != null) {
            java.util.List list2 = this._subTypeNameMatchers;
            list2.add((Object) nameMatcher);
            return this;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this._subTypeNameMatchers = arrayList;
        java.util.List list3 = this._subTypeNameMatchers;
        list3.add((Object) nameMatcher);
        return this;
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfBaseType(com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher typeMatcher) {
        return this._appendBaseMatcher(typeMatcher);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfBaseType(Class type) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1(this, type);
        return this._appendBaseMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfBaseType(String text) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3(this, text);
        return this._appendBaseMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfBaseType(java.util.regex.Pattern pattern) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$2 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$2(this, pattern);
        return this._appendBaseMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfSubType(com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher typeMatcher) {
        return this._appendSubClassMatcher(typeMatcher);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfSubType(Class type) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$4 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$4(this, type);
        return this._appendSubClassMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfSubType(String text) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6(this, text);
        return this._appendSubNameMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfSubType(java.util.regex.Pattern pattern) {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5(this, pattern);
        return this._appendSubNameMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder allowIfSubTypeIsArray() {
        com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$7 item = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$7(this);
        return this._appendSubClassMatcher((com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher) item);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator build() {
        java.util.Set set = this._invalidBaseTypes;
        java.util.List list = this._baseTypeMatchers;
        if (list != null) {
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[0];
            Object[] array2 = list.toArray((Object[]) array);
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array3 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) array2;
            java.util.List list2 = this._subTypeNameMatchers;
            if (list2 != null) {
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[] array4 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[0];
                Object[] array5 = list2.toArray((Object[]) array4);
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[] array6 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) array5;
                java.util.List list3 = this._subTypeClassMatchers;
                if (list3 != null) {
                    com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array7 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[0];
                    Object[] array8 = list3.toArray((Object[]) array7);
                    com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array9 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) array8;
                    return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, array3, array6, array9);
                }
                return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, array3, array6, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null);
            }
            java.util.List list4 = this._subTypeClassMatchers;
            if (list4 != null) {
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array10 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[0];
                Object[] array11 = list4.toArray((Object[]) array10);
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array12 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) array11;
                return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, array3, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) null, array12);
            }
            return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, array3, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) null, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null);
        }
        java.util.List list5 = this._subTypeNameMatchers;
        if (list5 != null) {
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[] array13 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[0];
            Object[] array14 = list5.toArray((Object[]) array13);
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[] array15 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) array14;
            java.util.List list6 = this._subTypeClassMatchers;
            if (list6 != null) {
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array16 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[0];
                Object[] array17 = list6.toArray((Object[]) array16);
                com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array18 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) array17;
                return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null, array15, array18);
            }
            return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null, array15, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null);
        }
        java.util.List list7 = this._subTypeClassMatchers;
        if (list7 != null) {
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array19 = new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[0];
            Object[] array20 = list7.toArray((Object[]) array19);
            com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[] array21 = (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) array20;
            return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) null, array21);
        }
        return new com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator(set, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher[]) null, (com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher[]) null);
    }

    public com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder denyForExactBaseType(Class type) {
        java.util.Set set = this._invalidBaseTypes;
        if (set != null) {
            java.util.Set set2 = this._invalidBaseTypes;
            set2.add((Object) type);
            return this;
        }
        java.util.HashSet hashSet = new java.util.HashSet();
        this._invalidBaseTypes = hashSet;
        java.util.Set set3 = this._invalidBaseTypes;
        set3.add((Object) type);
        return this;
    }
}
