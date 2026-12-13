package ch.qos.logback.core.pattern.parser;

import androidx.core.view.PointerIconCompat;
import ch.qos.logback.core.pattern.util.IEscapeUtil;
import ch.qos.logback.core.pattern.util.RegularEscapeUtil;
import ch.qos.logback.core.pattern.util.RestrictedEscapeUtil;
import ch.qos.logback.core.spi.ScanException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class TokenStream {
    final IEscapeUtil escapeUtil;
    final IEscapeUtil optionEscapeUtil;
    final String pattern;
    final int patternLength;
    int pointer;
    TokenizerState state;

    /* JADX INFO: renamed from: ch.qos.logback.core.pattern.parser.TokenStream$1 */
    public static /* synthetic */ class C35351 {

        /* JADX INFO: renamed from: $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState */
        static final /* synthetic */ int[] f8640x920259b8;

        static {
            int[] iArr = new int[TokenizerState.values().length];
            f8640x920259b8 = iArr;
            try {
                iArr[TokenizerState.LITERAL_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8640x920259b8[TokenizerState.FORMAT_MODIFIER_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8640x920259b8[TokenizerState.OPTION_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8640x920259b8[TokenizerState.KEYWORD_STATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8640x920259b8[TokenizerState.RIGHT_PARENTHESIS_STATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum TokenizerState {
        LITERAL_STATE,
        FORMAT_MODIFIER_STATE,
        KEYWORD_STATE,
        OPTION_STATE,
        RIGHT_PARENTHESIS_STATE
    }

    public TokenStream(String str) {
        this(str, new RegularEscapeUtil());
    }

    private void addValuedToken(int i9, StringBuffer stringBuffer, List<Token> list) {
        if (stringBuffer.length() > 0) {
            list.add(new Token(i9, stringBuffer.toString()));
            stringBuffer.setLength(0);
        }
    }

    private void handleFormatModifierState(char c9, List<Token> list, StringBuffer stringBuffer) {
        if (c9 == '(') {
            addValuedToken(PointerIconCompat.TYPE_HAND, stringBuffer, list);
            list.add(Token.BARE_COMPOSITE_KEYWORD_TOKEN);
            this.state = TokenizerState.LITERAL_STATE;
        } else {
            if (Character.isJavaIdentifierStart(c9)) {
                addValuedToken(PointerIconCompat.TYPE_HAND, stringBuffer, list);
                this.state = TokenizerState.KEYWORD_STATE;
            }
            stringBuffer.append(c9);
        }
    }

    private void handleKeywordState(char c9, List<Token> list, StringBuffer stringBuffer) {
        TokenizerState tokenizerState;
        if (Character.isJavaIdentifierPart(c9)) {
            stringBuffer.append(c9);
            return;
        }
        if (c9 == '{') {
            addValuedToken(PointerIconCompat.TYPE_WAIT, stringBuffer, list);
            tokenizerState = TokenizerState.OPTION_STATE;
        } else {
            if (c9 == '(') {
                addValuedToken(1005, stringBuffer, list);
            } else if (c9 == '%') {
                addValuedToken(PointerIconCompat.TYPE_WAIT, stringBuffer, list);
                list.add(Token.PERCENT_TOKEN);
                tokenizerState = TokenizerState.FORMAT_MODIFIER_STATE;
            } else {
                addValuedToken(PointerIconCompat.TYPE_WAIT, stringBuffer, list);
                if (c9 == ')') {
                    tokenizerState = TokenizerState.RIGHT_PARENTHESIS_STATE;
                } else if (c9 == '\\') {
                    int i9 = this.pointer;
                    if (i9 < this.patternLength) {
                        String str = this.pattern;
                        this.pointer = i9 + 1;
                        this.escapeUtil.escape("%()", stringBuffer, str.charAt(i9), this.pointer);
                    }
                } else {
                    stringBuffer.append(c9);
                }
            }
            tokenizerState = TokenizerState.LITERAL_STATE;
        }
        this.state = tokenizerState;
    }

    private void handleLiteralState(char c9, List<Token> list, StringBuffer stringBuffer) {
        TokenizerState tokenizerState;
        if (c9 == '%') {
            addValuedToken(1000, stringBuffer, list);
            list.add(Token.PERCENT_TOKEN);
            tokenizerState = TokenizerState.FORMAT_MODIFIER_STATE;
        } else {
            if (c9 != ')') {
                if (c9 != '\\') {
                    stringBuffer.append(c9);
                    return;
                } else {
                    escape("%()", stringBuffer);
                    return;
                }
            }
            addValuedToken(1000, stringBuffer, list);
            tokenizerState = TokenizerState.RIGHT_PARENTHESIS_STATE;
        }
        this.state = tokenizerState;
    }

    private void handleRightParenthesisState(char c9, List<Token> list, StringBuffer stringBuffer) {
        TokenizerState tokenizerState;
        list.add(Token.RIGHT_PARENTHESIS_TOKEN);
        if (c9 != ')') {
            if (c9 != '\\') {
                if (c9 != '{') {
                    stringBuffer.append(c9);
                } else {
                    tokenizerState = TokenizerState.OPTION_STATE;
                }
                this.state = tokenizerState;
            }
            escape("%{}", stringBuffer);
            tokenizerState = TokenizerState.LITERAL_STATE;
            this.state = tokenizerState;
        }
    }

    private void processOption(char c9, List<Token> list, StringBuffer stringBuffer) throws ScanException {
        new OptionTokenizer(this).tokenize(c9, list);
    }

    public void escape(String str, StringBuffer stringBuffer) {
        int i9 = this.pointer;
        if (i9 < this.patternLength) {
            String str2 = this.pattern;
            this.pointer = i9 + 1;
            this.escapeUtil.escape(str, stringBuffer, str2.charAt(i9), this.pointer);
        }
    }

    public void optionEscape(String str, StringBuffer stringBuffer) {
        int i9 = this.pointer;
        if (i9 < this.patternLength) {
            String str2 = this.pattern;
            this.pointer = i9 + 1;
            this.optionEscapeUtil.escape(str, stringBuffer, str2.charAt(i9), this.pointer);
        }
    }

    public List<Token> tokenize() throws ScanException {
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i9 = this.pointer;
            if (i9 >= this.patternLength) {
                break;
            }
            char cCharAt = this.pattern.charAt(i9);
            this.pointer++;
            int i10 = C35351.f8640x920259b8[this.state.ordinal()];
            if (i10 == 1) {
                handleLiteralState(cCharAt, arrayList, stringBuffer);
            } else if (i10 == 2) {
                handleFormatModifierState(cCharAt, arrayList, stringBuffer);
            } else if (i10 == 3) {
                processOption(cCharAt, arrayList, stringBuffer);
            } else if (i10 == 4) {
                handleKeywordState(cCharAt, arrayList, stringBuffer);
            } else if (i10 == 5) {
                handleRightParenthesisState(cCharAt, arrayList, stringBuffer);
            }
        }
        int i11 = C35351.f8640x920259b8[this.state.ordinal()];
        if (i11 == 1) {
            addValuedToken(1000, stringBuffer, arrayList);
        } else {
            if (i11 == 2 || i11 == 3) {
                throw new ScanException("Unexpected end of pattern string");
            }
            if (i11 == 4) {
                arrayList.add(new Token(PointerIconCompat.TYPE_WAIT, stringBuffer.toString()));
            } else if (i11 == 5) {
                arrayList.add(Token.RIGHT_PARENTHESIS_TOKEN);
            }
        }
        return arrayList;
    }

    public TokenStream(String str, IEscapeUtil iEscapeUtil) {
        this.optionEscapeUtil = new RestrictedEscapeUtil();
        this.state = TokenizerState.LITERAL_STATE;
        this.pointer = 0;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("null or empty pattern string not allowed");
        }
        this.pattern = str;
        this.patternLength = str.length();
        this.escapeUtil = iEscapeUtil;
    }
}
