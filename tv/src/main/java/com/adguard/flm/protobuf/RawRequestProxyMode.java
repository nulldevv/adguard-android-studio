package com.adguard.flm.protobuf;

import com.squareup.wire.c;
import com.squareup.wire.q;
import com.squareup.wire.y;
import com.squareup.wire.z;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public enum RawRequestProxyMode implements z {
    USE_SYSTEM_PROXY(0),
    NO_PROXY(1),
    USE_CUSTOM_PROXY(2);

    private final int value;
    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            kotlin.jvm.internal.G.b(RawRequestProxyMode.class), y.PROTO_3, USE_SYSTEM_PROXY);

    RawRequestProxyMode(int value) {
        this.value = value;
    }

    @Override
    public int getValue() {
        return value;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    public static RawRequestProxyMode fromValue(int value) {
        return Companion.fromValue(value);
    }

    public static final class Companion {
        private Companion() {}

        public Companion(h marker) {
            this();
        }

        public RawRequestProxyMode fromValue(int value) {
            switch (value) {
                case 0: return USE_SYSTEM_PROXY;
                case 1: return NO_PROXY;
                case 2: return USE_CUSTOM_PROXY;
                default: return null;
            }
        }
    }

    public static final class Companion$ADAPTER$1 extends c {
        public Companion$ADAPTER$1(KClass type, y syntax, RawRequestProxyMode identity) {
            super(type, syntax, identity);
        }

        @Override
        public RawRequestProxyMode fromValue(int value) {
            return RawRequestProxyMode.fromValue(value);
        }
    }
}
