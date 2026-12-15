package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$1 extends BasicPolymorphicTypeValidator$TypeMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final Class val$baseOfBase;

    public BasicPolymorphicTypeValidator$Builder$1(BasicPolymorphicTypeValidator$Builder this$0, Class val$baseOfBase) {
        this.this$0 = this$0;
        this.val$baseOfBase = val$baseOfBase;
    }

    public boolean match(MapperConfig mapperConfig, Class type) {
        return this.val$baseOfBase.isAssignableFrom(type);
    }
}
