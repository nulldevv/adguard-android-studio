package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Base;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity;
import java.io.Serializable;
import java.util.Set;

public class BasicPolymorphicTypeValidator extends PolymorphicTypeValidator$Base implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final BasicPolymorphicTypeValidator$TypeMatcher[] _baseTypeMatchers;
    protected final Set _invalidBaseTypes;
    protected final BasicPolymorphicTypeValidator$TypeMatcher[] _subClassMatchers;
    protected final BasicPolymorphicTypeValidator$NameMatcher[] _subTypeNameMatchers;

    public BasicPolymorphicTypeValidator(Set set, BasicPolymorphicTypeValidator$TypeMatcher[] values, BasicPolymorphicTypeValidator$NameMatcher[] values2, BasicPolymorphicTypeValidator$TypeMatcher[] values3) {
        this._invalidBaseTypes = set;
        this._baseTypeMatchers = values;
        this._subTypeNameMatchers = values2;
        this._subClassMatchers = values3;
    }

    public static BasicPolymorphicTypeValidator$Builder builder() {
        return new BasicPolymorphicTypeValidator$Builder();
    }

    public PolymorphicTypeValidator$Validity validateBaseType(MapperConfig mapperConfig, JavaType javaType) {
        Class rawClass = javaType.getRawClass();
        Set set = this._invalidBaseTypes;
        if (set != null && set.contains(rawClass)) {
            return PolymorphicTypeValidator$Validity.DENIED;
        } else {
            BasicPolymorphicTypeValidator$TypeMatcher[] values = this._baseTypeMatchers;
            if (values != null) {
                int number = values.length;

                for (int index = 0; index < number; index++) {
                    if (values[index].match(mapperConfig, rawClass)) {
                        return PolymorphicTypeValidator$Validity.ALLOWED;
                    }
                }
            }

            return PolymorphicTypeValidator$Validity.INDETERMINATE;
        }
    }

    public PolymorphicTypeValidator$Validity validateSubClassName(MapperConfig mapperConfig, JavaType javaType, String text) {
        BasicPolymorphicTypeValidator$NameMatcher[] values = this._subTypeNameMatchers;
        if (values != null) {
            int number = values.length;

            for (int index = 0; index < number; index++) {
                if (values[index].match(mapperConfig, text)) {
                    return PolymorphicTypeValidator$Validity.ALLOWED;
                }
            }
        }

        return PolymorphicTypeValidator$Validity.INDETERMINATE;
    }

    public PolymorphicTypeValidator$Validity validateSubType(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
        if (this._subClassMatchers != null) {
            Class rawClass = javaType2.getRawClass();
            BasicPolymorphicTypeValidator$TypeMatcher[] values = this._subClassMatchers;
            int number = values.length;

            for (int index = 0; index < number; index++) {
                if (values[index].match(mapperConfig, rawClass)) {
                    return PolymorphicTypeValidator$Validity.ALLOWED;
                }
            }
        }

        return PolymorphicTypeValidator$Validity.INDETERMINATE;
    }
}
