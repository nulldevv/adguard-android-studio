package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$v) */
public final class HtmlTreeBuilderState$v {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2, o0);
        return;
    }

    /** inBodyEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int inBodyEndTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o1 = ((api.org.jsoup.parser.Token$i) o0).D();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = 1;
                    o4 = "br";
                    o5 = "body";
                    i6 = 0;
                    o6 = null;
                    i7 = -1;
                    switch (i2) {
                        case 112: block = 47; continue;
                        case 3152: block = 44; continue;
                        case 3200: block = 41; continue;
                        case 3216: block = 38; continue;
                        case 3273: block = 35; continue;
                        case 3274: block = 32; continue;
                        case 3275: block = 29; continue;
                        case 3276: block = 26; continue;
                        case 3277: block = 23; continue;
                        case 3278: block = 20; continue;
                        case 3453: block = 17; continue;
                        case 3029410: block = 14; continue;
                        case 3148996: block = 11; continue;
                        case 3213227: block = 8; continue;
                        case 3536714: block = 5; continue;
                        case 1869063452: block = 2; continue;
                    }
                case 1:
                    block = 50; continue;
                case 2:
                    o2 = "sarcasm";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 50; continue;
                case 4:
                    i7 = 15;
                    block = 50; continue;
                case 5:
                    o2 = "span";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    block = 50; continue;
                case 7:
                    i7 = 14;
                    block = 50; continue;
                case 8:
                    o2 = "html";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 50; continue;
                case 10:
                    i7 = 13;
                    block = 50; continue;
                case 11:
                    o2 = "form";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    block = 50; continue;
                case 13:
                    i7 = 12;
                    block = 50; continue;
                case 14:
                    i2 = ((api.java.lang.String) o1).$equals(o5);
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    block = 50; continue;
                case 16:
                    i7 = 11;
                    block = 50; continue;
                case 17:
                    o2 = "li";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    block = 50; continue;
                case 19:
                    i7 = 10;
                    block = 50; continue;
                case 20:
                    o2 = "h6";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    block = 50; continue;
                case 22:
                    i7 = 9;
                    block = 50; continue;
                case 23:
                    o2 = "h5";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    block = 50; continue;
                case 25:
                    i7 = 8;
                    block = 50; continue;
                case 26:
                    o2 = "h4";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 28; continue; }
                case 27:
                    block = 50; continue;
                case 28:
                    i7 = 7;
                    block = 50; continue;
                case 29:
                    o2 = "h3";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 31; continue; }
                case 30:
                    block = 50; continue;
                case 31:
                    i7 = 6;
                    block = 50; continue;
                case 32:
                    o2 = "h2";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 34; continue; }
                case 33:
                    block = 50; continue;
                case 34:
                    i7 = 5;
                    block = 50; continue;
                case 35:
                    o2 = "h1";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 37; continue; }
                case 36:
                    block = 50; continue;
                case 37:
                    i7 = 4;
                    block = 50; continue;
                case 38:
                    o2 = "dt";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 40; continue; }
                case 39:
                    block = 50; continue;
                case 40:
                    i7 = 3;
                    block = 50; continue;
                case 41:
                    o2 = "dd";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 43; continue; }
                case 42:
                    block = 50; continue;
                case 43:
                    i7 = 2;
                    block = 50; continue;
                case 44:
                    i2 = ((api.java.lang.String) o1).$equals(o4);
                    if (i2 != 0) { block = 46; continue; }
                case 45:
                    block = 50; continue;
                case 46:
                    i7 = i3;
                    block = 50; continue;
                case 47:
                    o2 = "p";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 49; continue; }
                case 48:
                    block = 50; continue;
                case 49:
                    i7 = i6;
                case 50:
                    switch (i7) {
                        case 0: block = 96; continue;
                        case 1: block = 95; continue;
                        case 2: block = 90; continue;
                        case 3: block = 90; continue;
                        case 4: block = 85; continue;
                        case 5: block = 85; continue;
                        case 6: block = 85; continue;
                        case 7: block = 85; continue;
                        case 8: block = 85; continue;
                        case 9: block = 85; continue;
                        case 10: block = 80; continue;
                        case 11: block = 77; continue;
                        case 12: block = 70; continue;
                        case 13: block = 68; continue;
                        case 14: block = 67; continue;
                        case 15: block = 67; continue;
                    }
                case 51:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.s;
                    i0 = api.k9.StringUtil.d(o1, o0);
                    if (i0 == 0) { block = 53; continue; }
                case 52:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).inBodyEndTagAdoption(arg1, arg2);
                    return iA1;
                case 53:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.r;
                    i0 = api.k9.StringUtil.d(o1, o0);
                    if (i0 == 0) { block = 59; continue; }
                case 54:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o1);
                    if (iA1 != 0) { block = 56; continue; }
                case 55:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 56:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 58; continue; }
                case 57:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 58:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                    block = 101; continue;
                case 59:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.m;
                    i0 = api.k9.StringUtil.d(o1, o0);
                    if (i0 == 0) { block = 66; continue; }
                case 60:
                    arg1 = "name";
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(arg1);
                    if (iA1 != 0) { block = 101; continue; }
                case 61:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o1);
                    if (iA1 != 0) { block = 63; continue; }
                case 62:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 63:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 65; continue; }
                case 64:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 65:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l();
                    block = 101; continue;
                case 66:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).anyOtherEndTag(arg1, arg2);
                    return iA1;
                case 67:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).anyOtherEndTag(arg1, arg2);
                    return iA1;
                case 68:
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o5);
                    if (iA1 == 0) { block = 101; continue; }
                case 69:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(o0);
                    return iA1;
                case 70:
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y();
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y0(o0);
                    if (arg1 == null) { block = 76; continue; }
                case 71:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o1);
                    if (i0 != 0) { block = 73; continue; }
                case 72:
                    block = 76; continue;
                case 73:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 75; continue; }
                case 74:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 75:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s0(arg1);
                    block = 101; continue;
                case 76:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 77:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o5);
                    if (iA1 != 0) { block = 79; continue; }
                case 78:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 79:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.AfterBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 101; continue;
                case 80:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).E(o1);
                    if (iA1 != 0) { block = 82; continue; }
                case 81:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 82:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u(o1);
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 84; continue; }
                case 83:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 84:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                    block = 101; continue;
                case 85:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.i;
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).H(arg1);
                    if (i0 != 0) { block = 87; continue; }
                case 86:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 87:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u(o1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 89; continue; }
                case 88:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 89:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).m0(arg1);
                    block = 101; continue;
                case 90:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o1);
                    if (iA1 != 0) { block = 92; continue; }
                case 91:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i6;
                case 92:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u(o1);
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 94; continue; }
                case 93:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 94:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                    block = 101; continue;
                case 95:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    ((api.org.jsoup.parser.TreeBuilder) arg2).h(o4);
                    return i6;
                case 96:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).D(o1);
                    if (iA1 != 0) { block = 98; continue; }
                case 97:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    ((api.org.jsoup.parser.TreeBuilder) arg2).h(o1);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(o0);
                    return iA1;
                case 98:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u(o1);
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 100; continue; }
                case 99:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 100:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                case 101:
                    return i3;
            }
        }
    }

    /** inBodyEndTagAdoption(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int inBodyEndTagAdoption(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = 8;
                    i5 = 1;
                    if (i3 >= i4) { block = 44; continue; }
                case 2:
                    o4 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).v(o0);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).anyOtherEndTag(arg1, arg2);
                    return iA1;
                case 4:
                    i6 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).h0(o4);
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r0(o4);
                    return i5;
                case 6:
                    o6 = ((api.l9.Element) o4).v0();
                    i6 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o6);
                    if (i6 != 0) { block = 8; continue; }
                case 7:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 8:
                    o6 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    if (o6 == o4) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 10:
                    i6 = ((api.java.util.ArrayList) o1).size();
                    i7 = 0;
                    o7 = null;
                    i8 = i2;
                    i9 = i8;
                    o10 = o7;
                case 11:
                    if (i8 >= i6) { block = 19; continue; }
                case 12:
                    i11 = 64;
                    if (i8 >= i11) { block = 19; continue; }
                case 13:
                    o11 = ((api.java.util.ArrayList) o1).get(i8);
                    o11 = bridge.Runtime.cast(o11, api.l9.Element.class);
                    if (o11 != o4) { block = 15; continue; }
                case 14:
                    i9 = i8 + -1;
                    o9 = ((api.java.util.ArrayList) o1).get(i9);
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.l9.Element.class);
                    i9 = i5;
                    block = 18; continue;
                case 15:
                    if (i9 == 0) { block = 18; continue; }
                case 16:
                    i12 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).c0(o11);
                    if (i12 == 0) { block = 18; continue; }
                case 17:
                    o7 = o11;
                    block = 19; continue;
                case 18:
                    i8 = i8 + 1;
                    block = 11; continue;
                case 19:
                    if (o7 != null) { block = 21; continue; }
                case 20:
                    arg1 = ((api.l9.Element) o4).v0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r0(o4);
                    return i5;
                case 21:
                    i5 = i2;
                    o6 = o7;
                    o8 = o6;
                case 22:
                    i9 = 3;
                    if (i5 >= i9) { block = 33; continue; }
                case 23:
                    i9 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).h0(o6);
                    if (i9 == 0) { block = 25; continue; }
                case 24:
                    o6 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).k(o6);
                case 25:
                    i9 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).a0(o6);
                    if (i9 != 0) { block = 27; continue; }
                case 26:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s0(o6);
                    block = 32; continue;
                case 27:
                    if (o6 != o4) { block = 29; continue; }
                case 28:
                    block = 33; continue;
                case 29:
                    o9 = api.l9.Element.$allocate();
                    o11 = ((api.l9.Element) o6).u();
                    o12 = api.org.jsoup.parser.ParseSettings.d;
                    o11 = api.org.jsoup.parser.Tag.o(o11, o12);
                    o12 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).w();
                    ((api.l9.Element) o9).$init(o11, o12);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u0(o6, o9);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).w0(o6, o9);
                    o6 = ((api.l9.Element) o8).y0();
                    if (o6 == null) { block = 31; continue; }
                case 30:
                    ((api.l9.Node) o8).F();
                case 31:
                    ((api.l9.Element) o9).T(o8);
                    o6 = o9;
                    o8 = o6;
                case 32:
                    i5 = i5 + 1;
                    block = 22; continue;
                case 33:
                    o5 = ((api.l9.Element) o10).v0();
                    o6 = api.org.jsoup.parser.HtmlTreeBuilderState$y.t;
                    i5 = api.k9.StringUtil.d(o5, o6);
                    if (i5 == 0) { block = 37; continue; }
                case 34:
                    o5 = ((api.l9.Element) o8).y0();
                    if (o5 == null) { block = 36; continue; }
                case 35:
                    ((api.l9.Node) o8).F();
                case 36:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).S(o8);
                    block = 40; continue;
                case 37:
                    o5 = ((api.l9.Element) o8).y0();
                    if (o5 == null) { block = 39; continue; }
                case 38:
                    ((api.l9.Node) o8).F();
                case 39:
                    ((api.l9.Element) o10).T(o8);
                case 40:
                    o5 = api.l9.Element.$allocate();
                    o6 = ((api.l9.Element) o4).H0();
                    o8 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).w();
                    ((api.l9.Element) o5).$init(o6, o8);
                    o6 = ((api.l9.Element) o5).e();
                    o8 = ((api.l9.Element) o4).e();
                    ((api.l9.Attributes) o6).e(o8);
                    o6 = ((api.l9.Node) o7).j();
                    o8 = new api.l9.Node[i2];
                    o6 = ((api.java.util.List) o6).toArray(o8);
                    o6 = bridge.Runtime.cast(o6, api.l9.Node[].class);
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i9 = i2;
                case 41:
                    if (i9 >= i8) { block = 43; continue; }
                case 42:
                    o10 = ((Object[]) o6)[i9];
                    ((api.l9.Element) o5).T(o10);
                    i9 = i9 + 1;
                    block = 41; continue;
                case 43:
                    ((api.l9.Element) o7).T(o5);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r0(o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s0(o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).V(o7, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 44:
                    return i5;
            }
        }
    }

    /** inBodyStartTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int inBodyStartTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = ((api.org.jsoup.parser.Token) arg1).e();
                    o3 = ((api.org.jsoup.parser.Token$i) o2).D();
                    ((api.java.lang.String) o3).$hashCode();
                    i4 = ((api.java.lang.String) o3).$hashCode();
                    o5 = "isindex";
                    o6 = "input";
                    o7 = "svg";
                    o8 = "nobr";
                    o9 = "form";
                    o10 = "body";
                    o11 = "li";
                    o12 = "hr";
                    o13 = "option";
                    o15 = "button";
                    o14 = "a";
                    i0 = 0;
                    o0 = null;
                    i16 = -1;
                    switch (i4) {
                        case -1644953643: block = 108; continue;
                        case -1377687758: block = 105; continue;
                        case -1191214428: block = 102; continue;
                        case -1010136971: block = 99; continue;
                        case -1003243718: block = 96; continue;
                        case -906021636: block = 93; continue;
                        case -80773204: block = 90; continue;
                        case 97: block = 87; continue;
                        case 3200: block = 84; continue;
                        case 3216: block = 81; continue;
                        case 3273: block = 78; continue;
                        case 3274: block = 75; continue;
                        case 3275: block = 72; continue;
                        case 3276: block = 69; continue;
                        case 3277: block = 66; continue;
                        case 3278: block = 63; continue;
                        case 3338: block = 60; continue;
                        case 3453: block = 57; continue;
                        case 3646: block = 54; continue;
                        case 3650: block = 51; continue;
                        case 111267: block = 48; continue;
                        case 114276: block = 45; continue;
                        case 118811: block = 42; continue;
                        case 3029410: block = 39; continue;
                        case 3148996: block = 36; continue;
                        case 3213227: block = 33; continue;
                        case 3344136: block = 30; continue;
                        case 3386833: block = 27; continue;
                        case 3536714: block = 24; continue;
                        case 100313435: block = 21; continue;
                        case 100358090: block = 18; continue;
                        case 110115790: block = 15; continue;
                        case 181975684: block = 12; continue;
                        case 1973234167: block = 9; continue;
                        case 2091304424: block = 6; continue;
                        case 2115613112: block = 2; continue;
                    }
                case 1:
                    block = 111; continue;
                case 2:
                    o4 = "noembed";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    block = 111; continue;
                case 4:
                    i4 = 35;
                case 5:
                    i16 = i4;
                    block = 111; continue;
                case 6:
                    i4 = ((api.java.lang.String) o3).$equals(o5);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    block = 111; continue;
                case 8:
                    i4 = 34;
                    block = 5; continue;
                case 9:
                    o4 = "plaintext";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 111; continue;
                case 11:
                    i4 = 33;
                    block = 5; continue;
                case 12:
                    o4 = "listing";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    block = 111; continue;
                case 14:
                    i4 = 32;
                    block = 5; continue;
                case 15:
                    o4 = "table";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 17; continue; }
                case 16:
                    block = 111; continue;
                case 17:
                    i4 = 31;
                    block = 5; continue;
                case 18:
                    i4 = ((api.java.lang.String) o3).$equals(o6);
                    if (i4 != 0) { block = 20; continue; }
                case 19:
                    block = 111; continue;
                case 20:
                    i4 = 30;
                    block = 5; continue;
                case 21:
                    o4 = "image";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 23; continue; }
                case 22:
                    block = 111; continue;
                case 23:
                    i4 = 29;
                    block = 5; continue;
                case 24:
                    o4 = "span";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 26; continue; }
                case 25:
                    block = 111; continue;
                case 26:
                    i4 = 28;
                    block = 5; continue;
                case 27:
                    i4 = ((api.java.lang.String) o3).$equals(o8);
                    if (i4 != 0) { block = 29; continue; }
                case 28:
                    block = 111; continue;
                case 29:
                    i4 = 27;
                    block = 5; continue;
                case 30:
                    o4 = "math";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 32; continue; }
                case 31:
                    block = 111; continue;
                case 32:
                    i4 = 26;
                    block = 5; continue;
                case 33:
                    o4 = "html";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 35; continue; }
                case 34:
                    block = 111; continue;
                case 35:
                    i4 = 25;
                    block = 5; continue;
                case 36:
                    i4 = ((api.java.lang.String) o3).$equals(o9);
                    if (i4 != 0) { block = 38; continue; }
                case 37:
                    block = 111; continue;
                case 38:
                    i4 = 24;
                    block = 5; continue;
                case 39:
                    i4 = ((api.java.lang.String) o3).$equals(o10);
                    if (i4 != 0) { block = 41; continue; }
                case 40:
                    block = 111; continue;
                case 41:
                    i4 = 23;
                    block = 5; continue;
                case 42:
                    o4 = "xmp";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 44; continue; }
                case 43:
                    block = 111; continue;
                case 44:
                    i4 = 22;
                    block = 5; continue;
                case 45:
                    i4 = ((api.java.lang.String) o3).$equals(o7);
                    if (i4 != 0) { block = 47; continue; }
                case 46:
                    block = 111; continue;
                case 47:
                    i4 = 21;
                    block = 5; continue;
                case 48:
                    o4 = "pre";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 50; continue; }
                case 49:
                    block = 111; continue;
                case 50:
                    i4 = 20;
                    block = 5; continue;
                case 51:
                    o4 = "rt";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 53; continue; }
                case 52:
                    block = 111; continue;
                case 53:
                    i4 = 19;
                    block = 5; continue;
                case 54:
                    o4 = "rp";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 56; continue; }
                case 55:
                    block = 111; continue;
                case 56:
                    i4 = 18;
                    block = 5; continue;
                case 57:
                    i4 = ((api.java.lang.String) o3).$equals(o11);
                    if (i4 != 0) { block = 59; continue; }
                case 58:
                    block = 111; continue;
                case 59:
                    i4 = 17;
                    block = 5; continue;
                case 60:
                    i4 = ((api.java.lang.String) o3).$equals(o12);
                    if (i4 != 0) { block = 62; continue; }
                case 61:
                    block = 111; continue;
                case 62:
                    i4 = 16;
                    block = 5; continue;
                case 63:
                    o4 = "h6";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 65; continue; }
                case 64:
                    block = 111; continue;
                case 65:
                    i4 = 15;
                    block = 5; continue;
                case 66:
                    o4 = "h5";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 68; continue; }
                case 67:
                    block = 111; continue;
                case 68:
                    i4 = 14;
                    block = 5; continue;
                case 69:
                    o4 = "h4";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 71; continue; }
                case 70:
                    block = 111; continue;
                case 71:
                    i4 = 13;
                    block = 5; continue;
                case 72:
                    o4 = "h3";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 74; continue; }
                case 73:
                    block = 111; continue;
                case 74:
                    i4 = 12;
                    block = 5; continue;
                case 75:
                    o4 = "h2";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 77; continue; }
                case 76:
                    block = 111; continue;
                case 77:
                    i4 = 11;
                    block = 5; continue;
                case 78:
                    o4 = "h1";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 80; continue; }
                case 79:
                    block = 111; continue;
                case 80:
                    i4 = 10;
                    block = 5; continue;
                case 81:
                    o4 = "dt";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 83; continue; }
                case 82:
                    block = 111; continue;
                case 83:
                    i4 = 9;
                    block = 5; continue;
                case 84:
                    o4 = "dd";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 86; continue; }
                case 85:
                    block = 111; continue;
                case 86:
                    i4 = 8;
                    block = 5; continue;
                case 87:
                    i4 = ((api.java.lang.String) o3).$equals(o14);
                    if (i4 != 0) { block = 89; continue; }
                case 88:
                    block = 111; continue;
                case 89:
                    i4 = 7;
                    block = 5; continue;
                case 90:
                    o4 = "optgroup";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 92; continue; }
                case 91:
                    block = 111; continue;
                case 92:
                    i4 = 6;
                    block = 5; continue;
                case 93:
                    o4 = "select";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 95; continue; }
                case 94:
                    block = 111; continue;
                case 95:
                    i4 = 5;
                    block = 5; continue;
                case 96:
                    o4 = "textarea";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 98; continue; }
                case 97:
                    block = 111; continue;
                case 98:
                    i4 = 4;
                    block = 5; continue;
                case 99:
                    i4 = ((api.java.lang.String) o3).$equals(o13);
                    if (i4 != 0) { block = 101; continue; }
                case 100:
                    block = 111; continue;
                case 101:
                    i4 = 3;
                    block = 5; continue;
                case 102:
                    o4 = "iframe";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 104; continue; }
                case 103:
                    block = 111; continue;
                case 104:
                    i16 = 2;
                    block = 111; continue;
                case 105:
                    i4 = ((api.java.lang.String) o3).$equals(o15);
                    if (i4 != 0) { block = 107; continue; }
                case 106:
                    block = 111; continue;
                case 107:
                    i16 = 1;
                    block = 111; continue;
                case 108:
                    o4 = "frameset";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 110; continue; }
                case 109:
                    block = 111; continue;
                case 110:
                    i16 = i0;
                case 111:
                    o4 = "p";
                    switch (i16) {
                        case 0: block = 241; continue;
                        case 1: block = 238; continue;
                        case 2: block = 237; continue;
                        case 3: block = 234; continue;
                        case 4: block = 232; continue;
                        case 5: block = 224; continue;
                        case 6: block = 234; continue;
                        case 7: block = 220; continue;
                        case 8: block = 209; continue;
                        case 9: block = 209; continue;
                        case 10: block = 204; continue;
                        case 11: block = 204; continue;
                        case 12: block = 204; continue;
                        case 13: block = 204; continue;
                        case 14: block = 204; continue;
                        case 15: block = 204; continue;
                        case 16: block = 201; continue;
                        case 17: block = 190; continue;
                        case 18: block = 186; continue;
                        case 19: block = 186; continue;
                        case 20: block = 183; continue;
                        case 21: block = 182; continue;
                        case 22: block = 179; continue;
                        case 23: block = 170; continue;
                        case 24: block = 165; continue;
                        case 25: block = 161; continue;
                        case 26: block = 160; continue;
                        case 27: block = 157; continue;
                        case 28: block = 156; continue;
                        case 29: block = 153; continue;
                        case 30: block = 151; continue;
                        case 31: block = 147; continue;
                        case 32: block = 183; continue;
                        case 33: block = 144; continue;
                        case 34: block = 132; continue;
                        case 35: block = 131; continue;
                    }
                case 112:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.n;
                    i5 = api.k9.StringUtil.d(o3, o5);
                    if (i5 == 0) { block = 115; continue; }
                case 113:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).Q(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                case 114:
                    o3 = self;
                    i4 = 1;
                    block = 252; continue;
                case 115:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.h;
                    i5 = api.k9.StringUtil.d(o3, o5);
                    if (i5 == 0) { block = 119; continue; }
                case 116:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 118; continue; }
                case 117:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 118:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 114; continue;
                case 119:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.g;
                    i4 = api.k9.StringUtil.d(o3, o4);
                    if (i4 == 0) { block = 121; continue; }
                case 120:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    o2 = arg1;
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).n0(o2, o0);
                    return i0;
                case 121:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.l;
                    i4 = api.k9.StringUtil.d(o3, o4);
                    if (i4 == 0) { block = 123; continue; }
                case 122:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).p0(o0);
                    block = 114; continue;
                case 123:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.m;
                    i4 = api.k9.StringUtil.d(o3, o4);
                    if (i4 == 0) { block = 125; continue; }
                case 124:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).T();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    block = 114; continue;
                case 125:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.o;
                    i4 = api.k9.StringUtil.d(o3, o4);
                    if (i4 == 0) { block = 127; continue; }
                case 126:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).Q(o2);
                    block = 114; continue;
                case 127:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.q;
                    i3 = api.k9.StringUtil.d(o3, o4);
                    if (i3 == 0) { block = 129; continue; }
                case 128:
                    o3 = self;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    return i0;
                case 129:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                case 130:
                    i4 = i15;
                    block = 252; continue;
                case 131:
                    o3 = self;
                    i15 = 1;
                    api.org.jsoup.parser.HtmlTreeBuilderState.access$300(o2, o1);
                    block = 130; continue;
                case 132:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    o4 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y();
                    if (o4 == null) { block = 134; continue; }
                case 133:
                    return i0;
                case 134:
                    ((api.org.jsoup.parser.TreeBuilder) o1).h(o9);
                    o0 = ((api.org.jsoup.parser.Token$i) o2).j;
                    o4 = "action";
                    i0 = ((api.l9.Attributes) o0).r(o4);
                    if (i0 == 0) { block = 136; continue; }
                case 135:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y();
                    o7 = ((api.org.jsoup.parser.Token$i) o2).j;
                    o7 = ((api.l9.Attributes) o7).o(o4);
                    ((api.l9.Element) o0).Y(o4, o7);
                case 136:
                    ((api.org.jsoup.parser.TreeBuilder) o1).h(o12);
                    o0 = "label";
                    ((api.org.jsoup.parser.TreeBuilder) o1).h(o0);
                    o4 = ((api.org.jsoup.parser.Token$i) o2).j;
                    o7 = "prompt";
                    i4 = ((api.l9.Attributes) o4).r(o7);
                    if (i4 == 0) { block = 138; continue; }
                case 137:
                    o4 = ((api.org.jsoup.parser.Token$i) o2).j;
                    o4 = ((api.l9.Attributes) o4).o(o7);
                    block = 139; continue;
                case 138:
                    o4 = "This is a searchable index. Enter search keywords: ";
                case 139:
                    o7 = api.org.jsoup.parser.Token$c.$allocate();
                    ((api.org.jsoup.parser.Token$c) o7).$init();
                    o4 = ((api.org.jsoup.parser.Token$c) o7).p(o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).f(o4);
                    o4 = api.l9.Attributes.$allocate();
                    ((api.l9.Attributes) o4).$init();
                    o2 = ((api.org.jsoup.parser.Token$i) o2).j;
                    o2 = ((api.l9.Attributes) o2).iterator();
                case 140:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 143; continue; }
                case 141:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o7 = bridge.Runtime.cast(o7, api.l9.Attribute.class);
                    o8 = ((api.l9.Attribute) o7).b();
                    o10 = api.org.jsoup.parser.HtmlTreeBuilderState$y.p;
                    i8 = api.k9.StringUtil.d(o8, o10);
                    if (i8 != 0) { block = 140; continue; }
                case 142:
                    ((api.l9.Attributes) o4).C(o7);
                    block = 140; continue;
                case 143:
                    o2 = "name";
                    ((api.l9.Attributes) o4).B(o2, o5);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).i(o6, o4);
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o0);
                    ((api.org.jsoup.parser.TreeBuilder) o1).h(o12);
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o9);
                    block = 130; continue;
                case 144:
                    o3 = self;
                    i15 = 1;
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 146; continue; }
                case 145:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 146:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) o1).c;
                    o1 = api.org.jsoup.parser.TokeniserState.PLAINTEXT;
                    ((api.org.jsoup.parser.Tokeniser) o0).v(o1);
                    block = 130; continue;
                case 147:
                    o3 = self;
                    i15 = 1;
                    o5 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).x();
                    o5 = ((api.l9.Document) o5).U0();
                    o6 = api.l9.Document$b.quirks;
                    if (o5 == o6) { block = 150; continue; }
                case 148:
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i5 == 0) { block = 150; continue; }
                case 149:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 150:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).C0(o0);
                    block = 130; continue;
                case 151:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    o2 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).Q(o2);
                    o4 = "type";
                    o2 = ((api.l9.Node) o2).c(o4);
                    o4 = "hidden";
                    i2 = ((api.java.lang.String) o2).equalsIgnoreCase(o4);
                    if (i2 != 0) { block = 130; continue; }
                case 152:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    block = 130; continue;
                case 153:
                    o3 = self;
                    i15 = 1;
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).z(o7);
                    if (o0 != null) { block = 155; continue; }
                case 154:
                    o0 = "img";
                    o0 = ((api.org.jsoup.parser.Token$i) o2).B(o0);
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).f(o0);
                    return i0;
                case 155:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 156:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 157:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).F(o8);
                    if (i0 == 0) { block = 159; continue; }
                case 158:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o8);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                case 159:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).p0(o0);
                    block = 130; continue;
                case 160:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 161:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    o0 = ((api.java.util.ArrayList) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    o1 = ((api.org.jsoup.parser.Token$i) o2).y();
                    o1 = ((api.l9.Attributes) o1).iterator();
                case 162:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 130; continue; }
                case 163:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Attribute.class);
                    o4 = ((api.l9.Attribute) o2).b();
                    i4 = ((api.l9.Node) o0).p(o4);
                    if (i4 != 0) { block = 162; continue; }
                case 164:
                    o4 = ((api.l9.Element) o0).e();
                    ((api.l9.Attributes) o4).C(o2);
                    block = 162; continue;
                case 165:
                    o3 = self;
                    i15 = 1;
                    o5 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y();
                    if (o5 == null) { block = 167; continue; }
                case 166:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    return i0;
                case 167:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 169; continue; }
                case 168:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 169:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).R(o2, i15);
                    block = 130; continue;
                case 170:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    o4 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i5 = ((api.java.util.ArrayList) o4).size();
                    if (i5 == i15) { block = 178; continue; }
                case 171:
                    i5 = ((api.java.util.ArrayList) o4).size();
                    i6 = 2;
                    if (i5 <= i6) { block = 174; continue; }
                case 172:
                    o5 = ((api.java.util.ArrayList) o4).get(i15);
                    o5 = bridge.Runtime.cast(o5, api.l9.Element.class);
                    o5 = ((api.l9.Element) o5).v0();
                    i5 = ((api.java.lang.String) o5).$equals(o10);
                    if (i5 != 0) { block = 174; continue; }
                case 173:
                    block = 178; continue;
                case 174:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = ((api.java.util.ArrayList) o4).get(i15);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    o1 = ((api.org.jsoup.parser.Token$i) o2).y();
                    o1 = ((api.l9.Attributes) o1).iterator();
                case 175:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 130; continue; }
                case 176:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Attribute.class);
                    o4 = ((api.l9.Attribute) o2).b();
                    i4 = ((api.l9.Node) o0).p(o4);
                    if (i4 != 0) { block = 175; continue; }
                case 177:
                    o4 = ((api.l9.Element) o0).e();
                    ((api.l9.Attributes) o4).C(o2);
                    block = 175; continue;
                case 178:
                    return i0;
                case 179:
                    o3 = self;
                    i15 = 1;
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i5 == 0) { block = 181; continue; }
                case 180:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 181:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    api.org.jsoup.parser.HtmlTreeBuilderState.access$300(o2, o1);
                    block = 130; continue;
                case 182:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 183:
                    o3 = self;
                    i15 = 1;
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i5 == 0) { block = 185; continue; }
                case 184:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 185:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    o2 = ((api.org.jsoup.parser.TreeBuilder) o1).b;
                    o4 = "\n";
                    ((api.org.jsoup.parser.CharacterReader) o2).w(o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    block = 130; continue;
                case 186:
                    o3 = self;
                    i15 = 1;
                    o0 = "ruby";
                    i4 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).F(o0);
                    if (i4 == 0) { block = 130; continue; }
                case 187:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    o4 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o4 = ((api.l9.Element) o4).v0();
                    i4 = ((api.java.lang.String) o4).$equals(o0);
                    if (i4 != 0) { block = 189; continue; }
                case 188:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).k0(o0);
                case 189:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 190:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i5 = ((api.java.util.ArrayList) o0).size();
                    i5 = i5 - i15;
                case 191:
                    if (i5 <= 0) { block = 198; continue; }
                case 192:
                    o6 = ((api.java.util.ArrayList) o0).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.l9.Element.class);
                    o7 = ((api.l9.Element) o6).v0();
                    i7 = ((api.java.lang.String) o7).$equals(o11);
                    if (i7 == 0) { block = 194; continue; }
                case 193:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o11);
                    block = 198; continue;
                case 194:
                    i7 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).c0(o6);
                    if (i7 == 0) { block = 197; continue; }
                case 195:
                    o6 = ((api.l9.Element) o6).v0();
                    o7 = api.org.jsoup.parser.HtmlTreeBuilderState$y.j;
                    i6 = api.k9.StringUtil.d(o6, o7);
                    if (i6 != 0) { block = 197; continue; }
                case 196:
                    block = 198; continue;
                case 197:
                    i5 = i5 + -1;
                    block = 191; continue;
                case 198:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 200; continue; }
                case 199:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 200:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 201:
                    o3 = self;
                    i15 = 1;
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i5 == 0) { block = 203; continue; }
                case 202:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 203:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).Q(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    block = 130; continue;
                case 204:
                    o3 = self;
                    i15 = 1;
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 206; continue; }
                case 205:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 206:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState$y.i;
                    i0 = api.k9.StringUtil.d(o0, o4);
                    if (i0 == 0) { block = 208; continue; }
                case 207:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                case 208:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 209:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i5 = ((api.java.util.ArrayList) o0).size();
                    i5 = i5 - i15;
                case 210:
                    if (i5 <= 0) { block = 217; continue; }
                case 211:
                    o6 = ((api.java.util.ArrayList) o0).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.l9.Element.class);
                    o7 = ((api.l9.Element) o6).v0();
                    o8 = api.org.jsoup.parser.HtmlTreeBuilderState$y.k;
                    i7 = api.k9.StringUtil.d(o7, o8);
                    if (i7 == 0) { block = 213; continue; }
                case 212:
                    o0 = ((api.l9.Element) o6).v0();
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o0);
                    block = 217; continue;
                case 213:
                    i7 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).c0(o6);
                    if (i7 == 0) { block = 216; continue; }
                case 214:
                    o6 = ((api.l9.Element) o6).v0();
                    o7 = api.org.jsoup.parser.HtmlTreeBuilderState$y.j;
                    i6 = api.k9.StringUtil.d(o6, o7);
                    if (i6 != 0) { block = 216; continue; }
                case 215:
                    block = 217; continue;
                case 216:
                    i5 = i5 + -1;
                    block = 210; continue;
                case 217:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o4);
                    if (i0 == 0) { block = 219; continue; }
                case 218:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o4);
                case 219:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 220:
                    o3 = self;
                    i15 = 1;
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).v(o14);
                    if (o0 == null) { block = 223; continue; }
                case 221:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o14);
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).z(o14);
                    if (o0 == null) { block = 223; continue; }
                case 222:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r0(o0);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).s0(o0);
                case 223:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).p0(o0);
                    block = 130; continue;
                case 224:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).B0();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    i2 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i2 != 0) { block = 231; continue; }
                case 225:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.InCaption;
                    i2 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i2 != 0) { block = 231; continue; }
                case 226:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.InTableBody;
                    i2 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i2 != 0) { block = 231; continue; }
                case 227:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.InRow;
                    i2 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i2 != 0) { block = 231; continue; }
                case 228:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.InCell;
                    i0 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i0 == 0) { block = 230; continue; }
                case 229:
                    block = 231; continue;
                case 230:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InSelect;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).C0(o0);
                    block = 130; continue;
                case 231:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InSelectInTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).C0(o0);
                    block = 130; continue;
                case 232:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    i2 = ((api.org.jsoup.parser.Token$i) o2).z();
                    if (i2 != 0) { block = 130; continue; }
                case 233:
                    o2 = ((api.org.jsoup.parser.TreeBuilder) o1).c;
                    o4 = api.org.jsoup.parser.TokeniserState.Rcdata;
                    ((api.org.jsoup.parser.Tokeniser) o2).v(o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).e0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.Text;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).C0(o0);
                    block = 130; continue;
                case 234:
                    o3 = self;
                    i15 = 1;
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) o0).$equals(o13);
                    if (i0 == 0) { block = 236; continue; }
                case 235:
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o13);
                case 236:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    block = 130; continue;
                case 237:
                    o3 = self;
                    i15 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    api.org.jsoup.parser.HtmlTreeBuilderState.access$300(o2, o1);
                    block = 130; continue;
                case 238:
                    o3 = self;
                    i4 = 1;
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) o1).D(o15);
                    if (i5 == 0) { block = 240; continue; }
                case 239:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    ((api.org.jsoup.parser.TreeBuilder) o1).g(o15);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).f(o2);
                    block = 252; continue;
                case 240:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).r(i0);
                    block = 252; continue;
                case 241:
                    o3 = self;
                    i4 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).q(o3);
                    o5 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i6 = ((api.java.util.ArrayList) o5).size();
                    if (i6 == i4) { block = 253; continue; }
                case 242:
                    i6 = ((api.java.util.ArrayList) o5).size();
                    i7 = 2;
                    if (i6 <= i7) { block = 245; continue; }
                case 243:
                    o6 = ((api.java.util.ArrayList) o5).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.l9.Element.class);
                    o6 = ((api.l9.Element) o6).v0();
                    i6 = ((api.java.lang.String) o6).$equals(o10);
                    if (i6 != 0) { block = 245; continue; }
                case 244:
                    block = 253; continue;
                case 245:
                    i6 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s();
                    if (i6 != 0) { block = 247; continue; }
                case 246:
                    return i0;
                case 247:
                    o0 = ((api.java.util.ArrayList) o5).get(i4);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    o6 = ((api.l9.Element) o0).y0();
                    if (o6 == null) { block = 249; continue; }
                case 248:
                    ((api.l9.Node) o0).F();
                case 249:
                    i0 = ((api.java.util.ArrayList) o5).size();
                    if (i0 <= i4) { block = 251; continue; }
                case 250:
                    i0 = ((api.java.util.ArrayList) o5).size();
                    i0 = i0 - i4;
                    ((api.java.util.ArrayList) o5).remove(i0);
                    block = 249; continue;
                case 251:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).M(o2);
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InFrameset;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) o1).C0(o0);
                case 252:
                    return i4;
                case 253:
                    return i0;
            }
        }
    }

    /** anyOtherEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int anyOtherEndTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).d();
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).c;
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C();
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                case 1:
                    if (i1 < 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.ArrayList) o0).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.l9.Element.class);
                    o4 = ((api.l9.Element) o3).v0();
                    i4 = ((api.java.lang.String) o4).$equals(arg1);
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).u(arg1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(arg1);
                    block = 9; continue;
                case 6:
                    i3 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).c0(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 8:
                    i1 = i1 + -1;
                    block = 1; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$p.a;
                    o1 = ((api.org.jsoup.parser.Token) arg1).a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 15; continue; }
                case 1:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 14; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 13; continue; }
                case 3:
                    i2 = 4;
                    if (i0 == i2) { block = 12; continue; }
                case 4:
                    i2 = 5;
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    o0 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.access$400();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 8:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    block = 16; continue;
                case 11:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r(i3);
                    block = 16; continue;
                case 12:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).inBodyEndTag(arg1, arg2);
                    return iA1;
                case 13:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$v) self).inBodyStartTag(arg1, arg2);
                    return iA1;
                case 14:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 15:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                case 16:
                    return i1;
            }
        }
    }
}
