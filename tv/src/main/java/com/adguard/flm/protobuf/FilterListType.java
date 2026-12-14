package com.adguard.flm.protobuf;

import com.squareup.wire.c;
import com.squareup.wire.q;
import com.squareup.wire.y;
import com.squareup.wire.z;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public enum FilterListType implements z {
    STANDARD(0),
    DNS(1),
    MISC(2);

    private final int value;
    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            kotlin.jvm.internal.G.b(FilterListType.class), y.PROTO_3, STANDARD);

    FilterListType(int value) {
        this.value = value;
    }

    @Override
    public int getValue() {
        return value;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    public static FilterListType fromValue(int value) {
        return Companion.fromValue(value);
    }

    public static final class Companion {
        private Companion() {}

        public Companion(h marker) {
            this();
        }

        public FilterListType fromValue(int value) {
            switch (value) {
                case 0: return STANDARD;
                case 1: return DNS;
                case 2: return MISC;
                default: return null;
            }
        }
    }

    public static final class Companion$ADAPTER$1 extends c {
        public Companion$ADAPTER$1(KClass type, y syntax, FilterListType identity) {
            super(type, syntax, identity);
        }

        @Override
        public FilterListType fromValue(int value) {
            return FilterListType.fromValue(value);
        }
    }
}
