package ch.qos.logback.core.subst;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ScanException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Parser {
    int pointer = 0;
    final List<Token> tokenList;

    /* JADX INFO: renamed from: ch.qos.logback.core.subst.Parser$1 */
    public static /* synthetic */ class C35471 {
        static final /* synthetic */ int[] $SwitchMap$ch$qos$logback$core$subst$Token$Type;

        static {
            int[] iArr = new int[Token.Type.values().length];
            $SwitchMap$ch$qos$logback$core$subst$Token$Type = iArr;
            try {
                iArr[Token.Type.LITERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$ch$qos$logback$core$subst$Token$Type[Token.Type.CURLY_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$ch$qos$logback$core$subst$Token$Type[Token.Type.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Parser(List<Token> list) {
        this.tokenList = list;
    }

    /* JADX INFO: renamed from: C */
    private Node m10448C() throws ScanException {
        Node nodeM10449E = m10449E();
        if (isDefaultToken(peekAtCurentToken())) {
            advanceTokenPointer();
            nodeM10449E.append(makeNewLiteralNode(CoreConstants.DEFAULT_VALUE_SEPARATOR));
            nodeM10449E.append(m10449E());
        }
        return nodeM10449E;
    }

    /* JADX INFO: renamed from: E */
    private Node m10449E() throws ScanException {
        Node nodeM10450T = m10450T();
        if (nodeM10450T == null) {
            return null;
        }
        Node nodeEopt = Eopt();
        if (nodeEopt != null) {
            nodeM10450T.append(nodeEopt);
        }
        return nodeM10450T;
    }

    private Node Eopt() {
        if (peekAtCurentToken() == null) {
            return null;
        }
        return m10449E();
    }

    /* JADX INFO: renamed from: T */
    private Node m10450T() throws ScanException {
        Token tokenPeekAtCurentToken = peekAtCurentToken();
        int i9 = C35471.$SwitchMap$ch$qos$logback$core$subst$Token$Type[tokenPeekAtCurentToken.type.ordinal()];
        if (i9 == 1) {
            advanceTokenPointer();
            return makeNewLiteralNode(tokenPeekAtCurentToken.payload);
        }
        if (i9 != 2) {
            if (i9 != 3) {
                return null;
            }
            advanceTokenPointer();
            Node nodeM10451V = m10451V();
            expectCurlyRight(peekAtCurentToken());
            advanceTokenPointer();
            return nodeM10451V;
        }
        advanceTokenPointer();
        Node nodeM10448C = m10448C();
        expectCurlyRight(peekAtCurentToken());
        advanceTokenPointer();
        Node nodeMakeNewLiteralNode = makeNewLiteralNode(CoreConstants.LEFT_ACCOLADE);
        nodeMakeNewLiteralNode.append(nodeM10448C);
        nodeMakeNewLiteralNode.append(makeNewLiteralNode(CoreConstants.RIGHT_ACCOLADE));
        return nodeMakeNewLiteralNode;
    }

    /* JADX INFO: renamed from: V */
    private Node m10451V() {
        Node node = new Node(Node.Type.VARIABLE, m10449E());
        if (isDefaultToken(peekAtCurentToken())) {
            advanceTokenPointer();
            node.defaultPart = m10449E();
        }
        return node;
    }

    private boolean isDefaultToken(Token token) {
        return token != null && token.type == Token.Type.DEFAULT;
    }

    private Node makeNewLiteralNode(String str) {
        return new Node(Node.Type.LITERAL, str);
    }

    public void advanceTokenPointer() {
        this.pointer++;
    }

    public void expectCurlyRight(Token token) throws ScanException {
        expectNotNull(token, "}");
        if (token.type != Token.Type.CURLY_RIGHT) {
            throw new ScanException("Expecting }");
        }
    }

    public void expectNotNull(Token token, String str) {
        if (token != null) {
            return;
        }
        throw new IllegalArgumentException("All tokens consumed but was expecting \"" + str + "\"");
    }

    public Node parse() {
        List<Token> list = this.tokenList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return m10449E();
    }

    public Token peekAtCurentToken() {
        if (this.pointer < this.tokenList.size()) {
            return this.tokenList.get(this.pointer);
        }
        return null;
    }
}
