package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLToken extends CLElement {
    int index;
    char[] tokenFalse;
    char[] tokenNull;
    char[] tokenTrue;
    Type type;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.parser.CLToken$1 */
    public static /* synthetic */ class C23441 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type = iArr;
            try {
                iArr[Type.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public CLToken(char[] cArr) {
        super(cArr);
        this.index = 0;
        this.type = Type.UNKNOWN;
        this.tokenTrue = "true".toCharArray();
        this.tokenFalse = "false".toCharArray();
        this.tokenNull = "null".toCharArray();
    }

    public static CLElement allocate(char[] cArr) {
        return new CLToken(cArr);
    }

    public boolean getBoolean() throws CLParsingException {
        Type type = this.type;
        if (type == Type.TRUE) {
            return true;
        }
        if (type == Type.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + content() + ">", this);
    }

    public Type getType() {
        return this.type;
    }

    public boolean isNull() throws CLParsingException {
        if (this.type == Type.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + content() + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i9, int i10) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i9);
        sb.append(content());
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        if (!CLParser.DEBUG) {
            return content();
        }
        return "<" + content() + ">";
    }

    public boolean validate(char c9, long j9) {
        int i9 = C23441.$SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[this.type.ordinal()];
        boolean z9 = false;
        if (i9 == 1) {
            char[] cArr = this.tokenTrue;
            int i10 = this.index;
            z9 = cArr[i10] == c9;
            if (z9 && i10 + 1 == cArr.length) {
                setEnd(j9);
            }
        } else if (i9 == 2) {
            char[] cArr2 = this.tokenFalse;
            int i11 = this.index;
            z9 = cArr2[i11] == c9;
            if (z9 && i11 + 1 == cArr2.length) {
                setEnd(j9);
            }
        } else if (i9 == 3) {
            char[] cArr3 = this.tokenNull;
            int i12 = this.index;
            z9 = cArr3[i12] == c9;
            if (z9 && i12 + 1 == cArr3.length) {
                setEnd(j9);
            }
        } else if (i9 == 4) {
            char[] cArr4 = this.tokenTrue;
            int i13 = this.index;
            if (cArr4[i13] == c9) {
                this.type = Type.TRUE;
            } else if (this.tokenFalse[i13] == c9) {
                this.type = Type.FALSE;
            } else if (this.tokenNull[i13] == c9) {
                this.type = Type.NULL;
            }
            z9 = true;
        }
        this.index++;
        return z9;
    }
}
