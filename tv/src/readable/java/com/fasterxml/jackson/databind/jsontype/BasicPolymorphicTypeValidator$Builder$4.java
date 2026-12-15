package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$4 extends BasicPolymorphicTypeValidator$TypeMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final Class val$subTypeBase;

    public BasicPolymorphicTypeValidator$Builder$4(BasicPolymorphicTypeValidator$Builder this$0, Class val$subTypeBase) {
        this.this$0 = this$0;
        this.val$subTypeBase = val$subTypeBase;
    }

    public boolean match(MapperConfig mapperConfig, Class type) {
        return this.val$subTypeBase.isAssignableFrom(type);
    }
}
