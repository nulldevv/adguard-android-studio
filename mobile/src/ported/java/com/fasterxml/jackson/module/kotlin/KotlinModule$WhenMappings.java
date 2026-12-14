package com.fasterxml.jackson.module.kotlin;

public final class KotlinModule$WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    private KotlinModule$WhenMappings() {}

    static {
        com.fasterxml.jackson.module.kotlin.SingletonSupport[] array = com.fasterxml.jackson.module.kotlin.SingletonSupport.values();
        int length = array.length;
        int[] array2 = new int[length];
        $EnumSwitchMapping$0 = array2;
        com.fasterxml.jackson.module.kotlin.SingletonSupport singletonSupport = com.fasterxml.jackson.module.kotlin.SingletonSupport.DISABLED;
        int value = ((Enum) singletonSupport).ordinal();
        array2[value] = 1;
        com.fasterxml.jackson.module.kotlin.SingletonSupport singletonSupport2 = com.fasterxml.jackson.module.kotlin.SingletonSupport.CANONICALIZE;
        int value2 = ((Enum) singletonSupport2).ordinal();
        array2[value2] = 2;
    }
}
