package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$7 extends BasicPolymorphicTypeValidator$TypeMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;

    public BasicPolymorphicTypeValidator$Builder$7(BasicPolymorphicTypeValidator$Builder this$0) {
        this.this$0 = this$0;
    }

    public boolean match(MapperConfig mapperConfig, Class type) {
        return type.isArray();
    }
}
