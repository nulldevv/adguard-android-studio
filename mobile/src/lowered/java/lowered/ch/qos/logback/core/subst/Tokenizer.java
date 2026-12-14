package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.Tokenizer */
public final class Tokenizer {
    public String pattern;
    public int patternLength;
    public int pointer;
    /** Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public Object state;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.LITERAL_STATE;
        ((api.ch.qos.logback.core.subst.Tokenizer) self).state = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.subst.Tokenizer) self).pointer = i0;
        ((api.ch.qos.logback.core.subst.Tokenizer) self).pattern = arg1;
        iA1 = ((api.java.lang.String) arg1).length();
        ((api.ch.qos.logback.core.subst.Tokenizer) self).patternLength = iA1;
        return;
    }

    /** addLiteralToken(Ljava/util/List;Ljava/lang/StringBuilder;)V */
    public static void addLiteralToken(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuilder) arg2).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.ch.qos.logback.core.subst.Token.$allocate();
                    o1 = api.ch.qos.logback.core.subst.Token$Type.LITERAL;
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.subst.Token) o0).$init(o1, arg2);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }

    /** handleDefaultValueState(CLjava/util/List;Ljava/lang/StringBuilder;)V */
    public static void handleDefaultValueState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 36;
                    i1 = 0;
                    o1 = null;
                    i2 = 58;
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i0 = 45;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 123;
                    ((api.java.lang.StringBuilder) arg3).append$3(i2);
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) arg3).append$3(arg1);
                case 4:
                    oA1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.LITERAL_STATE;
                case 5:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).state = oA1;
                    block = 10; continue;
                case 6:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    ((api.java.lang.StringBuilder) arg3).setLength(i1);
                    oA1 = api.ch.qos.logback.core.subst.Token.CURLY_LEFT_TOKEN;
                case 7:
                    ((api.java.util.List) arg2).add(oA1);
                    block = 4; continue;
                case 8:
                    oA1 = api.ch.qos.logback.core.subst.Token.DEFAULT_SEP_TOKEN;
                    block = 7; continue;
                case 9:
                    ((api.java.lang.StringBuilder) arg3).append$3(i2);
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    ((api.java.lang.StringBuilder) arg3).setLength(i1);
                    oA1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.START_STATE;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** handleLiteralState(CLjava/util/List;Ljava/lang/StringBuilder;)V */
    public static void handleLiteralState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 36;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 58;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 123;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 125;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    ((api.java.lang.StringBuilder) arg3).append$3(arg1);
                    block = 11; continue;
                case 5:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    oA1 = api.ch.qos.logback.core.subst.Token.CURLY_RIGHT_TOKEN;
                case 6:
                    ((api.java.util.List) arg2).add(oA1);
                    ((api.java.lang.StringBuilder) arg3).setLength(i1);
                    block = 11; continue;
                case 7:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    oA1 = api.ch.qos.logback.core.subst.Token.CURLY_LEFT_TOKEN;
                    block = 6; continue;
                case 8:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    ((api.java.lang.StringBuilder) arg3).setLength(i1);
                    oA1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.DEFAULT_VAL_STATE;
                case 9:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).state = oA1;
                    block = 11; continue;
                case 10:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(arg2, arg3);
                    ((api.java.lang.StringBuilder) arg3).setLength(i1);
                    oA1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.START_STATE;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** handleStartState(CLjava/util/List;Ljava/lang/StringBuilder;)V */
    public static void handleStartState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 123;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.ch.qos.logback.core.subst.Token.START_TOKEN;
                    ((api.java.util.List) arg2).add(oA1);
                    block = 3; continue;
                case 2:
                    iA2 = 36;
                    ((api.java.lang.StringBuilder) arg3).append$3(iA2);
                    ((api.java.lang.StringBuilder) arg3).append$3(arg1);
                case 3:
                    oA1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.LITERAL_STATE;
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).state = oA1;
                    return;
            }
        }
    }

    /** tokenize()Ljava/util/List; */
    public static Object tokenize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                case 1:
                    i2 = ((api.ch.qos.logback.core.subst.Tokenizer) self).pointer;
                    i3 = ((api.ch.qos.logback.core.subst.Tokenizer) self).patternLength;
                    i4 = 3;
                    i5 = 2;
                    i6 = 1;
                    if (i2 >= i3) { block = 9; continue; }
                case 2:
                    o3 = ((api.ch.qos.logback.core.subst.Tokenizer) self).pattern;
                    i2 = ((api.java.lang.String) o3).charAt(i2);
                    i3 = ((api.ch.qos.logback.core.subst.Tokenizer) self).pointer;
                    i3 = i3 + i6;
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).pointer = i3;
                    o3 = api.ch.qos.logback.core.subst.Tokenizer$1.$SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState;
                    o7 = ((api.ch.qos.logback.core.subst.Tokenizer) self).state;
                    i7 = ((api.java.lang.Enum) o7).ordinal();
                    i3 = ((int[]) o3)[i7];
                    if (i3 == i6) { block = 8; continue; }
                case 3:
                    if (i3 == i5) { block = 7; continue; }
                case 4:
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).handleDefaultValueState(i2, o0, o1);
                    block = 1; continue;
                case 7:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).handleStartState(i2, o0, o1);
                    block = 1; continue;
                case 8:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).handleLiteralState(i2, o0, o1);
                    block = 1; continue;
                case 9:
                    o2 = api.ch.qos.logback.core.subst.Tokenizer$1.$SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState;
                    o3 = ((api.ch.qos.logback.core.subst.Tokenizer) self).state;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i2 = ((int[]) o2)[i3];
                    if (i2 == i6) { block = 15; continue; }
                case 10:
                    if (i2 == i5) { block = 16; continue; }
                case 11:
                    if (i2 == i4) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    i2 = 58;
                case 14:
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                case 15:
                    ((api.ch.qos.logback.core.subst.Tokenizer) self).addLiteralToken(o0, o1);
                    block = 17; continue;
                case 16:
                    i2 = 36;
                    block = 14; continue;
                case 17:
                    return o0;
            }
        }
    }
}
