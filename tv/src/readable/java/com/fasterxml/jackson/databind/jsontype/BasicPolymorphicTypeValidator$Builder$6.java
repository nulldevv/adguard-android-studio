package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$NameMatcher;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$6 extends BasicPolymorphicTypeValidator$NameMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final String val$prefixForSubType;

    public BasicPolymorphicTypeValidator$Builder$6(BasicPolymorphicTypeValidator$Builder this$0, String val$prefixForSubType) {
        this.this$0 = this$0;
        this.val$prefixForSubType = val$prefixForSubType;
    }

    public boolean match(MapperConfig mapperConfig, String text) {
        return text.startsWith(this.val$prefixForSubType);
    }
}
