package ch.qos.logback.core.subst;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ScanException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Parser {
    int pointer = 0;
    final List<Token> tokenList;

    /* JADX INFO: renamed from: ch.qos.logback.core.subst.Parser$1 */
    public static /* synthetic */ class C43611 {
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
    private Node m16433C() throws ScanException {
        Node nodeM16434E = m16434E();
        if (isDefaultToken(peekAtCurentToken())) {
            advanceTokenPointer();
            nodeM16434E.append(makeNewLiteralNode(CoreConstants.DEFAULT_VALUE_SEPARATOR));
            nodeM16434E.append(m16434E());
        }
        return nodeM16434E;
    }

    /* JADX INFO: renamed from: E */
    private Node m16434E() throws ScanException {
        Node nodeM16435T = m16435T();
        if (nodeM16435T == null) {
            return null;
        }
        Node nodeEopt = Eopt();
        if (nodeEopt != null) {
            nodeM16435T.append(nodeEopt);
        }
        return nodeM16435T;
    }

    private Node Eopt() {
        if (peekAtCurentToken() == null) {
            return null;
        }
        return m16434E();
    }

    /* JADX INFO: renamed from: T */
    private Node m16435T() throws ScanException {
        Token tokenPeekAtCurentToken = peekAtCurentToken();
        int i10 = C43611.$SwitchMap$ch$qos$logback$core$subst$Token$Type[tokenPeekAtCurentToken.type.ordinal()];
        if (i10 == 1) {
            advanceTokenPointer();
            return makeNewLiteralNode(tokenPeekAtCurentToken.payload);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            advanceTokenPointer();
            Node nodeM16436V = m16436V();
            expectCurlyRight(peekAtCurentToken());
            advanceTokenPointer();
            return nodeM16436V;
        }
        advanceTokenPointer();
        Node nodeM16433C = m16433C();
        expectCurlyRight(peekAtCurentToken());
        advanceTokenPointer();
        Node nodeMakeNewLiteralNode = makeNewLiteralNode(CoreConstants.LEFT_ACCOLADE);
        nodeMakeNewLiteralNode.append(nodeM16433C);
        nodeMakeNewLiteralNode.append(makeNewLiteralNode(CoreConstants.RIGHT_ACCOLADE));
        return nodeMakeNewLiteralNode;
    }

    /* JADX INFO: renamed from: V */
    private Node m16436V() {
        Node node = new Node(Node.Type.VARIABLE, m16434E());
        if (isDefaultToken(peekAtCurentToken())) {
            advanceTokenPointer();
            node.defaultPart = m16434E();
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
        return m16434E();
    }

    public Token peekAtCurentToken() {
        if (this.pointer < this.tokenList.size()) {
            return this.tokenList.get(this.pointer);
        }
        return null;
    }
}
