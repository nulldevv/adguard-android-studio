package ch.qos.logback.core.subst;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Tokenizer {
    final String pattern;
    final int patternLength;
    TokenizerState state = TokenizerState.LITERAL_STATE;
    int pointer = 0;

    /* JADX INFO: renamed from: ch.qos.logback.core.subst.Tokenizer$1 */
    public static /* synthetic */ class C35481 {
        static final /* synthetic */ int[] $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState;

        static {
            int[] iArr = new int[TokenizerState.values().length];
            $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState = iArr;
            try {
                iArr[TokenizerState.LITERAL_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[TokenizerState.START_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[TokenizerState.DEFAULT_VAL_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum TokenizerState {
        LITERAL_STATE,
        START_STATE,
        DEFAULT_VAL_STATE
    }

    public Tokenizer(String str) {
        this.pattern = str;
        this.patternLength = str.length();
    }

    private void addLiteralToken(List<Token> list, StringBuilder sb) {
        if (sb.length() == 0) {
            return;
        }
        list.add(new Token(Token.Type.LITERAL, sb.toString()));
    }

    private void handleDefaultValueState(char c9, List<Token> list, StringBuilder sb) {
        TokenizerState tokenizerState;
        Token token;
        if (c9 != '$') {
            if (c9 != '-') {
                sb.append(CoreConstants.COLON_CHAR);
                if (c9 != '{') {
                    sb.append(c9);
                } else {
                    addLiteralToken(list, sb);
                    sb.setLength(0);
                    token = Token.CURLY_LEFT_TOKEN;
                }
                tokenizerState = TokenizerState.LITERAL_STATE;
            } else {
                token = Token.DEFAULT_SEP_TOKEN;
            }
            list.add(token);
            tokenizerState = TokenizerState.LITERAL_STATE;
        } else {
            sb.append(CoreConstants.COLON_CHAR);
            addLiteralToken(list, sb);
            sb.setLength(0);
            tokenizerState = TokenizerState.START_STATE;
        }
        this.state = tokenizerState;
    }

    private void handleLiteralState(char c9, List<Token> list, StringBuilder sb) {
        TokenizerState tokenizerState;
        Token token;
        if (c9 == '$') {
            addLiteralToken(list, sb);
            sb.setLength(0);
            tokenizerState = TokenizerState.START_STATE;
        } else {
            if (c9 != ':') {
                if (c9 == '{') {
                    addLiteralToken(list, sb);
                    token = Token.CURLY_LEFT_TOKEN;
                } else if (c9 != '}') {
                    sb.append(c9);
                    return;
                } else {
                    addLiteralToken(list, sb);
                    token = Token.CURLY_RIGHT_TOKEN;
                }
                list.add(token);
                sb.setLength(0);
                return;
            }
            addLiteralToken(list, sb);
            sb.setLength(0);
            tokenizerState = TokenizerState.DEFAULT_VAL_STATE;
        }
        this.state = tokenizerState;
    }

    private void handleStartState(char c9, List<Token> list, StringBuilder sb) {
        if (c9 == '{') {
            list.add(Token.START_TOKEN);
        } else {
            sb.append(CoreConstants.DOLLAR);
            sb.append(c9);
        }
        this.state = TokenizerState.LITERAL_STATE;
    }

    public List<Token> tokenize() {
        char c9;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i9 = this.pointer;
            if (i9 >= this.patternLength) {
                break;
            }
            char cCharAt = this.pattern.charAt(i9);
            this.pointer++;
            int i10 = C35481.$SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[this.state.ordinal()];
            if (i10 == 1) {
                handleLiteralState(cCharAt, arrayList, sb);
            } else if (i10 == 2) {
                handleStartState(cCharAt, arrayList, sb);
            } else if (i10 == 3) {
                handleDefaultValueState(cCharAt, arrayList, sb);
            }
        }
        int i11 = C35481.$SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[this.state.ordinal()];
        if (i11 == 1) {
            addLiteralToken(arrayList, sb);
        } else {
            if (i11 == 2) {
                c9 = CoreConstants.DOLLAR;
            } else if (i11 == 3) {
                c9 = CoreConstants.COLON_CHAR;
            }
            sb.append(c9);
            addLiteralToken(arrayList, sb);
        }
        return arrayList;
    }
}
