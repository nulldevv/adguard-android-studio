package p285b9;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.net.SyslogConstants;
import p314d9.Parsing;
import p325e9.Block;
import p325e9.BulletList;
import p325e9.ListBlock;
import p325e9.ListItem;
import p325e9.OrderedList;
import p347g9.AbstractBlockParser;
import p347g9.AbstractBlockParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockParser;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;

/* JADX INFO: renamed from: b9.p, reason: use source file name */
/* JADX INFO: compiled from: ListBlockParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class ListBlockParser extends AbstractBlockParser {

    /* JADX INFO: renamed from: a */
    public final ListBlock f14529a;

    /* JADX INFO: renamed from: b */
    public boolean f14530b;

    /* JADX INFO: renamed from: c */
    public int f14531c;

    /* JADX INFO: renamed from: b9.p$a */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class a extends AbstractBlockParserFactory {
        @Override // p347g9.BlockParserFactory
        /* JADX INFO: renamed from: a */
        public BlockStart mo15888a(ParserState2 parserState2, MatchedBlockParser matchedBlockParser) {
            BlockParser blockParserMo15929a = matchedBlockParser.mo15929a();
            if (parserState2.mo15906b() >= Parsing.f27264a) {
                return BlockStart.m29351c();
            }
            b bVarM15998n = ListBlockParser.m15998n(parserState2.mo15907c(), parserState2.mo15908d(), parserState2.mo15911g() + parserState2.mo15906b(), matchedBlockParser.mo15930b() != null);
            if (bVarM15998n == null) {
                return BlockStart.m29351c();
            }
            int i10 = bVarM15998n.f14533b;
            ListItemParser listItemParser = new ListItemParser(i10 - parserState2.mo15911g());
            if ((blockParserMo15929a instanceof ListBlockParser) && ListBlockParser.m15997m((ListBlock) blockParserMo15929a.mo15886g(), bVarM15998n.f14532a)) {
                return BlockStart.m29352d(listItemParser).mo15889a(i10);
            }
            ListBlockParser listBlockParser = new ListBlockParser(bVarM15998n.f14532a);
            bVarM15998n.f14532a.m27770o(true);
            return BlockStart.m29352d(listBlockParser, listItemParser).mo15889a(i10);
        }
    }

    /* JADX INFO: renamed from: b9.p$b */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ListBlock f14532a;

        /* JADX INFO: renamed from: b */
        public final int f14533b;

        public b(ListBlock listBlock, int i10) {
            this.f14532a = listBlock;
            this.f14533b = i10;
        }
    }

    /* JADX INFO: renamed from: b9.p$c */
    /* JADX INFO: compiled from: ListBlockParser.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final ListBlock f14534a;

        /* JADX INFO: renamed from: b */
        public final int f14535b;

        public c(ListBlock listBlock, int i10) {
            this.f14534a = listBlock;
            this.f14535b = i10;
        }
    }

    public ListBlockParser(ListBlock listBlock) {
        this.f14529a = listBlock;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m15995k(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m15996l(CharSequence charSequence, int i10) {
        char cCharAt;
        return i10 >= charSequence.length() || (cCharAt = charSequence.charAt(i10)) == '\t' || cCharAt == ' ';
    }

    /* JADX INFO: renamed from: m */
    public static boolean m15997m(ListBlock listBlock, ListBlock listBlock2) {
        if ((listBlock instanceof BulletList) && (listBlock2 instanceof BulletList)) {
            return m15995k(Character.valueOf(((BulletList) listBlock).m27743p()), Character.valueOf(((BulletList) listBlock2).m27743p()));
        }
        if ((listBlock instanceof OrderedList) && (listBlock2 instanceof OrderedList)) {
            return m15995k(Character.valueOf(((OrderedList) listBlock).m27779p()), Character.valueOf(((OrderedList) listBlock2).m27779p()));
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static b m15998n(CharSequence charSequence, int i10, int i11, boolean z9) {
        boolean z10;
        c cVarM15999o = m15999o(charSequence, i10);
        if (cVarM15999o == null) {
            return null;
        }
        ListBlock listBlock = cVarM15999o.f14534a;
        int i12 = cVarM15999o.f14535b;
        int i13 = i11 + (i12 - i10);
        int length = charSequence.length();
        int iM27534a = i13;
        while (true) {
            if (i12 >= length) {
                z10 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z10 = true;
                    break;
                }
                iM27534a++;
            } else {
                iM27534a += Parsing.m27534a(iM27534a);
            }
            i12++;
        }
        if (z9 && (((listBlock instanceof OrderedList) && ((OrderedList) listBlock).m27780q() != 1) || !z10)) {
            return null;
        }
        if (!z10 || iM27534a - i13 > Parsing.f27264a) {
            iM27534a = i13 + 1;
        }
        return new b(listBlock, iM27534a);
    }

    /* JADX INFO: renamed from: o */
    public static c m15999o(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return m16000p(charSequence, i10);
        }
        int i11 = i10 + 1;
        if (!m15996l(charSequence, i11)) {
            return null;
        }
        BulletList bulletList = new BulletList();
        bulletList.m27744q(cCharAt);
        return new c(bulletList, i11);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    /* JADX INFO: renamed from: p */
    public static c m16000p(CharSequence charSequence, int i10) {
        int i11;
        int length = charSequence.length();
        int i12 = 0;
        for (int i13 = i10; i13 < length; i13++) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i12 >= 1) {
                    i11 = i13 + 1;
                    if (m15996l(charSequence, i11)) {
                        String string = charSequence.subSequence(i10, i13).toString();
                        OrderedList orderedList = new OrderedList();
                        orderedList.m27782s(Integer.parseInt(string));
                        orderedList.m27781r(cCharAt);
                        return new c(orderedList, i11);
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
                    i12++;
                    if (i12 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i13 < length) {
                char cCharAt2 = charSequence.charAt(i13);
                if (cCharAt2 != ')') {
                }
                if (i12 >= 1) {
                    i11 = i13 + 1;
                    if (m15996l(charSequence, i11)) {
                        String string2 = charSequence.subSequence(i10, i13).toString();
                        OrderedList orderedList2 = new OrderedList();
                        orderedList2.m27782s(Integer.parseInt(string2));
                        orderedList2.m27781r(cCharAt2);
                        return new c(orderedList2, i11);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: b */
    public boolean mo15883b(Block block) {
        if (!(block instanceof ListItem)) {
            return false;
        }
        if (this.f14530b && this.f14531c == 1) {
            this.f14529a.m27770o(false);
            this.f14530b = false;
        }
        return true;
    }

    @Override // p347g9.AbstractBlockParser, p347g9.BlockParser
    /* JADX INFO: renamed from: c */
    public boolean mo15884c() {
        return true;
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: e */
    public BlockContinue mo15885e(ParserState2 parserState2) {
        if (parserState2.mo15905a()) {
            this.f14530b = true;
            this.f14531c = 0;
        } else if (this.f14530b) {
            this.f14531c++;
        }
        return BlockContinue.m29348b(parserState2.mo15910f());
    }

    @Override // p347g9.BlockParser
    /* JADX INFO: renamed from: g */
    public Block mo15886g() {
        return this.f14529a;
    }
}
