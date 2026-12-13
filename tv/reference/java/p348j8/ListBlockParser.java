package p348j8;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.net.SyslogConstants;
import p368l8.Parsing;
import p378m8.Block;
import p378m8.BulletList;
import p378m8.ListBlock;
import p378m8.ListItem;
import p378m8.OrderedList;
import p398o8.AbstractBlockParser;
import p398o8.AbstractBlockParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockParser;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;

/* JADX INFO: renamed from: j8.p, reason: use source file name */
/* JADX INFO: compiled from: ListBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ListBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ListBlock f16494a;

    /* JADX INFO: renamed from: b */
    public boolean f16495b;

    /* JADX INFO: renamed from: c */
    public int f16496c;

    /* JADX INFO: renamed from: j8.p$a */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p398o8.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo19045a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            BlockParser blockParserMo19086a = matchedBlockParser.mo19086a();
            if (parserState2.mo19063b() >= Parsing.f18053a) {
                return BlockStart.m22895c();
            }
            b bVarM19155n = ListBlockParser.m19155n(parserState2.mo19064c(), parserState2.mo19065d(), parserState2.mo19068g() + parserState2.mo19063b(), matchedBlockParser.mo19087b() != null);
            if (bVarM19155n == null) {
                return BlockStart.m22895c();
            }
            int i9 = bVarM19155n.f16498b;
            ListItemParser listItemParser = new ListItemParser(i9 - parserState2.mo19068g());
            if ((blockParserMo19086a instanceof ListBlockParser) && ListBlockParser.m19154m((ListBlock) blockParserMo19086a.mo19043g(), bVarM19155n.f16497a)) {
                return BlockStart.m22896d(listItemParser).mo19046a(i9);
            }
            ListBlockParser listBlockParser = new ListBlockParser(bVarM19155n.f16497a);
            bVarM19155n.f16497a.m21714o(true);
            return BlockStart.m22896d(listBlockParser, listItemParser).mo19046a(i9);
        }
    }

    /* JADX INFO: renamed from: j8.p$b */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ListBlock f16497a;

        /* JADX INFO: renamed from: b */
        public final int f16498b;

        public b(ListBlock listBlock, int i9) {
            this.f16497a = listBlock;
            this.f16498b = i9;
        }
    }

    /* JADX INFO: renamed from: j8.p$c */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final ListBlock f16499a;

        /* JADX INFO: renamed from: b */
        public final int f16500b;

        public c(ListBlock listBlock, int i9) {
            this.f16499a = listBlock;
            this.f16500b = i9;
        }
    }

    public ListBlockParser(ListBlock listBlock) {
        this.f16494a = listBlock;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m19152k(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m19153l(CharSequence charSequence, int i9) {
        char cCharAt;
        return i9 >= charSequence.length() || (cCharAt = charSequence.charAt(i9)) == '\t' || cCharAt == ' ';
    }

    /* JADX INFO: renamed from: m */
    public static boolean m19154m(ListBlock listBlock, ListBlock listBlock2) {
        if ((listBlock instanceof BulletList) && (listBlock2 instanceof BulletList)) {
            return m19152k(Character.valueOf(((BulletList) listBlock).m21687p()), Character.valueOf(((BulletList) listBlock2).m21687p()));
        }
        if ((listBlock instanceof OrderedList) && (listBlock2 instanceof OrderedList)) {
            return m19152k(Character.valueOf(((OrderedList) listBlock).m21723p()), Character.valueOf(((OrderedList) listBlock2).m21723p()));
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static b m19155n(CharSequence charSequence, int i9, int i10, boolean z9) {
        boolean z10;
        c cVarM19156o = m19156o(charSequence, i9);
        if (cVarM19156o == null) {
            return null;
        }
        ListBlock listBlock = cVarM19156o.f16499a;
        int i11 = cVarM19156o.f16500b;
        int i12 = i10 + (i11 - i9);
        int length = charSequence.length();
        int iM21147a = i12;
        while (true) {
            if (i11 >= length) {
                z10 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z10 = true;
                    break;
                }
                iM21147a++;
            } else {
                iM21147a += Parsing.m21147a(iM21147a);
            }
            i11++;
        }
        if (z9 && (((listBlock instanceof OrderedList) && ((OrderedList) listBlock).m21724q() != 1) || !z10)) {
            return null;
        }
        if (!z10 || iM21147a - i12 > Parsing.f18053a) {
            iM21147a = i12 + 1;
        }
        return new b(listBlock, iM21147a);
    }

    /* JADX INFO: renamed from: o */
    public static c m19156o(CharSequence charSequence, int i9) {
        char cCharAt = charSequence.charAt(i9);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return m19157p(charSequence, i9);
        }
        int i10 = i9 + 1;
        if (!m19153l(charSequence, i10)) {
            return null;
        }
        BulletList bulletList = new BulletList();
        bulletList.m21688q(cCharAt);
        return new c(bulletList, i10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    /* JADX INFO: renamed from: p */
    public static c m19157p(CharSequence charSequence, int i9) {
        int i10;
        int length = charSequence.length();
        int i11 = 0;
        for (int i12 = i9; i12 < length; i12++) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i11 >= 1) {
                    i10 = i12 + 1;
                    if (m19153l(charSequence, i10)) {
                        String string = charSequence.subSequence(i9, i12).toString();
                        OrderedList orderedList = new OrderedList();
                        orderedList.m21726s(Integer.parseInt(string));
                        orderedList.m21725r(cCharAt);
                        return new c(orderedList, i10);
                    }
                }
                return null;
            }
            switch (cCharAt) {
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
                    i11++;
                    if (i11 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i12 < length) {
                char cCharAt2 = charSequence.charAt(i12);
                if (cCharAt2 != ')') {
                }
                if (i11 >= 1) {
                    i10 = i12 + 1;
                    if (m19153l(charSequence, i10)) {
                        String string2 = charSequence.subSequence(i9, i12).toString();
                        OrderedList orderedList2 = new OrderedList();
                        orderedList2.m21726s(Integer.parseInt(string2));
                        orderedList2.m21725r(cCharAt2);
                        return new c(orderedList2, i10);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: a */
    public boolean mo19040a() {
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: d */
    public BlockContinue mo19041d(ParserState2 parserState2) {
        if (parserState2.mo19062a()) {
            this.f16495b = true;
            this.f16496c = 0;
        } else if (this.f16495b) {
            this.f16496c++;
        }
        return BlockContinue.m22892b(parserState2.mo19067f());
    }

    @Override // p398o8.AbstractBlockParser, p398o8.BlockParser
    /* JADX INFO: renamed from: f */
    public boolean mo19042f(Block block) {
        if (!(block instanceof ListItem)) {
            return false;
        }
        if (this.f16495b && this.f16496c == 1) {
            this.f16494a.m21714o(false);
            this.f16495b = false;
        }
        return true;
    }

    @Override // p398o8.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo19043g() {
        return this.f16494a;
    }
}
