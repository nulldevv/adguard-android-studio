package ch.qos.logback.core.joran.action;

class ActionUtil$1 {
    private ActionUtil$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;

    static {
        int[] caseByOrdinal = new int[ActionUtil$Scope.values().length];
        $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope = caseByOrdinal;

        try {
            caseByOrdinal[ActionUtil$Scope.LOCAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[ActionUtil$Scope.CONTEXT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[ActionUtil$Scope.SYSTEM.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
