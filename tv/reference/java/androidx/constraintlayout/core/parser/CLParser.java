package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: loaded from: classes.dex */
public class CLParser {
    static boolean DEBUG = false;
    private boolean hasComment = false;
    private int lineNumber;
    private String mContent;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.parser.CLParser$1 */
    public static /* synthetic */ class C23431 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE = iArr;
            try {
                iArr[TYPE.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public CLParser(String str) {
        this.mContent = str;
    }

    private CLElement createElement(CLElement cLElement, int i9, TYPE type, boolean z9, char[] cArr) {
        CLElement cLElementAllocate;
        if (DEBUG) {
            System.out.println("CREATE " + type + " at " + cArr[i9]);
        }
        switch (C23431.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[type.ordinal()]) {
            case 1:
                cLElementAllocate = CLObject.allocate(cArr);
                i9++;
                break;
            case 2:
                cLElementAllocate = CLArray.allocate(cArr);
                i9++;
                break;
            case 3:
                cLElementAllocate = CLString.allocate(cArr);
                break;
            case 4:
                cLElementAllocate = CLNumber.allocate(cArr);
                break;
            case 5:
                cLElementAllocate = CLKey.allocate(cArr);
                break;
            case 6:
                cLElementAllocate = CLToken.allocate(cArr);
                break;
            default:
                cLElementAllocate = null;
                break;
        }
        if (cLElementAllocate == null) {
            return null;
        }
        cLElementAllocate.setLine(this.lineNumber);
        if (z9) {
            cLElementAllocate.setStart(i9);
        }
        if (cLElement instanceof CLContainer) {
            cLElementAllocate.setContainer((CLContainer) cLElement);
        }
        return cLElementAllocate;
    }

    private CLElement getNextJsonElement(int i9, char c9, CLElement cLElement, char[] cArr) throws CLParsingException {
        if (c9 == '\t' || c9 == '\n' || c9 == '\r' || c9 == ' ') {
            return cLElement;
        }
        if (c9 == '\"' || c9 == '\'') {
            return cLElement instanceof CLObject ? createElement(cLElement, i9, TYPE.KEY, true, cArr) : createElement(cLElement, i9, TYPE.STRING, true, cArr);
        }
        if (c9 == '[') {
            return createElement(cLElement, i9, TYPE.ARRAY, true, cArr);
        }
        if (c9 != ']') {
            if (c9 == '{') {
                return createElement(cLElement, i9, TYPE.OBJECT, true, cArr);
            }
            if (c9 != '}') {
                switch (c9) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    case '2':
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    case '5':
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case '9':
                        return createElement(cLElement, i9, TYPE.NUMBER, true, cArr);
                    case ',':
                    case ':':
                        return cLElement;
                    case '/':
                        int i10 = i9 + 1;
                        if (i10 >= cArr.length || cArr[i10] != '/') {
                            return cLElement;
                        }
                        this.hasComment = true;
                        return cLElement;
                    default:
                        if (!(cLElement instanceof CLContainer) || (cLElement instanceof CLObject)) {
                            return createElement(cLElement, i9, TYPE.KEY, true, cArr);
                        }
                        CLElement cLElementCreateElement = createElement(cLElement, i9, TYPE.TOKEN, true, cArr);
                        CLToken cLToken = (CLToken) cLElementCreateElement;
                        if (cLToken.validate(c9, i9)) {
                            return cLElementCreateElement;
                        }
                        throw new CLParsingException("incorrect token <" + c9 + "> at line " + this.lineNumber, cLToken);
                }
            }
        }
        cLElement.setEnd(i9 - 1);
        CLElement container = cLElement.getContainer();
        container.setEnd(i9);
        return container;
    }

    public static CLObject parse(String str) {
        return new CLParser(str).parse();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x014c A[EDGE_INSN: B:106:0x014c->B:116:? BREAK  A[LOOP:1: B:14:0x0036->B:86:0x0146], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    public CLObject parse() throws CLParsingException {
        boolean z9;
        long j9;
        char c9;
        long j10;
        CLToken cLToken;
        long j11;
        char[] charArray = this.mContent.toCharArray();
        int length = charArray.length;
        int i9 = 1;
        this.lineNumber = 1;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char c10 = charArray[i10];
            if (c10 == '{') {
                break;
            }
            if (c10 == '\n') {
                this.lineNumber++;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        CLObject cLObjectAllocate = CLObject.allocate(charArray);
        cLObjectAllocate.setLine(this.lineNumber);
        cLObjectAllocate.setStart(i10);
        int i11 = i10 + 1;
        CLElement container = cLObjectAllocate;
        while (i11 < length) {
            char c11 = charArray[i11];
            if (c11 == '\n') {
                this.lineNumber += i9;
            }
            if (this.hasComment) {
                if (c11 == '\n') {
                    this.hasComment = z10;
                    if (container == null) {
                        break;
                        break;
                    }
                    if (container.isDone()) {
                        container = getNextJsonElement(i11, c11, container, charArray);
                    } else if (container instanceof CLObject) {
                        if (c11 == '}') {
                            container.setEnd(i11 - 1);
                        } else {
                            container = getNextJsonElement(i11, c11, container, charArray);
                        }
                    } else if (container instanceof CLArray) {
                        z9 = container instanceof CLString;
                        if (z9) {
                            j11 = container.start;
                            if (charArray[(int) j11] == c11) {
                                container.setStart(j11 + 1);
                                container.setEnd(i11 - 1);
                            }
                        } else {
                            if (container instanceof CLToken) {
                                cLToken = (CLToken) container;
                                if (!cLToken.validate(c11, i11)) {
                                    throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.lineNumber, cLToken);
                                }
                            }
                            if (container instanceof CLKey) {
                                j9 = container.start;
                                c9 = charArray[(int) j9];
                                if (c9 != '\'') {
                                    container.setStart(j9 + 1);
                                    container.setEnd(i11 - 1);
                                } else {
                                    container.setStart(j9 + 1);
                                    container.setEnd(i11 - 1);
                                }
                            } else {
                                j9 = container.start;
                                c9 = charArray[(int) j9];
                                if (c9 != '\'') {
                                    container.setStart(j9 + 1);
                                    container.setEnd(i11 - 1);
                                } else {
                                    container.setStart(j9 + 1);
                                    container.setEnd(i11 - 1);
                                }
                            }
                            if (!container.isDone()) {
                                j10 = i11 - 1;
                                container.setEnd(j10);
                                if (c11 != '}') {
                                    container = container.getContainer();
                                    container.setEnd(j10);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j10);
                                    }
                                } else {
                                    container = container.getContainer();
                                    container.setEnd(j10);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j10);
                                    }
                                }
                            }
                        }
                    } else if (c11 == ']') {
                        container.setEnd(i11 - 1);
                    } else {
                        container = getNextJsonElement(i11, c11, container, charArray);
                    }
                    if (!container.isDone()) {
                    }
                } else {
                    continue;
                }
            } else {
                if (container == null) {
                    break;
                }
                if (container.isDone()) {
                    container = getNextJsonElement(i11, c11, container, charArray);
                } else if (container instanceof CLObject) {
                    if (c11 == '}') {
                        container.setEnd(i11 - 1);
                    } else {
                        container = getNextJsonElement(i11, c11, container, charArray);
                    }
                } else if (container instanceof CLArray) {
                    z9 = container instanceof CLString;
                    if (z9) {
                        j11 = container.start;
                        if (charArray[(int) j11] == c11) {
                            container.setStart(j11 + 1);
                            container.setEnd(i11 - 1);
                        }
                    } else {
                        if (container instanceof CLToken) {
                            cLToken = (CLToken) container;
                            if (!cLToken.validate(c11, i11)) {
                                throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.lineNumber, cLToken);
                            }
                        }
                        if ((container instanceof CLKey) || z9) {
                            j9 = container.start;
                            c9 = charArray[(int) j9];
                            if ((c9 != '\'' || c9 == '\"') && c9 == c11) {
                                container.setStart(j9 + 1);
                                container.setEnd(i11 - 1);
                            }
                        }
                        if (!container.isDone() && (c11 == '}' || c11 == ']' || c11 == ',' || c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\n' || c11 == ':')) {
                            j10 = i11 - 1;
                            container.setEnd(j10);
                            if (c11 != '}' || c11 == ']') {
                                container = container.getContainer();
                                container.setEnd(j10);
                                if (container instanceof CLKey) {
                                    container = container.getContainer();
                                    container.setEnd(j10);
                                }
                            }
                        }
                    }
                } else if (c11 == ']') {
                    container.setEnd(i11 - 1);
                } else {
                    container = getNextJsonElement(i11, c11, container, charArray);
                }
                if (!container.isDone() && (!(container instanceof CLKey) || ((CLKey) container).mElements.size() > 0)) {
                    container = container.getContainer();
                }
            }
            i11++;
            i9 = 1;
            z10 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof CLString) {
                container.setStart(((int) container.start) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (DEBUG) {
            System.out.println("Root: " + cLObjectAllocate.toJSON());
        }
        return cLObjectAllocate;
    }
}
