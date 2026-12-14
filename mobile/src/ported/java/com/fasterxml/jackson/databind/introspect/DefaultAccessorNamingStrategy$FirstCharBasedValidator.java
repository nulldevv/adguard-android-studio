package com.fasterxml.jackson.databind.introspect;

/** DefaultAccessorNamingStrategy.java */
public class DefaultAccessorNamingStrategy$FirstCharBasedValidator implements com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator {
    private final boolean _allowLowerCaseFirstChar;
    private final boolean _allowNonLetterFirstChar;

    public DefaultAccessorNamingStrategy$FirstCharBasedValidator(boolean flag, boolean flag2) {
        this._allowLowerCaseFirstChar = flag;
        this._allowNonLetterFirstChar = flag2;
    }

    public static com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator forFirstNameRule(boolean flag, boolean flag2) {
        if (flag) {
            com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator firstCharBasedValidator = new com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator(flag, flag2);
            return firstCharBasedValidator;
        }
        if (flag2) {
            com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator firstCharBasedValidator2 = new com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator(flag, flag2);
            return firstCharBasedValidator2;
        }
        return null;
    }

    public boolean accept(char value, String text, int value2) {
        boolean flag = Character.isLetter(value);
        if (!flag) {
            return this._allowNonLetterFirstChar;
        }
        boolean flag2 = this._allowLowerCaseFirstChar;
        if (flag2) {
            return true;
        }
        boolean flag3 = Character.isLowerCase(value);
        if (flag3) {
            return false;
        }
        return true;
    }
}
