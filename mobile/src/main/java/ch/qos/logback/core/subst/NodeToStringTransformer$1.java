package ch.qos.logback.core.subst;

class NodeToStringTransformer$1 {
    private NodeToStringTransformer$1() {}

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
