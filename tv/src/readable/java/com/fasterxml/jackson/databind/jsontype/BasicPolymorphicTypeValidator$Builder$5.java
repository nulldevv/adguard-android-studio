package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher;
import java.util.regex.Pattern;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$5 extends BasicPolymorphicTypeValidator$NameMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final Pattern val$patternForSubType;

    public BasicPolymorphicTypeValidator$Builder$5(BasicPolymorphicTypeValidator$Builder this$0, Pattern val$patternForSubType) {
        this.this$0 = this$0;
        this.val$patternForSubType = val$patternForSubType;
    }

    public boolean match(MapperConfig mapperConfig, String text) {
        return this.val$patternForSubType.matcher(text).matches();
    }
}
