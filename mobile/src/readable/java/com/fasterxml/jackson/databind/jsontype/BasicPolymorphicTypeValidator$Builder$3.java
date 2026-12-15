package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$TypeMatcher;

/** BasicPolymorphicTypeValidator.java */
class BasicPolymorphicTypeValidator$Builder$3 extends BasicPolymorphicTypeValidator$TypeMatcher {
    final BasicPolymorphicTypeValidator$Builder this$0;
    final String val$prefixForBase;

    public BasicPolymorphicTypeValidator$Builder$3(BasicPolymorphicTypeValidator$Builder this$0, String val$prefixForBase) {
        this.this$0 = this$0;
        this.val$prefixForBase = val$prefixForBase;
    }

    public boolean match(MapperConfig mapperConfig, Class type) {
        return type.getName().startsWith(this.val$prefixForBase);
    }
}
