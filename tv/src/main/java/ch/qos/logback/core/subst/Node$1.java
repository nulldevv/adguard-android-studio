package ch.qos.logback.core.subst;

class Node$1 {
    private Node$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$subst$Node$Type;

    static {
        int[] caseByOrdinal = new int[Node$Type.values().length];
        $SwitchMap$ch$qos$logback$core$subst$Node$Type = caseByOrdinal;

        try {
            caseByOrdinal[Node$Type.LITERAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$subst$Node$Type[Node$Type.VARIABLE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
