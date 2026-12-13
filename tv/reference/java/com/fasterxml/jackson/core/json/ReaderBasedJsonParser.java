package com.fasterxml.jackson.core.json;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.p278io.CharTypes;
import com.fasterxml.jackson.core.p278io.IOContext;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public class ReaderBasedJsonParser extends ParserBase {
    protected boolean _bufferRecyclable;
    protected final int _hashSeed;
    protected char[] _inputBuffer;
    protected int _nameStartCol;
    protected long _nameStartOffset;
    protected int _nameStartRow;
    protected ObjectCodec _objectCodec;
    protected Reader _reader;
    protected final CharsToNameCanonicalizer _symbols;
    protected boolean _tokenIncomplete;
    private static final int FEAT_MASK_TRAILING_COMMA = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();
    private static final int FEAT_MASK_LEADING_ZEROS = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
    private static final int FEAT_MASK_NON_NUM_NUMBERS = JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS.getMask();
    private static final int FEAT_MASK_ALLOW_MISSING = JsonParser.Feature.ALLOW_MISSING_VALUES.getMask();
    private static final int FEAT_MASK_ALLOW_SINGLE_QUOTES = JsonParser.Feature.ALLOW_SINGLE_QUOTES.getMask();
    private static final int FEAT_MASK_ALLOW_UNQUOTED_NAMES = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
    private static final int FEAT_MASK_ALLOW_JAVA_COMMENTS = JsonParser.Feature.ALLOW_COMMENTS.getMask();
    private static final int FEAT_MASK_ALLOW_YAML_COMMENTS = JsonParser.Feature.ALLOW_YAML_COMMENTS.getMask();
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();

    public ReaderBasedJsonParser(IOContext iOContext, int i9, Reader reader, ObjectCodec objectCodec, CharsToNameCanonicalizer charsToNameCanonicalizer, char[] cArr, int i10, int i11, boolean z9) {
        super(iOContext, i9);
        this._reader = reader;
        this._inputBuffer = cArr;
        this._inputPtr = i10;
        this._inputEnd = i11;
        this._objectCodec = objectCodec;
        this._symbols = charsToNameCanonicalizer;
        this._hashSeed = charsToNameCanonicalizer.hashSeed();
        this._bufferRecyclable = z9;
    }

    private final void _checkMatchEnd(String str, int i9, int i10) {
        if (Character.isJavaIdentifierPart((char) i10)) {
            _reportInvalidToken(str.substring(0, i9));
        }
    }

    private void _closeScope(int i9) {
        if (i9 == 93) {
            _updateLocation();
            if (!this._parsingContext.inArray()) {
                _reportMismatchedEndMarker(i9, CoreConstants.CURLY_RIGHT);
            }
            this._parsingContext = this._parsingContext.clearAndGetParent();
            this._currToken = JsonToken.END_ARRAY;
        }
        if (i9 == 125) {
            _updateLocation();
            if (!this._parsingContext.inObject()) {
                _reportMismatchedEndMarker(i9, ']');
            }
            this._parsingContext = this._parsingContext.clearAndGetParent();
            this._currToken = JsonToken.END_OBJECT;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[SYNTHETIC] */
    private String _handleOddName2(int i9, int i10, int[] iArr) {
        int i11;
        this._textBuffer.resetWithShared(this._inputBuffer, i9, this._inputPtr - i9);
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int length = iArr.length;
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                break;
            }
            char c9 = this._inputBuffer[this._inputPtr];
            if (c9 < length) {
                if (iArr[c9] != 0) {
                    break;
                }
                this._inputPtr++;
                i10 = (i10 * 33) + c9;
                i11 = currentSegmentSize + 1;
                currentSegment[currentSegmentSize] = c9;
                if (i11 >= currentSegment.length) {
                    currentSegment = this._textBuffer.finishCurrentSegment();
                    currentSegmentSize = 0;
                } else {
                    currentSegmentSize = i11;
                }
            } else {
                if (!Character.isJavaIdentifierPart(c9)) {
                    break;
                }
                this._inputPtr++;
                i10 = (i10 * 33) + c9;
                i11 = currentSegmentSize + 1;
                currentSegment[currentSegmentSize] = c9;
                if (i11 >= currentSegment.length) {
                    currentSegment = this._textBuffer.finishCurrentSegment();
                    currentSegmentSize = 0;
                } else {
                    currentSegmentSize = i11;
                }
            }
        }
        this._textBuffer.setCurrentLength(currentSegmentSize);
        TextBuffer textBuffer = this._textBuffer;
        return this._symbols.findSymbol(textBuffer.getTextBuffer(), textBuffer.getTextOffset(), textBuffer.size(), i10);
    }

    private final void _isNextTokenNameYes(int i9) {
        this._currToken = JsonToken.FIELD_NAME;
        _updateLocation();
        if (i9 == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return;
        }
        if (i9 == 91) {
            this._nextToken = JsonToken.START_ARRAY;
            return;
        }
        if (i9 == 102) {
            _matchToken("false", 1);
            this._nextToken = JsonToken.VALUE_FALSE;
            return;
        }
        if (i9 == 110) {
            _matchToken("null", 1);
            this._nextToken = JsonToken.VALUE_NULL;
            return;
        }
        if (i9 == 116) {
            _matchToken("true", 1);
            this._nextToken = JsonToken.VALUE_TRUE;
            return;
        }
        if (i9 == 123) {
            this._nextToken = JsonToken.START_OBJECT;
            return;
        }
        if (i9 == 45) {
            this._nextToken = _parseNegNumber();
            return;
        }
        if (i9 == 46) {
            this._nextToken = _parseFloatThatStartsWithPeriod();
            return;
        }
        switch (i9) {
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
                this._nextToken = _parsePosNumber(i9);
                break;
            default:
                this._nextToken = _handleOddValue(i9);
                break;
        }
    }

    private final void _matchFalse() {
        int i9;
        char c9;
        int i10 = this._inputPtr;
        if (i10 + 4 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            if (cArr[i10] == 'a' && cArr[i10 + 1] == 'l' && cArr[i10 + 2] == 's' && cArr[i10 + 3] == 'e' && ((c9 = cArr[(i9 = i10 + 4)]) < '0' || c9 == ']' || c9 == '}')) {
                this._inputPtr = i9;
                return;
            }
        }
        _matchToken("false", 1);
    }

    private final void _matchNull() {
        int i9;
        char c9;
        int i10 = this._inputPtr;
        if (i10 + 3 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            if (cArr[i10] == 'u' && cArr[i10 + 1] == 'l' && cArr[i10 + 2] == 'l' && ((c9 = cArr[(i9 = i10 + 3)]) < '0' || c9 == ']' || c9 == '}')) {
                this._inputPtr = i9;
                return;
            }
        }
        _matchToken("null", 1);
    }

    private final void _matchToken2(String str, int i9) {
        int i10;
        char c9;
        int length = str.length();
        do {
            if ((this._inputPtr >= this._inputEnd && !_loadMore()) || this._inputBuffer[this._inputPtr] != str.charAt(i9)) {
                _reportInvalidToken(str.substring(0, i9));
            }
            i10 = this._inputPtr + 1;
            this._inputPtr = i10;
            i9++;
        } while (i9 < length);
        if ((i10 < this._inputEnd || _loadMore()) && (c9 = this._inputBuffer[this._inputPtr]) >= '0' && c9 != ']' && c9 != '}') {
            _checkMatchEnd(str, i9, c9);
        }
    }

    private final void _matchTrue() {
        int i9;
        char c9;
        int i10 = this._inputPtr;
        if (i10 + 3 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            if (cArr[i10] == 'r' && cArr[i10 + 1] == 'u' && cArr[i10 + 2] == 'e' && ((c9 = cArr[(i9 = i10 + 3)]) < '0' || c9 == ']' || c9 == '}')) {
                this._inputPtr = i9;
                return;
            }
        }
        _matchToken("true", 1);
    }

    private final JsonToken _nextAfterName() {
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        this._currToken = jsonToken;
        return jsonToken;
    }

    private final JsonToken _nextTokenNotInObject(int i9) {
        if (i9 == 34) {
            this._tokenIncomplete = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this._currToken = jsonToken;
            return jsonToken;
        }
        if (i9 == 91) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this._currToken = jsonToken2;
            return jsonToken2;
        }
        if (i9 == 102) {
            _matchToken("false", 1);
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this._currToken = jsonToken3;
            return jsonToken3;
        }
        if (i9 == 110) {
            _matchToken("null", 1);
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this._currToken = jsonToken4;
            return jsonToken4;
        }
        if (i9 == 116) {
            _matchToken("true", 1);
            JsonToken jsonToken5 = JsonToken.VALUE_TRUE;
            this._currToken = jsonToken5;
            return jsonToken5;
        }
        if (i9 == 123) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this._currToken = jsonToken6;
            return jsonToken6;
        }
        switch (i9) {
            case 44:
                if (!this._parsingContext.inRoot() && (this._features & FEAT_MASK_ALLOW_MISSING) != 0) {
                    this._inputPtr--;
                    JsonToken jsonToken7 = JsonToken.VALUE_NULL;
                    this._currToken = jsonToken7;
                    return jsonToken7;
                }
                break;
            case 45:
                JsonToken jsonToken_parseNegNumber = _parseNegNumber();
                this._currToken = jsonToken_parseNegNumber;
                return jsonToken_parseNegNumber;
            case 46:
                JsonToken jsonToken_parseFloatThatStartsWithPeriod = _parseFloatThatStartsWithPeriod();
                this._currToken = jsonToken_parseFloatThatStartsWithPeriod;
                return jsonToken_parseFloatThatStartsWithPeriod;
            default:
                switch (i9) {
                    case 48:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    case 50:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    case 53:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                        JsonToken jsonToken_parsePosNumber = _parsePosNumber(i9);
                        this._currToken = jsonToken_parsePosNumber;
                        return jsonToken_parsePosNumber;
                }
        }
        JsonToken jsonToken_handleOddValue = _handleOddValue(i9);
        this._currToken = jsonToken_handleOddValue;
        return jsonToken_handleOddValue;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final com.fasterxml.jackson.core.JsonToken _parseFloat(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        */

    private String _parseName2(int i9, int i10, int i11) {
        this._textBuffer.resetWithShared(this._inputBuffer, i9, this._inputPtr - i9);
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
            }
            char[] cArr = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            char c_decodeEscaped = cArr[i12];
            if (c_decodeEscaped <= '\\') {
                if (c_decodeEscaped == '\\') {
                    c_decodeEscaped = _decodeEscaped();
                } else if (c_decodeEscaped <= i11) {
                    if (c_decodeEscaped == i11) {
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        TextBuffer textBuffer = this._textBuffer;
                        return this._symbols.findSymbol(textBuffer.getTextBuffer(), textBuffer.getTextOffset(), textBuffer.size(), i10);
                    }
                    if (c_decodeEscaped < ' ') {
                        _throwUnquotedSpace(c_decodeEscaped, Action.NAME_ATTRIBUTE);
                    }
                }
            }
            i10 = (i10 * 33) + c_decodeEscaped;
            int i13 = currentSegmentSize + 1;
            currentSegment[currentSegmentSize] = c_decodeEscaped;
            if (i13 >= currentSegment.length) {
                currentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            } else {
                currentSegmentSize = i13;
            }
        }
    }

    private final JsonToken _parseNumber2(boolean z9, int i9) {
        int i10;
        char nextChar;
        boolean z10;
        int i11;
        char nextChar2;
        if (z9) {
            i9++;
        }
        this._inputPtr = i9;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i12 = 0;
        if (z9) {
            cArrEmptyAndGetCurrentSegment[0] = CoreConstants.DASH_CHAR;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i13 = this._inputPtr;
        if (i13 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            nextChar = cArr[i13];
        } else {
            nextChar = getNextChar("No digit following minus sign", JsonToken.VALUE_NUMBER_INT);
        }
        if (nextChar == '0') {
            nextChar = _verifyNoLeadingZeroes();
        }
        int i14 = 0;
        while (true) {
            if (nextChar >= '0' && nextChar <= '9') {
                i14++;
                if (i10 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i10 = 0;
                }
                int i15 = i10 + 1;
                cArrEmptyAndGetCurrentSegment[i10] = nextChar;
                if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                    nextChar = 0;
                    i10 = i15;
                    z10 = true;
                    break;
                }
                char[] cArr2 = this._inputBuffer;
                int i16 = this._inputPtr;
                this._inputPtr = i16 + 1;
                nextChar = cArr2[i16];
                i10 = i15;
            } else {
                z10 = false;
                break;
            }
        }
        if (i14 == 0) {
            return _handleInvalidNumberStart(nextChar, z9);
        }
        if (nextChar == '.') {
            if (i10 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                i10 = 0;
            }
            cArrEmptyAndGetCurrentSegment[i10] = nextChar;
            i10++;
            i11 = 0;
            while (true) {
                if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                    z10 = true;
                    break;
                }
                char[] cArr3 = this._inputBuffer;
                int i17 = this._inputPtr;
                this._inputPtr = i17 + 1;
                nextChar = cArr3[i17];
                if (nextChar < '0' || nextChar > '9') {
                    break;
                }
                i11++;
                if (i10 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i10 = 0;
                }
                cArrEmptyAndGetCurrentSegment[i10] = nextChar;
                i10++;
            }
            if (i11 == 0) {
                reportUnexpectedNumberChar(nextChar, "Decimal point not followed by a digit");
            }
        } else {
            i11 = 0;
        }
        if (nextChar == 'e' || nextChar == 'E') {
            if (i10 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                i10 = 0;
            }
            int i18 = i10 + 1;
            cArrEmptyAndGetCurrentSegment[i10] = nextChar;
            int i19 = this._inputPtr;
            if (i19 < this._inputEnd) {
                char[] cArr4 = this._inputBuffer;
                this._inputPtr = i19 + 1;
                nextChar2 = cArr4[i19];
            } else {
                nextChar2 = getNextChar("expected a digit for number exponent");
            }
            if (nextChar2 == '-' || nextChar2 == '+') {
                if (i18 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i18 = 0;
                }
                int i20 = i18 + 1;
                cArrEmptyAndGetCurrentSegment[i18] = nextChar2;
                int i21 = this._inputPtr;
                if (i21 < this._inputEnd) {
                    char[] cArr5 = this._inputBuffer;
                    this._inputPtr = i21 + 1;
                    nextChar2 = cArr5[i21];
                } else {
                    nextChar2 = getNextChar("expected a digit for number exponent");
                }
                i18 = i20;
            }
            int i22 = 0;
            nextChar = nextChar2;
            while (true) {
                if (nextChar <= '9' && nextChar >= '0') {
                    i22++;
                    if (i18 >= cArrEmptyAndGetCurrentSegment.length) {
                        cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                        i18 = 0;
                    }
                    i10 = i18 + 1;
                    cArrEmptyAndGetCurrentSegment[i18] = nextChar;
                    if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                        i12 = i22;
                        z10 = true;
                        break;
                    }
                    char[] cArr6 = this._inputBuffer;
                    int i23 = this._inputPtr;
                    this._inputPtr = i23 + 1;
                    nextChar = cArr6[i23];
                    i18 = i10;
                } else {
                    i12 = i22;
                    i10 = i18;
                    break;
                }
            }
            if (i12 == 0) {
                reportUnexpectedNumberChar(nextChar, "Exponent indicator not followed by a digit");
            }
        }
        if (!z10) {
            this._inputPtr--;
            if (this._parsingContext.inRoot()) {
                _verifyRootSpace(nextChar);
            }
        }
        this._textBuffer.setCurrentLength(i10);
        return reset(z9, i14, i11, i12);
    }

    private final int _skipAfterComma2() throws JsonParseException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                throw _constructError("Unexpected end-of-input within/between " + this._parsingContext.typeDesc() + " entries");
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c9 = cArr[i9];
            if (c9 > ' ') {
                if (c9 == '/') {
                    _skipComment();
                } else if (c9 != '#' || !_skipYAMLComment()) {
                    return c9;
                }
            } else if (c9 < ' ') {
                if (c9 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i10;
                } else if (c9 == '\r') {
                    _skipCR();
                } else if (c9 != '\t') {
                    _throwInvalidSpace(c9);
                }
            }
        }
    }

    private void _skipCComment() {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                break;
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c9 = cArr[i9];
            if (c9 <= '*') {
                if (c9 == '*') {
                    if (i10 >= this._inputEnd && !_loadMore()) {
                        break;
                    }
                    char[] cArr2 = this._inputBuffer;
                    int i11 = this._inputPtr;
                    if (cArr2[i11] == '/') {
                        this._inputPtr = i11 + 1;
                        return;
                    }
                } else if (c9 < ' ') {
                    if (c9 == '\n') {
                        this._currInputRow++;
                        this._currInputRowStart = i10;
                    } else if (c9 == '\r') {
                        _skipCR();
                    } else if (c9 != '\t') {
                        _throwInvalidSpace(c9);
                    }
                }
            }
        }
        _reportInvalidEOF(" in a comment", null);
    }

    private final int _skipColon() {
        int i9 = this._inputPtr;
        if (i9 + 4 >= this._inputEnd) {
            return _skipColon2(false);
        }
        char[] cArr = this._inputBuffer;
        char c9 = cArr[i9];
        if (c9 == ':') {
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 == '/' || c10 == '#') {
                    return _skipColon2(true);
                }
                this._inputPtr = i9 + 2;
                return c10;
            }
            if (c10 == ' ' || c10 == '\t') {
                int i11 = i9 + 2;
                this._inputPtr = i11;
                char c11 = cArr[i11];
                if (c11 > ' ') {
                    if (c11 == '/' || c11 == '#') {
                        return _skipColon2(true);
                    }
                    this._inputPtr = i9 + 3;
                    return c11;
                }
            }
            return _skipColon2(true);
        }
        if (c9 == ' ' || c9 == '\t') {
            int i12 = i9 + 1;
            this._inputPtr = i12;
            c9 = cArr[i12];
        }
        if (c9 != ':') {
            return _skipColon2(false);
        }
        int i13 = this._inputPtr;
        int i14 = i13 + 1;
        this._inputPtr = i14;
        char c12 = cArr[i14];
        if (c12 > ' ') {
            if (c12 == '/' || c12 == '#') {
                return _skipColon2(true);
            }
            this._inputPtr = i13 + 2;
            return c12;
        }
        if (c12 == ' ' || c12 == '\t') {
            int i15 = i13 + 2;
            this._inputPtr = i15;
            char c13 = cArr[i15];
            if (c13 > ' ') {
                if (c13 == '/' || c13 == '#') {
                    return _skipColon2(true);
                }
                this._inputPtr = i13 + 3;
                return c13;
            }
        }
        return _skipColon2(true);
    }

    private final int _skipColon2(boolean z9) {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" within/between " + this._parsingContext.typeDesc() + " entries", null);
                return -1;
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c9 = cArr[i9];
            if (c9 > ' ') {
                if (c9 == '/') {
                    _skipComment();
                } else if (c9 != '#' || !_skipYAMLComment()) {
                    if (z9) {
                        return c9;
                    }
                    if (c9 != ':') {
                        _reportUnexpectedChar(c9, "was expecting a colon to separate field name and value");
                    }
                    z9 = true;
                }
            } else if (c9 < ' ') {
                if (c9 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i10;
                } else if (c9 == '\r') {
                    _skipCR();
                } else if (c9 != '\t') {
                    _throwInvalidSpace(c9);
                }
            }
        }
    }

    private final int _skipColonFast(int i9) {
        char[] cArr = this._inputBuffer;
        int i10 = i9 + 1;
        char c9 = cArr[i9];
        if (c9 == ':') {
            int i11 = i9 + 2;
            char c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 != '/' && c10 != '#') {
                    this._inputPtr = i11;
                    return c10;
                }
            } else if (c10 == ' ' || c10 == '\t') {
                int i12 = i9 + 3;
                char c11 = cArr[i11];
                if (c11 > ' ' && c11 != '/' && c11 != '#') {
                    this._inputPtr = i12;
                    return c11;
                }
                i11 = i12;
            }
            this._inputPtr = i11 - 1;
            return _skipColon2(true);
        }
        if (c9 == ' ' || c9 == '\t') {
            c9 = cArr[i10];
            i10 = i9 + 2;
        }
        boolean z9 = c9 == ':';
        if (z9) {
            int i13 = i10 + 1;
            char c12 = cArr[i10];
            if (c12 > ' ') {
                if (c12 != '/' && c12 != '#') {
                    this._inputPtr = i13;
                    return c12;
                }
            } else if (c12 == ' ' || c12 == '\t') {
                i10 += 2;
                char c13 = cArr[i13];
                if (c13 > ' ' && c13 != '/' && c13 != '#') {
                    this._inputPtr = i10;
                    return c13;
                }
            }
            i10 = i13;
        }
        this._inputPtr = i10 - 1;
        return _skipColon2(z9);
    }

    private final int _skipComma(int i9) {
        if (i9 != 44) {
            _reportUnexpectedChar(i9, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                return _skipAfterComma2();
            }
            char[] cArr = this._inputBuffer;
            int i11 = i10 + 1;
            this._inputPtr = i11;
            char c9 = cArr[i10];
            if (c9 > ' ') {
                if (c9 != '/' && c9 != '#') {
                    return c9;
                }
                this._inputPtr = i10;
                return _skipAfterComma2();
            }
            if (c9 < ' ') {
                if (c9 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i11;
                } else if (c9 == '\r') {
                    _skipCR();
                } else if (c9 != '\t') {
                    _throwInvalidSpace(c9);
                }
            }
        }
    }

    private void _skipComment() {
        if ((this._features & FEAT_MASK_ALLOW_JAVA_COMMENTS) == 0) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(" in a comment", null);
        }
        char[] cArr = this._inputBuffer;
        int i9 = this._inputPtr;
        this._inputPtr = i9 + 1;
        char c9 = cArr[i9];
        if (c9 == '/') {
            _skipLine();
        } else if (c9 == '*') {
            _skipCComment();
        } else {
            _reportUnexpectedChar(c9, "was expecting either '*' or '/' for a comment");
        }
    }

    private void _skipLine() {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                return;
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c9 = cArr[i9];
            if (c9 < ' ') {
                if (c9 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i10;
                    return;
                } else if (c9 == '\r') {
                    _skipCR();
                    return;
                } else if (c9 != '\t') {
                    _throwInvalidSpace(c9);
                }
            }
        }
    }

    private final int _skipWSOrEnd() {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            return _eofAsNextChar();
        }
        char[] cArr = this._inputBuffer;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        this._inputPtr = i10;
        char c9 = cArr[i9];
        if (c9 > ' ') {
            if (c9 != '/' && c9 != '#') {
                return c9;
            }
            this._inputPtr = i9;
            return _skipWSOrEnd2();
        }
        if (c9 != ' ') {
            if (c9 == '\n') {
                this._currInputRow++;
                this._currInputRowStart = i10;
            } else if (c9 == '\r') {
                _skipCR();
            } else if (c9 != '\t') {
                _throwInvalidSpace(c9);
            }
        }
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                return _skipWSOrEnd2();
            }
            char[] cArr2 = this._inputBuffer;
            int i12 = i11 + 1;
            this._inputPtr = i12;
            char c10 = cArr2[i11];
            if (c10 > ' ') {
                if (c10 != '/' && c10 != '#') {
                    return c10;
                }
                this._inputPtr = i11;
                return _skipWSOrEnd2();
            }
            if (c10 != ' ') {
                if (c10 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i12;
                } else if (c10 == '\r') {
                    _skipCR();
                } else if (c10 != '\t') {
                    _throwInvalidSpace(c10);
                }
            }
        }
    }

    private int _skipWSOrEnd2() {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                return _eofAsNextChar();
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            int i10 = i9 + 1;
            this._inputPtr = i10;
            char c9 = cArr[i9];
            if (c9 > ' ') {
                if (c9 == '/') {
                    _skipComment();
                } else if (c9 != '#' || !_skipYAMLComment()) {
                    return c9;
                }
            } else if (c9 != ' ') {
                if (c9 == '\n') {
                    this._currInputRow++;
                    this._currInputRowStart = i10;
                } else if (c9 == '\r') {
                    _skipCR();
                } else if (c9 != '\t') {
                    _throwInvalidSpace(c9);
                }
            }
        }
    }

    private boolean _skipYAMLComment() {
        if ((this._features & FEAT_MASK_ALLOW_YAML_COMMENTS) == 0) {
            return false;
        }
        _skipLine();
        return true;
    }

    private final void _updateLocation() {
        int i9 = this._inputPtr;
        this._tokenInputTotal = this._currInputProcessed + ((long) i9);
        this._tokenInputRow = this._currInputRow;
        this._tokenInputCol = i9 - this._currInputRowStart;
    }

    private final void _updateNameLocation() {
        int i9 = this._inputPtr;
        this._nameStartOffset = i9;
        this._nameStartRow = this._currInputRow;
        this._nameStartCol = i9 - this._currInputRowStart;
    }

    private char _verifyNLZ2() {
        char c9;
        if ((this._inputPtr >= this._inputEnd && !_loadMore()) || (c9 = this._inputBuffer[this._inputPtr]) < '0' || c9 > '9') {
            return '0';
        }
        if ((this._features & FEAT_MASK_LEADING_ZEROS) == 0) {
            reportInvalidNumber("Leading zeroes not allowed");
        }
        this._inputPtr++;
        if (c9 == '0') {
            do {
                if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                    break;
                }
                char[] cArr = this._inputBuffer;
                int i9 = this._inputPtr;
                c9 = cArr[i9];
                if (c9 < '0' || c9 > '9') {
                    return '0';
                }
                this._inputPtr = i9 + 1;
            } while (c9 == '0');
        }
        return c9;
    }

    private final char _verifyNoLeadingZeroes() {
        char c9;
        int i9 = this._inputPtr;
        if (i9 >= this._inputEnd || ((c9 = this._inputBuffer[i9]) >= '0' && c9 <= '9')) {
            return _verifyNLZ2();
        }
        return '0';
    }

    private final void _verifyRootSpace(int i9) {
        int i10 = this._inputPtr + 1;
        this._inputPtr = i10;
        if (i9 != 9) {
            if (i9 == 10) {
                this._currInputRow++;
                this._currInputRowStart = i10;
            } else if (i9 == 13) {
                _skipCR();
            } else if (i9 != 32) {
                _reportMissingRootWS(i9);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    public void _closeInput() throws IOException {
        if (this._reader != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this._reader.close();
            }
            this._reader = null;
        }
    }

    public byte[] _decodeBase64(Base64Variant base64Variant) {
        ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            char c9 = cArr[i9];
            if (c9 > ' ') {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(c9);
                if (iDecodeBase64Char < 0) {
                    if (c9 == '\"') {
                        return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, c9, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                char[] cArr2 = this._inputBuffer;
                int i10 = this._inputPtr;
                this._inputPtr = i10 + 1;
                char c10 = cArr2[i10];
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(c10);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, c10, 1);
                }
                int i11 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                char[] cArr3 = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                char c11 = cArr3[i12];
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(c11);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (c11 == '\"') {
                            byteArrayBuilder_getByteArrayBuilder.append(i11 >> 4);
                            if (base64Variant.usesPadding()) {
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, c11, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        char[] cArr4 = this._inputBuffer;
                        int i13 = this._inputPtr;
                        this._inputPtr = i13 + 1;
                        char c12 = cArr4[i13];
                        if (!base64Variant.usesPaddingChar(c12) && _decodeBase64Escape(base64Variant, c12, 3) != -2) {
                            throw reportInvalidBase64Char(base64Variant, c12, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        byteArrayBuilder_getByteArrayBuilder.append(i11 >> 4);
                    }
                }
                int i14 = (i11 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                char[] cArr5 = this._inputBuffer;
                int i15 = this._inputPtr;
                this._inputPtr = i15 + 1;
                char c13 = cArr5[i15];
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(c13);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (c13 == '\"') {
                            byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i14 >> 2);
                            if (base64Variant.usesPadding()) {
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, c13, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i14 >> 2);
                    }
                }
                byteArrayBuilder_getByteArrayBuilder.appendThreeBytes((i14 << 6) | iDecodeBase64Char4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    public char _decodeEscaped() {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        char[] cArr = this._inputBuffer;
        int i9 = this._inputPtr;
        this._inputPtr = i9 + 1;
        char c9 = cArr[i9];
        if (c9 == '\"' || c9 == '/' || c9 == '\\') {
            return c9;
        }
        if (c9 == 'b') {
            return '\b';
        }
        if (c9 == 'f') {
            return '\f';
        }
        if (c9 == 'n') {
            return '\n';
        }
        if (c9 == 'r') {
            return '\r';
        }
        if (c9 == 't') {
            return '\t';
        }
        if (c9 != 'u') {
            return _handleUnrecognizedCharacterEscape(c9);
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            char[] cArr2 = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            char c10 = cArr2[i12];
            int iCharToHex = CharTypes.charToHex(c10);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(c10, "expected a hex-digit for character escape sequence");
            }
            i10 = (i10 << 4) | iCharToHex;
        }
        return (char) i10;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    public final void _finishString() {
        int i9 = this._inputPtr;
        int i10 = this._inputEnd;
        if (i9 < i10) {
            int[] iArr = _icLatin1;
            int length = iArr.length;
            do {
                char[] cArr = this._inputBuffer;
                char c9 = cArr[i9];
                if (c9 < length && iArr[c9] != 0) {
                    if (c9 != '\"') {
                        break;
                    }
                    TextBuffer textBuffer = this._textBuffer;
                    int i11 = this._inputPtr;
                    textBuffer.resetWithShared(cArr, i11, i9 - i11);
                    this._inputPtr = i9 + 1;
                    return;
                }
                i9++;
            } while (i9 < i10);
        }
        TextBuffer textBuffer2 = this._textBuffer;
        char[] cArr2 = this._inputBuffer;
        int i12 = this._inputPtr;
        textBuffer2.resetWithCopy(cArr2, i12, i9 - i12);
        this._inputPtr = i9;
        _finishString2();
    }

    public void _finishString2() {
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int[] iArr = _icLatin1;
        int length = iArr.length;
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            char c_decodeEscaped = cArr[i9];
            if (c_decodeEscaped < length && iArr[c_decodeEscaped] != 0) {
                if (c_decodeEscaped == '\"') {
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    return;
                } else if (c_decodeEscaped == '\\') {
                    c_decodeEscaped = _decodeEscaped();
                } else if (c_decodeEscaped < ' ') {
                    _throwUnquotedSpace(c_decodeEscaped, "string value");
                }
            }
            if (currentSegmentSize >= currentSegment.length) {
                currentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            currentSegment[currentSegmentSize] = c_decodeEscaped;
            currentSegmentSize++;
        }
    }

    public final String _getText2(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int iM12698id = jsonToken.m12698id();
        if (iM12698id != 5) {
            return (iM12698id == 6 || iM12698id == 7 || iM12698id == 8) ? this._textBuffer.contentsAsString() : jsonToken.asString();
        }
        return this._parsingContext.getCurrentName();
    }

    public JsonToken _handleApos() {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            char c_decodeEscaped = cArr[i9];
            if (c_decodeEscaped <= '\\') {
                if (c_decodeEscaped == '\\') {
                    c_decodeEscaped = _decodeEscaped();
                } else if (c_decodeEscaped <= '\'') {
                    if (c_decodeEscaped == '\'') {
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        return JsonToken.VALUE_STRING;
                    }
                    if (c_decodeEscaped < ' ') {
                        _throwUnquotedSpace(c_decodeEscaped, "string value");
                    }
                }
            }
            if (currentSegmentSize >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            cArrEmptyAndGetCurrentSegment[currentSegmentSize] = c_decodeEscaped;
            currentSegmentSize++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public com.fasterxml.jackson.core.JsonToken _handleInvalidNumberStart(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        */

    public String _handleOddName(int i9) {
        if (i9 == 39 && (this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
            return _parseAposName();
        }
        if ((this._features & FEAT_MASK_ALLOW_UNQUOTED_NAMES) == 0) {
            _reportUnexpectedChar(i9, "was expecting double-quote to start field name");
        }
        int[] inputCodeLatin1JsNames = CharTypes.getInputCodeLatin1JsNames();
        int length = inputCodeLatin1JsNames.length;
        if (i9 >= length ? !Character.isJavaIdentifierPart((char) i9) : inputCodeLatin1JsNames[i9] != 0) {
            _reportUnexpectedChar(i9, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i10 = this._inputPtr;
        int i11 = this._hashSeed;
        int i12 = this._inputEnd;
        if (i10 < i12) {
            do {
                char[] cArr = this._inputBuffer;
                char c9 = cArr[i10];
                if (c9 < length) {
                    if (inputCodeLatin1JsNames[c9] != 0) {
                        int i13 = this._inputPtr - 1;
                        this._inputPtr = i10;
                        return this._symbols.findSymbol(cArr, i13, i10 - i13, i11);
                    }
                } else if (!Character.isJavaIdentifierPart(c9)) {
                    int i14 = this._inputPtr - 1;
                    this._inputPtr = i10;
                    return this._symbols.findSymbol(this._inputBuffer, i14, i10 - i14, i11);
                }
                i11 = (i11 * 33) + c9;
                i10++;
            } while (i10 < i12);
        }
        int i15 = this._inputPtr - 1;
        this._inputPtr = i10;
        return _handleOddName2(i15, i11, inputCodeLatin1JsNames);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    public JsonToken _handleOddValue(int i9) {
        if (i9 != 39) {
            if (i9 == 73) {
                _matchToken("Infinity", 1);
                if ((this._features & FEAT_MASK_NON_NUM_NUMBERS) != 0) {
                    return resetAsNaN("Infinity", Double.POSITIVE_INFINITY);
                }
                _reportError("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            } else if (i9 == 78) {
                _matchToken("NaN", 1);
                if ((this._features & FEAT_MASK_NON_NUM_NUMBERS) != 0) {
                    return resetAsNaN("NaN", Double.NaN);
                }
                _reportError("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            } else if (i9 != 93) {
                if (i9 == 43) {
                    if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                        _reportInvalidEOFInValue(JsonToken.VALUE_NUMBER_INT);
                    }
                    char[] cArr = this._inputBuffer;
                    int i10 = this._inputPtr;
                    this._inputPtr = i10 + 1;
                    return _handleInvalidNumberStart(cArr[i10], false);
                }
                if (i9 == 44) {
                    if (!this._parsingContext.inRoot() && (this._features & FEAT_MASK_ALLOW_MISSING) != 0) {
                        this._inputPtr--;
                        return JsonToken.VALUE_NULL;
                    }
                }
            } else if (this._parsingContext.inArray()) {
                if (!this._parsingContext.inRoot()) {
                    this._inputPtr--;
                    return JsonToken.VALUE_NULL;
                }
            }
        } else if ((this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
            return _handleApos();
        }
        if (Character.isJavaIdentifierStart(i9)) {
            _reportInvalidToken("" + ((char) i9), _validJsonTokenList());
        }
        _reportUnexpectedChar(i9, "expected a valid value " + _validJsonValueList());
        return null;
    }

    public boolean _isNextTokenNameMaybe(int i9, String str) throws JsonParseException {
        JsonToken jsonToken_parseNegNumber;
        String str_parseName = i9 == 34 ? _parseName() : _handleOddName(i9);
        this._parsingContext.setCurrentName(str_parseName);
        this._currToken = JsonToken.FIELD_NAME;
        int i_skipColon = _skipColon();
        _updateLocation();
        if (i_skipColon == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return str.equals(str_parseName);
        }
        if (i_skipColon == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (i_skipColon == 46) {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        } else if (i_skipColon == 91) {
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (i_skipColon == 102) {
            _matchFalse();
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (i_skipColon == 110) {
            _matchNull();
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (i_skipColon == 116) {
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (i_skipColon != 123) {
            switch (i_skipColon) {
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                case 50:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                case 53:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                    jsonToken_parseNegNumber = _parsePosNumber(i_skipColon);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleOddValue(i_skipColon);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        }
        this._nextToken = jsonToken_parseNegNumber;
        return str.equals(str_parseName);
    }

    public boolean _loadMore() throws IOException {
        Reader reader = this._reader;
        if (reader != null) {
            char[] cArr = this._inputBuffer;
            int i9 = reader.read(cArr, 0, cArr.length);
            if (i9 > 0) {
                int i10 = this._inputEnd;
                long j9 = i10;
                this._currInputProcessed += j9;
                this._currInputRowStart -= i10;
                this._nameStartOffset -= j9;
                this._inputPtr = 0;
                this._inputEnd = i9;
                return true;
            }
            _closeInput();
            if (i9 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this._inputEnd);
            }
        }
        return false;
    }

    public void _loadMoreGuaranteed() {
        if (_loadMore()) {
            return;
        }
        _reportInvalidEOF();
    }

    public final void _matchToken(String str, int i9) {
        int i10;
        int length = str.length();
        if (this._inputPtr + length >= this._inputEnd) {
            _matchToken2(str, i9);
            return;
        }
        do {
            if (this._inputBuffer[this._inputPtr] != str.charAt(i9)) {
                _reportInvalidToken(str.substring(0, i9));
            }
            i10 = this._inputPtr + 1;
            this._inputPtr = i10;
            i9++;
        } while (i9 < length);
        char c9 = this._inputBuffer[i10];
        if (c9 < '0' || c9 == ']' || c9 == '}') {
            return;
        }
        _checkMatchEnd(str, i9, c9);
    }

    public String _parseAposName() {
        int i9 = this._inputPtr;
        int i10 = this._hashSeed;
        int i11 = this._inputEnd;
        if (i9 < i11) {
            int[] iArr = _icLatin1;
            int length = iArr.length;
            do {
                char[] cArr = this._inputBuffer;
                char c9 = cArr[i9];
                if (c9 != '\'') {
                    if (c9 < length && iArr[c9] != 0) {
                        break;
                    }
                    i10 = (i10 * 33) + c9;
                    i9++;
                } else {
                    int i12 = this._inputPtr;
                    this._inputPtr = i9 + 1;
                    return this._symbols.findSymbol(cArr, i12, i9 - i12, i10);
                }
            } while (i9 < i11);
        }
        int i13 = this._inputPtr;
        this._inputPtr = i9;
        return _parseName2(i13, i10, 39);
    }

    public final JsonToken _parseFloatThatStartsWithPeriod() {
        if (!isEnabled(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
            return _handleOddValue(46);
        }
        int i9 = this._inputPtr;
        return _parseFloat(46, i9 - 1, i9, false, 0);
    }

    public final String _parseName() {
        int i9 = this._inputPtr;
        int i10 = this._hashSeed;
        int[] iArr = _icLatin1;
        while (i9 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            char c9 = cArr[i9];
            if (c9 < iArr.length && iArr[c9] != 0) {
                if (c9 != '\"') {
                    break;
                }
                int i11 = this._inputPtr;
                this._inputPtr = i9 + 1;
                return this._symbols.findSymbol(cArr, i11, i9 - i11, i10);
            }
            i10 = (i10 * 33) + c9;
            i9++;
        }
        int i12 = this._inputPtr;
        this._inputPtr = i9;
        return _parseName2(i12, i10, 34);
    }

    public final JsonToken _parseNegNumber() {
        int i9 = this._inputPtr;
        int i10 = i9 - 1;
        int i11 = this._inputEnd;
        if (i9 >= i11) {
            return _parseNumber2(true, i10);
        }
        int i12 = i9 + 1;
        char c9 = this._inputBuffer[i9];
        if (c9 > '9' || c9 < '0') {
            this._inputPtr = i12;
            return _handleInvalidNumberStart(c9, true);
        }
        if (c9 == '0') {
            return _parseNumber2(true, i10);
        }
        int i13 = 1;
        while (i12 < i11) {
            int i14 = i12 + 1;
            char c10 = this._inputBuffer[i12];
            if (c10 < '0' || c10 > '9') {
                if (c10 == '.' || c10 == 'e' || c10 == 'E') {
                    this._inputPtr = i14;
                    return _parseFloat(c10, i10, i14, true, i13);
                }
                this._inputPtr = i12;
                if (this._parsingContext.inRoot()) {
                    _verifyRootSpace(c10);
                }
                this._textBuffer.resetWithShared(this._inputBuffer, i10, i12 - i10);
                return resetInt(true, i13);
            }
            i13++;
            i12 = i14;
        }
        return _parseNumber2(true, i10);
    }

    public final JsonToken _parsePosNumber(int i9) {
        int i10 = this._inputPtr;
        int i11 = i10 - 1;
        int i12 = this._inputEnd;
        if (i9 == 48) {
            return _parseNumber2(false, i11);
        }
        int i13 = 1;
        while (i10 < i12) {
            int i14 = i10 + 1;
            char c9 = this._inputBuffer[i10];
            if (c9 < '0' || c9 > '9') {
                if (c9 == '.' || c9 == 'e' || c9 == 'E') {
                    this._inputPtr = i14;
                    return _parseFloat(c9, i11, i14, false, i13);
                }
                this._inputPtr = i10;
                if (this._parsingContext.inRoot()) {
                    _verifyRootSpace(c9);
                }
                this._textBuffer.resetWithShared(this._inputBuffer, i11, i10 - i11);
                return resetInt(false, i13);
            }
            i13++;
            i10 = i14;
        }
        this._inputPtr = i11;
        return _parseNumber2(false, i11);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a A[DONT_INVERT, PHI: r10
  0x003a: PHI (r10v4 int) = (r10v3 int), (r10v22 int) binds: [B:9:0x002b, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x011b A[EDGE_INSN: B:56:0x011b->B:57:0x0123 BREAK  A[LOOP:0: B:3:0x000e->B:77:0x000e]] */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0108 A[SYNTHETIC] */
    public int _readBinary(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int i9;
        char c9;
        int iDecodeBase64Char;
        int i10;
        char c10;
        int iDecodeBase64Char2;
        int i11;
        char c11;
        int iDecodeBase64Char3;
        char c12;
        int i12 = 3;
        int length = bArr.length - 3;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            char[] cArr = this._inputBuffer;
            int i15 = this._inputPtr;
            this._inputPtr = i15 + 1;
            char c13 = cArr[i15];
            if (c13 > ' ') {
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(c13);
                if (iDecodeBase64Char4 < 0) {
                    if (c13 == '\"') {
                        break;
                    }
                    iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, c13, 0);
                    if (iDecodeBase64Char4 >= 0) {
                        if (i13 > length) {
                            i14 += i13;
                            outputStream.write(bArr, 0, i13);
                            i13 = 0;
                        }
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        char[] cArr2 = this._inputBuffer;
                        int i16 = this._inputPtr;
                        this._inputPtr = i16 + 1;
                        c9 = cArr2[i16];
                        iDecodeBase64Char = base64Variant.decodeBase64Char(c9);
                        if (iDecodeBase64Char < 0) {
                            iDecodeBase64Char = _decodeBase64Escape(base64Variant, c9, 1);
                        }
                        i10 = (iDecodeBase64Char4 << 6) | iDecodeBase64Char;
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        char[] cArr3 = this._inputBuffer;
                        int i17 = this._inputPtr;
                        this._inputPtr = i17 + 1;
                        c10 = cArr3[i17];
                        iDecodeBase64Char2 = base64Variant.decodeBase64Char(c10);
                        if (iDecodeBase64Char2 >= 0) {
                            if (iDecodeBase64Char2 != -2) {
                                if (c10 == '\"') {
                                    int i18 = i13 + 1;
                                    bArr[i13] = (byte) (i10 >> 4);
                                    if (base64Variant.usesPadding()) {
                                        this._inputPtr--;
                                        _handleBase64MissingPadding(base64Variant);
                                    }
                                    i13 = i18;
                                    break;
                                }
                                iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, c10, 2);
                            }
                            if (iDecodeBase64Char2 == -2) {
                                if (this._inputPtr >= this._inputEnd) {
                                    _loadMoreGuaranteed();
                                }
                                char[] cArr4 = this._inputBuffer;
                                int i19 = this._inputPtr;
                                this._inputPtr = i19 + 1;
                                c12 = cArr4[i19];
                                if (base64Variant.usesPaddingChar(c12)) {
                                }
                                bArr[i13] = (byte) (i10 >> 4);
                                i13++;
                            }
                        }
                        i11 = (i10 << 6) | iDecodeBase64Char2;
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        char[] cArr5 = this._inputBuffer;
                        int i20 = this._inputPtr;
                        this._inputPtr = i20 + 1;
                        c11 = cArr5[i20];
                        iDecodeBase64Char3 = base64Variant.decodeBase64Char(c11);
                        if (iDecodeBase64Char3 < 0) {
                            if (iDecodeBase64Char3 != -2) {
                                i9 = 3;
                            } else {
                                if (c11 == '\"') {
                                    int i21 = i13 + 1;
                                    bArr[i13] = (byte) (i11 >> 10);
                                    i13 += 2;
                                    bArr[i21] = (byte) (i11 >> 2);
                                    if (base64Variant.usesPadding()) {
                                        break;
                                    }
                                    this._inputPtr--;
                                    _handleBase64MissingPadding(base64Variant);
                                    break;
                                }
                                i9 = 3;
                                iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, c11, 3);
                            }
                            if (iDecodeBase64Char3 == -2) {
                                int i22 = i13 + 1;
                                bArr[i13] = (byte) (i11 >> 10);
                                i13 += 2;
                                bArr[i22] = (byte) (i11 >> 2);
                            }
                            i12 = i9;
                        } else {
                            i9 = 3;
                        }
                        int i23 = (i11 << 6) | iDecodeBase64Char3;
                        bArr[i13] = (byte) (i23 >> 16);
                        int i24 = i13 + 2;
                        bArr[i13 + 1] = (byte) (i23 >> 8);
                        i13 += 3;
                        bArr[i24] = (byte) i23;
                        i12 = i9;
                    }
                } else {
                    if (i13 > length) {
                        i14 += i13;
                        outputStream.write(bArr, 0, i13);
                        i13 = 0;
                    }
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    char[] cArr6 = this._inputBuffer;
                    int i110 = this._inputPtr;
                    this._inputPtr = i110 + 1;
                    c9 = cArr6[i110];
                    iDecodeBase64Char = base64Variant.decodeBase64Char(c9);
                    if (iDecodeBase64Char < 0) {
                        iDecodeBase64Char = _decodeBase64Escape(base64Variant, c9, 1);
                    }
                    i10 = (iDecodeBase64Char4 << 6) | iDecodeBase64Char;
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    char[] cArr7 = this._inputBuffer;
                    int i111 = this._inputPtr;
                    this._inputPtr = i111 + 1;
                    c10 = cArr7[i111];
                    iDecodeBase64Char2 = base64Variant.decodeBase64Char(c10);
                    if (iDecodeBase64Char2 >= 0) {
                        if (iDecodeBase64Char2 != -2) {
                            if (c10 == '\"') {
                                int i112 = i13 + 1;
                                bArr[i13] = (byte) (i10 >> 4);
                                if (base64Variant.usesPadding()) {
                                    this._inputPtr--;
                                    _handleBase64MissingPadding(base64Variant);
                                }
                                i13 = i112;
                                break;
                            }
                            iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, c10, 2);
                        }
                        if (iDecodeBase64Char2 == -2) {
                            if (this._inputPtr >= this._inputEnd) {
                                _loadMoreGuaranteed();
                            }
                            char[] cArr8 = this._inputBuffer;
                            int i113 = this._inputPtr;
                            this._inputPtr = i113 + 1;
                            c12 = cArr8[i113];
                            if (base64Variant.usesPaddingChar(c12) && _decodeBase64Escape(base64Variant, c12, i12) != -2) {
                                throw reportInvalidBase64Char(base64Variant, c12, i12, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                            }
                            bArr[i13] = (byte) (i10 >> 4);
                            i13++;
                        }
                    }
                    i11 = (i10 << 6) | iDecodeBase64Char2;
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    char[] cArr9 = this._inputBuffer;
                    int i25 = this._inputPtr;
                    this._inputPtr = i25 + 1;
                    c11 = cArr9[i25];
                    iDecodeBase64Char3 = base64Variant.decodeBase64Char(c11);
                    if (iDecodeBase64Char3 < 0) {
                        if (iDecodeBase64Char3 != -2) {
                            i9 = 3;
                        } else {
                            if (c11 == '\"') {
                                int i26 = i13 + 1;
                                bArr[i13] = (byte) (i11 >> 10);
                                i13 += 2;
                                bArr[i26] = (byte) (i11 >> 2);
                                if (base64Variant.usesPadding()) {
                                    break;
                                }
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                                break;
                            }
                            i9 = 3;
                            iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, c11, 3);
                        }
                        if (iDecodeBase64Char3 == -2) {
                            int i27 = i13 + 1;
                            bArr[i13] = (byte) (i11 >> 10);
                            i13 += 2;
                            bArr[i27] = (byte) (i11 >> 2);
                        }
                        i12 = i9;
                    } else {
                        i9 = 3;
                    }
                    int i28 = (i11 << 6) | iDecodeBase64Char3;
                    bArr[i13] = (byte) (i28 >> 16);
                    int i29 = i13 + 2;
                    bArr[i13 + 1] = (byte) (i28 >> 8);
                    i13 += 3;
                    bArr[i29] = (byte) i28;
                    i12 = i9;
                }
            }
            i9 = i12;
            i12 = i9;
        }
        this._tokenIncomplete = false;
        if (i13 <= 0) {
            return i14;
        }
        int i30 = i14 + i13;
        outputStream.write(bArr, 0, i13);
        return i30;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    public void _releaseBuffers() {
        char[] cArr;
        super._releaseBuffers();
        this._symbols.release();
        if (!this._bufferRecyclable || (cArr = this._inputBuffer) == null) {
            return;
        }
        this._inputBuffer = null;
        this._ioContext.releaseTokenBuffer(cArr);
    }

    public void _reportInvalidToken(String str) {
        _reportInvalidToken(str, _validJsonTokenList());
    }

    public final void _skipCR() {
        if (this._inputPtr < this._inputEnd || _loadMore()) {
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            if (cArr[i9] == '\n') {
                this._inputPtr = i9 + 1;
            }
        }
        this._currInputRow++;
        this._currInputRowStart = this._inputPtr;
    }

    public final void _skipString() {
        this._tokenIncomplete = false;
        int i9 = this._inputPtr;
        int i10 = this._inputEnd;
        char[] cArr = this._inputBuffer;
        while (true) {
            if (i9 >= i10) {
                this._inputPtr = i9;
                if (!_loadMore()) {
                    _reportInvalidEOF(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
                }
                i9 = this._inputPtr;
                i10 = this._inputEnd;
            }
            int i11 = i9 + 1;
            char c9 = cArr[i9];
            if (c9 <= '\\') {
                if (c9 == '\\') {
                    this._inputPtr = i11;
                    _decodeEscaped();
                    i9 = this._inputPtr;
                    i10 = this._inputEnd;
                } else if (c9 <= '\"') {
                    if (c9 == '\"') {
                        this._inputPtr = i11;
                        return;
                    } else if (c9 < ' ') {
                        this._inputPtr = i11;
                        _throwUnquotedSpace(c9, "string value");
                    }
                }
            }
            i9 = i11;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public void finishToken() {
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public byte[] getBinaryValue(Base64Variant base64Variant) throws JsonParseException {
        byte[] bArr;
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_EMBEDDED_OBJECT && (bArr = this._binaryValue) != null) {
            return bArr;
        }
        if (jsonToken != JsonToken.VALUE_STRING) {
            _reportError("Current token (" + this._currToken + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this._tokenIncomplete) {
            try {
                this._binaryValue = _decodeBase64(base64Variant);
                this._tokenIncomplete = false;
            } catch (IllegalArgumentException e9) {
                throw _constructError("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e9.getMessage());
            }
        } else if (this._binaryValue == null) {
            ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(getText(), byteArrayBuilder_getByteArrayBuilder, base64Variant);
            this._binaryValue = byteArrayBuilder_getByteArrayBuilder.toByteArray();
        }
        return this._binaryValue;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public ObjectCodec getCodec() {
        return this._objectCodec;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    public JsonLocation getCurrentLocation() {
        int i9 = (this._inputPtr - this._currInputRowStart) + 1;
        return new JsonLocation(_getSourceReference(), -1L, ((long) this._inputPtr) + this._currInputProcessed, this._currInputRow, i9);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public Object getInputSource() {
        return this._reader;
    }

    @Deprecated
    public char getNextChar(String str) {
        return getNextChar(str, null);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JacksonFeatureSet<StreamReadCapability> getReadCapabilities() {
        return ParserBase.JSON_READ_CAPABILITIES;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final String getText() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return _getText2(jsonToken);
        }
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.contentsAsString();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final char[] getTextCharacters() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return null;
        }
        int iM12698id = jsonToken.m12698id();
        if (iM12698id != 5) {
            if (iM12698id != 6) {
                if (iM12698id != 7 && iM12698id != 8) {
                    return this._currToken.asCharArray();
                }
            } else if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.getTextBuffer();
        }
        if (!this._nameCopied) {
            String currentName = this._parsingContext.getCurrentName();
            int length = currentName.length();
            char[] cArr = this._nameCopyBuffer;
            if (cArr == null) {
                this._nameCopyBuffer = this._ioContext.allocNameCopyBuffer(length);
            } else if (cArr.length < length) {
                this._nameCopyBuffer = new char[length];
            }
            currentName.getChars(0, length, this._nameCopyBuffer, 0);
            this._nameCopied = true;
        }
        return this._nameCopyBuffer;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final int getTextLength() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        int iM12698id = jsonToken.m12698id();
        if (iM12698id == 5) {
            return this._parsingContext.getCurrentName().length();
        }
        if (iM12698id != 6) {
            if (iM12698id != 7 && iM12698id != 8) {
                return this._currToken.asCharArray().length;
            }
        } else if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getTextOffset() {
        /*
            r3 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r3._currToken
            r1 = 0
            if (r0 == 0) goto L24
            int r0 = r0.m12698id()
            r2 = 6
            if (r0 == r2) goto L14
            r2 = 7
            if (r0 == r2) goto L1d
            r2 = 8
            if (r0 == r2) goto L1d
            goto L24
        L14:
            boolean r0 = r3._tokenIncomplete
            if (r0 == 0) goto L1d
            r3._tokenIncomplete = r1
            r3._finishString()
        L1d:
            com.fasterxml.jackson.core.util.TextBuffer r0 = r3._textBuffer
            int r0 = r0.getTextOffset()
            return r0
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser.getTextOffset():int");
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    public JsonLocation getTokenLocation() {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return new JsonLocation(_getSourceReference(), -1L, this._tokenInputTotal - 1, this._tokenInputRow, this._tokenInputCol);
        }
        return new JsonLocation(_getSourceReference(), -1L, this._currInputProcessed + (this._nameStartOffset - 1), this._nameStartRow, this._nameStartCol);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final String getValueAsString() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? getCurrentName() : super.getValueAsString(null);
        }
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.contentsAsString();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public final Boolean nextBooleanValue() throws JsonParseException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            JsonToken jsonTokenNextToken = nextToken();
            if (jsonTokenNextToken != null) {
                int iM12698id = jsonTokenNextToken.m12698id();
                if (iM12698id == 9) {
                    return Boolean.TRUE;
                }
                if (iM12698id == 10) {
                    return Boolean.FALSE;
                }
            }
            return null;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_TRUE) {
            return Boolean.TRUE;
        }
        if (jsonToken == JsonToken.VALUE_FALSE) {
            return Boolean.FALSE;
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public boolean nextFieldName(SerializableString serializableString) throws JsonParseException {
        int i9 = 0;
        this._numTypesValid = 0;
        if (this._currToken == JsonToken.FIELD_NAME) {
            _nextAfterName();
            return false;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int i_skipWSOrEnd = _skipWSOrEnd();
        if (i_skipWSOrEnd < 0) {
            close();
            this._currToken = null;
            return false;
        }
        this._binaryValue = null;
        if (i_skipWSOrEnd == 93 || i_skipWSOrEnd == 125) {
            _closeScope(i_skipWSOrEnd);
            return false;
        }
        if (this._parsingContext.expectComma()) {
            i_skipWSOrEnd = _skipComma(i_skipWSOrEnd);
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0 && (i_skipWSOrEnd == 93 || i_skipWSOrEnd == 125)) {
                _closeScope(i_skipWSOrEnd);
                return false;
            }
        }
        if (!this._parsingContext.inObject()) {
            _updateLocation();
            _nextTokenNotInObject(i_skipWSOrEnd);
            return false;
        }
        _updateNameLocation();
        if (i_skipWSOrEnd == 34) {
            char[] cArrAsQuotedChars = serializableString.asQuotedChars();
            int length = cArrAsQuotedChars.length;
            int i10 = this._inputPtr;
            if (i10 + length + 4 < this._inputEnd) {
                int i11 = length + i10;
                if (this._inputBuffer[i11] == '\"') {
                    while (i10 != i11) {
                        if (cArrAsQuotedChars[i9] == this._inputBuffer[i10]) {
                            i9++;
                            i10++;
                        }
                    }
                    this._parsingContext.setCurrentName(serializableString.getValue());
                    _isNextTokenNameYes(_skipColonFast(i10 + 1));
                    return true;
                }
            }
        }
        return _isNextTokenNameMaybe(i_skipWSOrEnd, serializableString.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public final int nextIntValue(int i9) {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getIntValue() : i9;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getIntValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return i9;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public final long nextLongValue(long j9) {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getLongValue() : j9;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getLongValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return j9;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public final String nextTextValue() {
        if (this._currToken != JsonToken.FIELD_NAME) {
            if (nextToken() == JsonToken.VALUE_STRING) {
                return getText();
            }
            return null;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsAsString();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final JsonToken nextToken() throws JsonParseException {
        JsonToken jsonToken_parseNegNumber;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return _nextAfterName();
        }
        this._numTypesValid = 0;
        if (this._tokenIncomplete) {
            _skipString();
        }
        int i_skipWSOrEnd = _skipWSOrEnd();
        if (i_skipWSOrEnd < 0) {
            close();
            this._currToken = null;
            return null;
        }
        this._binaryValue = null;
        if (i_skipWSOrEnd == 93 || i_skipWSOrEnd == 125) {
            _closeScope(i_skipWSOrEnd);
            return this._currToken;
        }
        if (this._parsingContext.expectComma()) {
            i_skipWSOrEnd = _skipComma(i_skipWSOrEnd);
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0 && (i_skipWSOrEnd == 93 || i_skipWSOrEnd == 125)) {
                _closeScope(i_skipWSOrEnd);
                return this._currToken;
            }
        }
        boolean zInObject = this._parsingContext.inObject();
        if (zInObject) {
            _updateNameLocation();
            this._parsingContext.setCurrentName(i_skipWSOrEnd == 34 ? _parseName() : _handleOddName(i_skipWSOrEnd));
            this._currToken = jsonToken2;
            i_skipWSOrEnd = _skipColon();
        }
        _updateLocation();
        if (i_skipWSOrEnd == 34) {
            this._tokenIncomplete = true;
            jsonToken_parseNegNumber = JsonToken.VALUE_STRING;
        } else if (i_skipWSOrEnd == 91) {
            if (!zInObject) {
                this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
            }
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (i_skipWSOrEnd == 102) {
            _matchFalse();
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (i_skipWSOrEnd == 110) {
            _matchNull();
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (i_skipWSOrEnd == 116) {
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (i_skipWSOrEnd == 123) {
            if (!zInObject) {
                this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
            }
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        } else if (i_skipWSOrEnd == 125) {
            _reportUnexpectedChar(i_skipWSOrEnd, "expected a value");
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (i_skipWSOrEnd == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (i_skipWSOrEnd != 46) {
            switch (i_skipWSOrEnd) {
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                case 50:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                case 53:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                    jsonToken_parseNegNumber = _parsePosNumber(i_skipWSOrEnd);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleOddValue(i_skipWSOrEnd);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        }
        if (zInObject) {
            this._nextToken = jsonToken_parseNegNumber;
            return this._currToken;
        }
        this._currToken = jsonToken_parseNegNumber;
        return jsonToken_parseNegNumber;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int readBinaryValue(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this._tokenIncomplete || this._currToken != JsonToken.VALUE_STRING) {
            byte[] binaryValue = getBinaryValue(base64Variant);
            outputStream.write(binaryValue);
            return binaryValue.length;
        }
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            return _readBinary(base64Variant, outputStream, bArrAllocBase64Buffer);
        } finally {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int releaseBuffered(Writer writer) throws IOException {
        int i9 = this._inputEnd;
        int i10 = this._inputPtr;
        int i11 = i9 - i10;
        if (i11 < 1) {
            return 0;
        }
        this._inputPtr = i10 + i11;
        writer.write(this._inputBuffer, i10, i11);
        return i11;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public void setCodec(ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
    }

    public void _reportInvalidToken(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this._inputPtr < this._inputEnd || _loadMore()) {
                char c9 = this._inputBuffer[this._inputPtr];
                if (Character.isJavaIdentifierPart(c9)) {
                    this._inputPtr++;
                    sb.append(c9);
                }
            }
            _reportError("Unrecognized token '%s': was expecting %s", sb, str2);
        } while (sb.length() < 256);
        sb.append("...");
        _reportError("Unrecognized token '%s': was expecting %s", sb, str2);
    }

    public char getNextChar(String str, JsonToken jsonToken) {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(str, jsonToken);
        }
        char[] cArr = this._inputBuffer;
        int i9 = this._inputPtr;
        this._inputPtr = i9 + 1;
        return cArr[i9];
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int getText(Writer writer) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsToWriter(writer);
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            String currentName = this._parsingContext.getCurrentName();
            writer.write(currentName);
            return currentName.length();
        }
        if (jsonToken == null) {
            return 0;
        }
        if (jsonToken.isNumeric()) {
            return this._textBuffer.contentsToWriter(writer);
        }
        char[] cArrAsCharArray = jsonToken.asCharArray();
        writer.write(cArrAsCharArray);
        return cArrAsCharArray.length;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public final String getValueAsString(String str) {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsAsString();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return getCurrentName();
        }
        return super.getValueAsString(str);
    }

    public ReaderBasedJsonParser(IOContext iOContext, int i9, Reader reader, ObjectCodec objectCodec, CharsToNameCanonicalizer charsToNameCanonicalizer) {
        super(iOContext, i9);
        this._reader = reader;
        this._inputBuffer = iOContext.allocTokenBuffer();
        this._inputPtr = 0;
        this._inputEnd = 0;
        this._objectCodec = objectCodec;
        this._symbols = charsToNameCanonicalizer;
        this._hashSeed = charsToNameCanonicalizer.hashSeed();
        this._bufferRecyclable = true;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String nextFieldName() throws JsonParseException {
        JsonToken jsonToken_parseNegNumber;
        this._numTypesValid = 0;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            _nextAfterName();
            return null;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int i_skipWSOrEnd = _skipWSOrEnd();
        if (i_skipWSOrEnd < 0) {
            close();
            this._currToken = null;
            return null;
        }
        this._binaryValue = null;
        if (i_skipWSOrEnd != 93 && i_skipWSOrEnd != 125) {
            if (this._parsingContext.expectComma()) {
                i_skipWSOrEnd = _skipComma(i_skipWSOrEnd);
                if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0 && (i_skipWSOrEnd == 93 || i_skipWSOrEnd == 125)) {
                    _closeScope(i_skipWSOrEnd);
                    return null;
                }
            }
            if (!this._parsingContext.inObject()) {
                _updateLocation();
                _nextTokenNotInObject(i_skipWSOrEnd);
                return null;
            }
            _updateNameLocation();
            String str_parseName = i_skipWSOrEnd == 34 ? _parseName() : _handleOddName(i_skipWSOrEnd);
            this._parsingContext.setCurrentName(str_parseName);
            this._currToken = jsonToken2;
            int i_skipColon = _skipColon();
            _updateLocation();
            if (i_skipColon == 34) {
                this._tokenIncomplete = true;
                this._nextToken = JsonToken.VALUE_STRING;
                return str_parseName;
            }
            if (i_skipColon == 45) {
                jsonToken_parseNegNumber = _parseNegNumber();
            } else if (i_skipColon == 46) {
                jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
            } else if (i_skipColon == 91) {
                jsonToken_parseNegNumber = JsonToken.START_ARRAY;
            } else if (i_skipColon == 102) {
                _matchFalse();
                jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
            } else if (i_skipColon == 110) {
                _matchNull();
                jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
            } else if (i_skipColon == 116) {
                _matchTrue();
                jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
            } else if (i_skipColon != 123) {
                switch (i_skipColon) {
                    case 48:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    case 50:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    case 53:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                        jsonToken_parseNegNumber = _parsePosNumber(i_skipColon);
                        break;
                    default:
                        jsonToken_parseNegNumber = _handleOddValue(i_skipColon);
                        break;
                }
            } else {
                jsonToken_parseNegNumber = JsonToken.START_OBJECT;
            }
            this._nextToken = jsonToken_parseNegNumber;
            return str_parseName;
        }
        _closeScope(i_skipWSOrEnd);
        return null;
    }
}
