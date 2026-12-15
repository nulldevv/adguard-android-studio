package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;
import java.util.regex.Pattern;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$2 extends BasicPolymorphicTypeValidator$TypeMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final Pattern val$patternForBase;

    public BasicPolymorphicTypeValidator$Builder$2(BasicPolymorphicTypeValidator$Builder this$0, Pattern val$patternForBase) {
        this.this$0 = this$0;
        this.val$patternForBase = val$patternForBase;
    }

    public boolean match(MapperConfig mapperConfig, Class type) {
        return this.val$patternForBase.matcher(type.getName()).matches();
    }
}
