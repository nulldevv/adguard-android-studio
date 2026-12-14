package com.squareup.wire;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Wire field metadata read at runtime. The class and enum names match the DEX API. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface A {
    String adapter();
    String declaredName() default "";
    String jsonName() default "";
    String keyAdapter() default "";
    a label() default a.OPTIONAL;
    String oneofName() default "";
    boolean redacted() default false;
    int schemaIndex() default -1;
    int tag();

    enum a {
        REQUIRED, OPTIONAL, REPEATED, ONE_OF, PACKED, OMIT_IDENTITY;

        private static final u6.a $ENTRIES = u6.b.a(values());

        public static u6.a getEntries() {
            return $ENTRIES;
        }

        public boolean isOneOf() {
            return this == ONE_OF;
        }

        public boolean isPacked() {
            return this == PACKED;
        }

        public boolean isRepeated() {
            return this == REPEATED || this == PACKED;
        }
    }
}
