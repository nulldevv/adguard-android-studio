package org.jsoup.parser;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: org.jsoup.parser.l, reason: use source file name */
/* JADX INFO: compiled from: TokeniserState.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TokeniserState {
    private static final /* synthetic */ TokeniserState[] $VALUES;
    public static final TokeniserState AfterAttributeName;
    public static final TokeniserState AfterAttributeValue_quoted;
    public static final TokeniserState AfterDoctypeName;
    public static final TokeniserState AfterDoctypePublicIdentifier;
    public static final TokeniserState AfterDoctypePublicKeyword;
    public static final TokeniserState AfterDoctypeSystemIdentifier;
    public static final TokeniserState AfterDoctypeSystemKeyword;
    public static final TokeniserState AttributeName;
    public static final TokeniserState AttributeValue_doubleQuoted;
    public static final TokeniserState AttributeValue_singleQuoted;
    public static final TokeniserState AttributeValue_unquoted;
    public static final TokeniserState BeforeAttributeName;
    public static final TokeniserState BeforeAttributeValue;
    public static final TokeniserState BeforeDoctypeName;
    public static final TokeniserState BeforeDoctypePublicIdentifier;
    public static final TokeniserState BeforeDoctypeSystemIdentifier;
    public static final TokeniserState BetweenDoctypePublicAndSystemIdentifiers;
    public static final TokeniserState BogusComment;
    public static final TokeniserState BogusDoctype;
    public static final TokeniserState CdataSection;
    public static final TokeniserState CharacterReferenceInData;
    public static final TokeniserState CharacterReferenceInRcdata;
    public static final TokeniserState Comment;
    public static final TokeniserState CommentEnd;
    public static final TokeniserState CommentEndBang;
    public static final TokeniserState CommentEndDash;
    public static final TokeniserState CommentStart;
    public static final TokeniserState CommentStartDash;
    public static final TokeniserState Data;
    public static final TokeniserState Doctype;
    public static final TokeniserState DoctypeName;
    public static final TokeniserState DoctypePublicIdentifier_doubleQuoted;
    public static final TokeniserState DoctypePublicIdentifier_singleQuoted;
    public static final TokeniserState DoctypeSystemIdentifier_doubleQuoted;
    public static final TokeniserState DoctypeSystemIdentifier_singleQuoted;
    public static final TokeniserState EndTagOpen;
    public static final TokeniserState MarkupDeclarationOpen;
    public static final TokeniserState PLAINTEXT;
    public static final TokeniserState RCDATAEndTagName;
    public static final TokeniserState RCDATAEndTagOpen;
    public static final TokeniserState Rawtext;
    public static final TokeniserState RawtextEndTagName;
    public static final TokeniserState RawtextEndTagOpen;
    public static final TokeniserState RawtextLessthanSign;
    public static final TokeniserState Rcdata;
    public static final TokeniserState RcdataLessthanSign;
    public static final TokeniserState ScriptData;
    public static final TokeniserState ScriptDataDoubleEscapeEnd;
    public static final TokeniserState ScriptDataDoubleEscapeStart;
    public static final TokeniserState ScriptDataDoubleEscaped;
    public static final TokeniserState ScriptDataDoubleEscapedDash;
    public static final TokeniserState ScriptDataDoubleEscapedDashDash;
    public static final TokeniserState ScriptDataDoubleEscapedLessthanSign;
    public static final TokeniserState ScriptDataEndTagName;
    public static final TokeniserState ScriptDataEndTagOpen;
    public static final TokeniserState ScriptDataEscapeStart;
    public static final TokeniserState ScriptDataEscapeStartDash;
    public static final TokeniserState ScriptDataEscaped;
    public static final TokeniserState ScriptDataEscapedDash;
    public static final TokeniserState ScriptDataEscapedDashDash;
    public static final TokeniserState ScriptDataEscapedEndTagName;
    public static final TokeniserState ScriptDataEscapedEndTagOpen;
    public static final TokeniserState ScriptDataEscapedLessthanSign;
    public static final TokeniserState ScriptDataLessthanSign;
    public static final TokeniserState SelfClosingStartTag;
    public static final TokeniserState TagName;
    public static final TokeniserState TagOpen;
    static final char[] attributeDoubleValueCharsSorted;
    static final char[] attributeNameCharsSorted;
    static final char[] attributeSingleValueCharsSorted;
    static final char[] attributeValueUnquoted;
    private static final char eof = 65535;
    static final char nullChar = 0;
    private static final char replacementChar = 65533;
    private static final String replacementStr;

    /* JADX INFO: renamed from: org.jsoup.parser.l$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TokeniserState.java */
    public final enum C12044k extends TokeniserState {
        public C12044k(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.jsoup.parser.TokeniserState
        public void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM36898s = characterReader.m36898s();
            if (cM36898s == 0) {
                tokeniser.m37090s(this);
                tokeniser.m37081j(characterReader.m36884e());
            } else {
                if (cM36898s == '&') {
                    tokeniser.m37072a(TokeniserState.CharacterReferenceInData);
                    return;
                }
                if (cM36898s == '<') {
                    tokeniser.m37072a(TokeniserState.TagOpen);
                } else if (cM36898s != 65535) {
                    tokeniser.m37082k(characterReader.m36885f());
                } else {
                    tokeniser.m37083l(new Token2.f());
                }
            }
        }
    }

    static {
        C12044k c12044k = new C12044k("Data", 0);
        Data = c12044k;
        TokeniserState tokeniserState = new TokeniserState("CharacterReferenceInData", 1) { // from class: org.jsoup.parser.l.v
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readCharRef(tokeniser, TokeniserState.Data);
            }
        };
        CharacterReferenceInData = tokeniserState;
        TokeniserState tokeniserState2 = new TokeniserState("Rcdata", 2) { // from class: org.jsoup.parser.l.G
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36898s = characterReader.m36898s();
                if (cM36898s == 0) {
                    tokeniser.m37090s(this);
                    characterReader.m36881a();
                    tokeniser.m37081j(TokeniserState.replacementChar);
                } else {
                    if (cM36898s == '&') {
                        tokeniser.m37072a(TokeniserState.CharacterReferenceInRcdata);
                        return;
                    }
                    if (cM36898s == '<') {
                        tokeniser.m37072a(TokeniserState.RcdataLessthanSign);
                    } else if (cM36898s != 65535) {
                        tokeniser.m37082k(characterReader.m36885f());
                    } else {
                        tokeniser.m37083l(new Token2.f());
                    }
                }
            }
        };
        Rcdata = tokeniserState2;
        TokeniserState tokeniserState3 = new TokeniserState("CharacterReferenceInRcdata", 3) { // from class: org.jsoup.parser.l.R
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readCharRef(tokeniser, TokeniserState.Rcdata);
            }
        };
        CharacterReferenceInRcdata = tokeniserState3;
        TokeniserState tokeniserState4 = new TokeniserState("Rawtext", 4) { // from class: org.jsoup.parser.l.c0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.RawtextLessthanSign);
            }
        };
        Rawtext = tokeniserState4;
        TokeniserState tokeniserState5 = new TokeniserState("ScriptData", 5) { // from class: org.jsoup.parser.l.l0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.ScriptDataLessthanSign);
            }
        };
        ScriptData = tokeniserState5;
        TokeniserState tokeniserState6 = new TokeniserState("PLAINTEXT", 6) { // from class: org.jsoup.parser.l.m0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36898s = characterReader.m36898s();
                if (cM36898s == 0) {
                    tokeniser.m37090s(this);
                    characterReader.m36881a();
                    tokeniser.m37081j(TokeniserState.replacementChar);
                } else if (cM36898s != 65535) {
                    tokeniser.m37082k(characterReader.m36892m(TokeniserState.nullChar));
                } else {
                    tokeniser.m37083l(new Token2.f());
                }
            }
        };
        PLAINTEXT = tokeniserState6;
        TokeniserState tokeniserState7 = new TokeniserState("TagOpen", 7) { // from class: org.jsoup.parser.l.n0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36898s = characterReader.m36898s();
                if (cM36898s == '!') {
                    tokeniser.m37072a(TokeniserState.MarkupDeclarationOpen);
                    return;
                }
                if (cM36898s == '/') {
                    tokeniser.m37072a(TokeniserState.EndTagOpen);
                    return;
                }
                if (cM36898s == '?') {
                    tokeniser.m37076e();
                    tokeniser.m37072a(TokeniserState.BogusComment);
                } else if (characterReader.m36874E()) {
                    tokeniser.m37079h(true);
                    tokeniser.m37093v(TokeniserState.TagName);
                } else {
                    tokeniser.m37090s(this);
                    tokeniser.m37081j('<');
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        TagOpen = tokeniserState7;
        TokeniserState tokeniserState8 = new TokeniserState("EndTagOpen", 8) { // from class: org.jsoup.parser.l.o0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36899t()) {
                    tokeniser.m37088q(this);
                    tokeniser.m37082k("</");
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (characterReader.m36874E()) {
                    tokeniser.m37079h(false);
                    tokeniser.m37093v(TokeniserState.TagName);
                } else if (characterReader.m36904y('>')) {
                    tokeniser.m37090s(this);
                    tokeniser.m37072a(TokeniserState.Data);
                } else {
                    tokeniser.m37090s(this);
                    tokeniser.m37076e();
                    tokeniser.m37072a(TokeniserState.BogusComment);
                }
            }
        };
        EndTagOpen = tokeniserState8;
        TokeniserState tokeniserState9 = new TokeniserState("TagName", 9) { // from class: org.jsoup.parser.l.a
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                tokeniser.f39003i.m37048v(characterReader.m36891l());
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.f39003i.m37048v(TokeniserState.replacementStr);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e == '/') {
                        tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (cM36884e == '<') {
                        characterReader.m36879K();
                        tokeniser.m37090s(this);
                    } else if (cM36884e != '>') {
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        } else if (cM36884e != '\t' && cM36884e != '\n' && cM36884e != '\f' && cM36884e != '\r') {
                            tokeniser.f39003i.m37047u(cM36884e);
                            return;
                        }
                    }
                    tokeniser.m37087p();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                tokeniser.m37093v(TokeniserState.BeforeAttributeName);
            }
        };
        TagName = tokeniserState9;
        TokeniserState tokeniserState10 = new TokeniserState("RcdataLessthanSign", 10) { // from class: org.jsoup.parser.l.b
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36904y(JsonPointer.SEPARATOR)) {
                    tokeniser.m37080i();
                    tokeniser.m37072a(TokeniserState.RCDATAEndTagOpen);
                    return;
                }
                if (characterReader.m36874E() && tokeniser.m37073b() != null) {
                    if (!characterReader.m36897r("</" + tokeniser.m37073b())) {
                        tokeniser.f39003i = tokeniser.m37079h(false).m37038B(tokeniser.m37073b());
                        tokeniser.m37087p();
                        characterReader.m36879K();
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                }
                tokeniser.m37082k("<");
                tokeniser.m37093v(TokeniserState.Rcdata);
            }
        };
        RcdataLessthanSign = tokeniserState10;
        TokeniserState tokeniserState11 = new TokeniserState("RCDATAEndTagOpen", 11) { // from class: org.jsoup.parser.l.c
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36874E()) {
                    tokeniser.m37082k("</");
                    tokeniser.m37093v(TokeniserState.Rcdata);
                } else {
                    tokeniser.m37079h(false);
                    tokeniser.f39003i.m37047u(characterReader.m36898s());
                    tokeniser.f39002h.append(characterReader.m36898s());
                    tokeniser.m37072a(TokeniserState.RCDATAEndTagName);
                }
            }
        };
        RCDATAEndTagOpen = tokeniserState11;
        TokeniserState tokeniserState12 = new TokeniserState("RCDATAEndTagName", 12) { // from class: org.jsoup.parser.l.d
            {
                C12044k c12044k2 = null;
            }

            private void anythingElse(Tokeniser tokeniser, CharacterReader characterReader) {
                tokeniser.m37082k("</" + tokeniser.f39002h.toString());
                characterReader.m36879K();
                tokeniser.m37093v(TokeniserState.Rcdata);
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36874E()) {
                    String strM36888i = characterReader.m36888i();
                    tokeniser.f39003i.m37048v(strM36888i);
                    tokeniser.f39002h.append(strM36888i);
                    return;
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    if (tokeniser.m37091t()) {
                        tokeniser.m37093v(TokeniserState.BeforeAttributeName);
                        return;
                    } else {
                        anythingElse(tokeniser, characterReader);
                        return;
                    }
                }
                if (cM36884e == '/') {
                    if (tokeniser.m37091t()) {
                        tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                        return;
                    } else {
                        anythingElse(tokeniser, characterReader);
                        return;
                    }
                }
                if (cM36884e != '>') {
                    anythingElse(tokeniser, characterReader);
                } else if (!tokeniser.m37091t()) {
                    anythingElse(tokeniser, characterReader);
                } else {
                    tokeniser.m37087p();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        RCDATAEndTagName = tokeniserState12;
        TokeniserState tokeniserState13 = new TokeniserState("RawtextLessthanSign", 13) { // from class: org.jsoup.parser.l.e
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36904y(JsonPointer.SEPARATOR)) {
                    tokeniser.m37080i();
                    tokeniser.m37072a(TokeniserState.RawtextEndTagOpen);
                } else {
                    tokeniser.m37081j('<');
                    tokeniser.m37093v(TokeniserState.Rawtext);
                }
            }
        };
        RawtextLessthanSign = tokeniserState13;
        TokeniserState tokeniserState14 = new TokeniserState("RawtextEndTagOpen", 14) { // from class: org.jsoup.parser.l.f
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
            }
        };
        RawtextEndTagOpen = tokeniserState14;
        TokeniserState tokeniserState15 = new TokeniserState("RawtextEndTagName", 15) { // from class: org.jsoup.parser.l.g
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.Rawtext);
            }
        };
        RawtextEndTagName = tokeniserState15;
        TokeniserState tokeniserState16 = new TokeniserState("ScriptDataLessthanSign", 16) { // from class: org.jsoup.parser.l.h
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '!') {
                    tokeniser.m37082k("<!");
                    tokeniser.m37093v(TokeniserState.ScriptDataEscapeStart);
                    return;
                }
                if (cM36884e == '/') {
                    tokeniser.m37080i();
                    tokeniser.m37093v(TokeniserState.ScriptDataEndTagOpen);
                } else if (cM36884e != 65535) {
                    tokeniser.m37082k("<");
                    characterReader.m36879K();
                    tokeniser.m37093v(TokeniserState.ScriptData);
                } else {
                    tokeniser.m37082k("<");
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        ScriptDataLessthanSign = tokeniserState16;
        TokeniserState tokeniserState17 = new TokeniserState("ScriptDataEndTagOpen", 17) { // from class: org.jsoup.parser.l.i
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
            }
        };
        ScriptDataEndTagOpen = tokeniserState17;
        TokeniserState tokeniserState18 = new TokeniserState("ScriptDataEndTagName", 18) { // from class: org.jsoup.parser.l.j
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptData);
            }
        };
        ScriptDataEndTagName = tokeniserState18;
        TokeniserState tokeniserState19 = new TokeniserState("ScriptDataEscapeStart", 19) { // from class: org.jsoup.parser.l.l
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36904y(CoreConstants.DASH_CHAR)) {
                    tokeniser.m37093v(TokeniserState.ScriptData);
                } else {
                    tokeniser.m37081j(CoreConstants.DASH_CHAR);
                    tokeniser.m37072a(TokeniserState.ScriptDataEscapeStartDash);
                }
            }
        };
        ScriptDataEscapeStart = tokeniserState19;
        TokeniserState tokeniserState20 = new TokeniserState("ScriptDataEscapeStartDash", 20) { // from class: org.jsoup.parser.l.m
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36904y(CoreConstants.DASH_CHAR)) {
                    tokeniser.m37093v(TokeniserState.ScriptData);
                } else {
                    tokeniser.m37081j(CoreConstants.DASH_CHAR);
                    tokeniser.m37072a(TokeniserState.ScriptDataEscapedDashDash);
                }
            }
        };
        ScriptDataEscapeStartDash = tokeniserState20;
        TokeniserState tokeniserState21 = new TokeniserState("ScriptDataEscaped", 21) { // from class: org.jsoup.parser.l.n
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36899t()) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                char cM36898s = characterReader.m36898s();
                if (cM36898s == 0) {
                    tokeniser.m37090s(this);
                    characterReader.m36881a();
                    tokeniser.m37081j(TokeniserState.replacementChar);
                } else if (cM36898s == '-') {
                    tokeniser.m37081j(CoreConstants.DASH_CHAR);
                    tokeniser.m37072a(TokeniserState.ScriptDataEscapedDash);
                } else if (cM36898s != '<') {
                    tokeniser.m37082k(characterReader.m36894o(CoreConstants.DASH_CHAR, '<', TokeniserState.nullChar));
                } else {
                    tokeniser.m37072a(TokeniserState.ScriptDataEscapedLessthanSign);
                }
            }
        };
        ScriptDataEscaped = tokeniserState21;
        TokeniserState tokeniserState22 = new TokeniserState("ScriptDataEscapedDash", 22) { // from class: org.jsoup.parser.l.o
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36899t()) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.m37081j(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                } else if (cM36884e == '-') {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataEscapedDashDash);
                } else if (cM36884e == '<') {
                    tokeniser.m37093v(TokeniserState.ScriptDataEscapedLessthanSign);
                } else {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                }
            }
        };
        ScriptDataEscapedDash = tokeniserState22;
        TokeniserState tokeniserState23 = new TokeniserState("ScriptDataEscapedDashDash", 23) { // from class: org.jsoup.parser.l.p
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36899t()) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.m37081j(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                } else {
                    if (cM36884e == '-') {
                        tokeniser.m37081j(cM36884e);
                        return;
                    }
                    if (cM36884e == '<') {
                        tokeniser.m37093v(TokeniserState.ScriptDataEscapedLessthanSign);
                    } else if (cM36884e != '>') {
                        tokeniser.m37081j(cM36884e);
                        tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                    } else {
                        tokeniser.m37081j(cM36884e);
                        tokeniser.m37093v(TokeniserState.ScriptData);
                    }
                }
            }
        };
        ScriptDataEscapedDashDash = tokeniserState23;
        TokeniserState tokeniserState24 = new TokeniserState("ScriptDataEscapedLessthanSign", 24) { // from class: org.jsoup.parser.l.q
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36874E()) {
                    if (characterReader.m36904y(JsonPointer.SEPARATOR)) {
                        tokeniser.m37080i();
                        tokeniser.m37072a(TokeniserState.ScriptDataEscapedEndTagOpen);
                        return;
                    } else {
                        tokeniser.m37081j('<');
                        tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                        return;
                    }
                }
                tokeniser.m37080i();
                tokeniser.f39002h.append(characterReader.m36898s());
                tokeniser.m37082k("<" + characterReader.m36898s());
                tokeniser.m37072a(TokeniserState.ScriptDataDoubleEscapeStart);
            }
        };
        ScriptDataEscapedLessthanSign = tokeniserState24;
        TokeniserState tokeniserState25 = new TokeniserState("ScriptDataEscapedEndTagOpen", 25) { // from class: org.jsoup.parser.l.r
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36874E()) {
                    tokeniser.m37082k("</");
                    tokeniser.m37093v(TokeniserState.ScriptDataEscaped);
                } else {
                    tokeniser.m37079h(false);
                    tokeniser.f39003i.m37047u(characterReader.m36898s());
                    tokeniser.f39002h.append(characterReader.m36898s());
                    tokeniser.m37072a(TokeniserState.ScriptDataEscapedEndTagName);
                }
            }
        };
        ScriptDataEscapedEndTagOpen = tokeniserState25;
        TokeniserState tokeniserState26 = new TokeniserState("ScriptDataEscapedEndTagName", 26) { // from class: org.jsoup.parser.l.s
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped);
            }
        };
        ScriptDataEscapedEndTagName = tokeniserState26;
        TokeniserState tokeniserState27 = new TokeniserState("ScriptDataDoubleEscapeStart", 27) { // from class: org.jsoup.parser.l.t
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
            }
        };
        ScriptDataDoubleEscapeStart = tokeniserState27;
        TokeniserState tokeniserState28 = new TokeniserState("ScriptDataDoubleEscaped", 28) { // from class: org.jsoup.parser.l.u
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36898s = characterReader.m36898s();
                if (cM36898s == 0) {
                    tokeniser.m37090s(this);
                    characterReader.m36881a();
                    tokeniser.m37081j(TokeniserState.replacementChar);
                } else if (cM36898s == '-') {
                    tokeniser.m37081j(cM36898s);
                    tokeniser.m37072a(TokeniserState.ScriptDataDoubleEscapedDash);
                } else if (cM36898s == '<') {
                    tokeniser.m37081j(cM36898s);
                    tokeniser.m37072a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                } else if (cM36898s != 65535) {
                    tokeniser.m37082k(characterReader.m36894o(CoreConstants.DASH_CHAR, '<', TokeniserState.nullChar));
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        ScriptDataDoubleEscaped = tokeniserState28;
        TokeniserState tokeniserState29 = new TokeniserState("ScriptDataDoubleEscapedDash", 29) { // from class: org.jsoup.parser.l.w
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.m37081j(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscaped);
                } else if (cM36884e == '-') {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscapedDashDash);
                } else if (cM36884e == '<') {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                } else if (cM36884e != 65535) {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscaped);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        ScriptDataDoubleEscapedDash = tokeniserState29;
        TokeniserState tokeniserState30 = new TokeniserState("ScriptDataDoubleEscapedDashDash", 30) { // from class: org.jsoup.parser.l.x
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.m37081j(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscaped);
                    return;
                }
                if (cM36884e == '-') {
                    tokeniser.m37081j(cM36884e);
                    return;
                }
                if (cM36884e == '<') {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                } else if (cM36884e == '>') {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptData);
                } else if (cM36884e != 65535) {
                    tokeniser.m37081j(cM36884e);
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscaped);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        ScriptDataDoubleEscapedDashDash = tokeniserState30;
        TokeniserState tokeniserState31 = new TokeniserState("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: org.jsoup.parser.l.y
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (!characterReader.m36904y(JsonPointer.SEPARATOR)) {
                    tokeniser.m37093v(TokeniserState.ScriptDataDoubleEscaped);
                    return;
                }
                tokeniser.m37081j(JsonPointer.SEPARATOR);
                tokeniser.m37080i();
                tokeniser.m37072a(TokeniserState.ScriptDataDoubleEscapeEnd);
            }
        };
        ScriptDataDoubleEscapedLessthanSign = tokeniserState31;
        TokeniserState tokeniserState32 = new TokeniserState("ScriptDataDoubleEscapeEnd", 32) { // from class: org.jsoup.parser.l.z
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
            }
        };
        ScriptDataDoubleEscapeEnd = tokeniserState32;
        TokeniserState tokeniserState33 = new TokeniserState("BeforeAttributeName", 33) { // from class: org.jsoup.parser.l.A
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    characterReader.m36879K();
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37039C();
                    tokeniser.m37093v(TokeniserState.AttributeName);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e != '\"' && cM36884e != '\'') {
                        if (cM36884e == '/') {
                            tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                            return;
                        }
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        }
                        if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r') {
                            return;
                        }
                        switch (cM36884e) {
                            case '<':
                                characterReader.m36879K();
                                tokeniser.m37090s(this);
                                break;
                            case '=':
                                break;
                            case '>':
                                break;
                            default:
                                tokeniser.f39003i.m37039C();
                                characterReader.m36879K();
                                tokeniser.m37093v(TokeniserState.AttributeName);
                                return;
                        }
                        tokeniser.m37087p();
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37039C();
                    tokeniser.f39003i.m37042p(cM36884e);
                    tokeniser.m37093v(TokeniserState.AttributeName);
                }
            }
        };
        BeforeAttributeName = tokeniserState33;
        TokeniserState tokeniserState34 = new TokeniserState("AttributeName", 34) { // from class: org.jsoup.parser.l.B
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                tokeniser.f39003i.m37043q(characterReader.m36895p(TokeniserState.attributeNameCharsSorted));
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37042p(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e != '\"' && cM36884e != '\'') {
                        if (cM36884e == '/') {
                            tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                            return;
                        }
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        }
                        if (cM36884e != '\t' && cM36884e != '\n' && cM36884e != '\f' && cM36884e != '\r') {
                            switch (cM36884e) {
                                case '<':
                                    break;
                                case '=':
                                    tokeniser.m37093v(TokeniserState.BeforeAttributeValue);
                                    break;
                                case '>':
                                    tokeniser.m37087p();
                                    tokeniser.m37093v(TokeniserState.Data);
                                    break;
                                default:
                                    tokeniser.f39003i.m37042p(cM36884e);
                                    break;
                            }
                            return;
                        }
                    }
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37042p(cM36884e);
                    return;
                }
                tokeniser.m37093v(TokeniserState.AfterAttributeName);
            }
        };
        AttributeName = tokeniserState34;
        TokeniserState tokeniserState35 = new TokeniserState("AfterAttributeName", 35) { // from class: org.jsoup.parser.l.C
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37042p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.AttributeName);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e != '\"' && cM36884e != '\'') {
                        if (cM36884e == '/') {
                            tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                            return;
                        }
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        }
                        if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r') {
                            return;
                        }
                        switch (cM36884e) {
                            case '<':
                                break;
                            case '=':
                                tokeniser.m37093v(TokeniserState.BeforeAttributeValue);
                                break;
                            case '>':
                                tokeniser.m37087p();
                                tokeniser.m37093v(TokeniserState.Data);
                                break;
                            default:
                                tokeniser.f39003i.m37039C();
                                characterReader.m36879K();
                                tokeniser.m37093v(TokeniserState.AttributeName);
                                break;
                        }
                        return;
                    }
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37039C();
                    tokeniser.f39003i.m37042p(cM36884e);
                    tokeniser.m37093v(TokeniserState.AttributeName);
                }
            }
        };
        AfterAttributeName = tokeniserState35;
        TokeniserState tokeniserState36 = new TokeniserState("BeforeAttributeValue", 36) { // from class: org.jsoup.parser.l.D
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.AttributeValue_unquoted);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e == '\"') {
                        tokeniser.m37093v(TokeniserState.AttributeValue_doubleQuoted);
                        return;
                    }
                    if (cM36884e != '`') {
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37087p();
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        }
                        if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r') {
                            return;
                        }
                        if (cM36884e == '&') {
                            characterReader.m36879K();
                            tokeniser.m37093v(TokeniserState.AttributeValue_unquoted);
                            return;
                        }
                        if (cM36884e == '\'') {
                            tokeniser.m37093v(TokeniserState.AttributeValue_singleQuoted);
                            return;
                        }
                        switch (cM36884e) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                tokeniser.m37090s(this);
                                tokeniser.m37087p();
                                tokeniser.m37093v(TokeniserState.Data);
                                break;
                            default:
                                characterReader.m36879K();
                                tokeniser.m37093v(TokeniserState.AttributeValue_unquoted);
                                break;
                        }
                        return;
                    }
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(cM36884e);
                    tokeniser.m37093v(TokeniserState.AttributeValue_unquoted);
                }
            }
        };
        BeforeAttributeValue = tokeniserState36;
        TokeniserState tokeniserState37 = new TokeniserState("AttributeValue_doubleQuoted", 37) { // from class: org.jsoup.parser.l.E
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                String strM36895p = characterReader.m36895p(TokeniserState.attributeDoubleValueCharsSorted);
                if (strM36895p.length() > 0) {
                    tokeniser.f39003i.m37045s(strM36895p);
                } else {
                    tokeniser.f39003i.m37041F();
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37093v(TokeniserState.AfterAttributeValue_quoted);
                    return;
                }
                if (cM36884e != '&') {
                    if (cM36884e != 65535) {
                        tokeniser.f39003i.m37044r(cM36884e);
                        return;
                    } else {
                        tokeniser.m37088q(this);
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                }
                int[] iArrM37075d = tokeniser.m37075d('\"', true);
                if (iArrM37075d != null) {
                    tokeniser.f39003i.m37046t(iArrM37075d);
                } else {
                    tokeniser.f39003i.m37044r('&');
                }
            }
        };
        AttributeValue_doubleQuoted = tokeniserState37;
        TokeniserState tokeniserState38 = new TokeniserState("AttributeValue_singleQuoted", 38) { // from class: org.jsoup.parser.l.F
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                String strM36895p = characterReader.m36895p(TokeniserState.attributeSingleValueCharsSorted);
                if (strM36895p.length() > 0) {
                    tokeniser.f39003i.m37045s(strM36895p);
                } else {
                    tokeniser.f39003i.m37041F();
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == 65535) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != '&') {
                    if (cM36884e != '\'') {
                        tokeniser.f39003i.m37044r(cM36884e);
                        return;
                    } else {
                        tokeniser.m37093v(TokeniserState.AfterAttributeValue_quoted);
                        return;
                    }
                }
                int[] iArrM37075d = tokeniser.m37075d(Character.valueOf(CoreConstants.SINGLE_QUOTE_CHAR), true);
                if (iArrM37075d != null) {
                    tokeniser.f39003i.m37046t(iArrM37075d);
                } else {
                    tokeniser.f39003i.m37044r('&');
                }
            }
        };
        AttributeValue_singleQuoted = tokeniserState38;
        TokeniserState tokeniserState39 = new TokeniserState("AttributeValue_unquoted", 39) { // from class: org.jsoup.parser.l.H
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                String strM36895p = characterReader.m36895p(TokeniserState.attributeValueUnquoted);
                if (strM36895p.length() > 0) {
                    tokeniser.f39003i.m37045s(strM36895p);
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e != '\"' && cM36884e != '`') {
                        if (cM36884e == 65535) {
                            tokeniser.m37088q(this);
                            tokeniser.m37093v(TokeniserState.Data);
                            return;
                        }
                        if (cM36884e != '\t' && cM36884e != '\n' && cM36884e != '\f' && cM36884e != '\r') {
                            if (cM36884e == '&') {
                                int[] iArrM37075d = tokeniser.m37075d('>', true);
                                if (iArrM37075d != null) {
                                    tokeniser.f39003i.m37046t(iArrM37075d);
                                    return;
                                } else {
                                    tokeniser.f39003i.m37044r('&');
                                    return;
                                }
                            }
                            if (cM36884e != '\'') {
                                switch (cM36884e) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        tokeniser.m37087p();
                                        tokeniser.m37093v(TokeniserState.Data);
                                        break;
                                    default:
                                        tokeniser.f39003i.m37044r(cM36884e);
                                        break;
                                }
                                return;
                            }
                        }
                    }
                    tokeniser.m37090s(this);
                    tokeniser.f39003i.m37044r(cM36884e);
                    return;
                }
                tokeniser.m37093v(TokeniserState.BeforeAttributeName);
            }
        };
        AttributeValue_unquoted = tokeniserState39;
        TokeniserState tokeniserState40 = new TokeniserState("AfterAttributeValue_quoted", 40) { // from class: org.jsoup.parser.l.I
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    tokeniser.m37093v(TokeniserState.BeforeAttributeName);
                    return;
                }
                if (cM36884e == '/') {
                    tokeniser.m37093v(TokeniserState.SelfClosingStartTag);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37087p();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e == 65535) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                } else {
                    characterReader.m36879K();
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.BeforeAttributeName);
                }
            }
        };
        AfterAttributeValue_quoted = tokeniserState40;
        TokeniserState tokeniserState41 = new TokeniserState("SelfClosingStartTag", 41) { // from class: org.jsoup.parser.l.J
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '>') {
                    tokeniser.f39003i.f38989i = true;
                    tokeniser.m37087p();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e == 65535) {
                    tokeniser.m37088q(this);
                    tokeniser.m37093v(TokeniserState.Data);
                } else {
                    characterReader.m36879K();
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.BeforeAttributeName);
                }
            }
        };
        SelfClosingStartTag = tokeniserState41;
        TokeniserState tokeniserState42 = new TokeniserState("BogusComment", 42) { // from class: org.jsoup.parser.l.K
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                characterReader.m36879K();
                tokeniser.f39008n.m37027q(characterReader.m36892m('>'));
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '>' || cM36884e == 65535) {
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        BogusComment = tokeniserState42;
        TokeniserState tokeniserState43 = new TokeniserState("MarkupDeclarationOpen", 43) { // from class: org.jsoup.parser.l.L
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36902w("--")) {
                    tokeniser.m37077f();
                    tokeniser.m37093v(TokeniserState.CommentStart);
                } else {
                    if (characterReader.m36903x("DOCTYPE")) {
                        tokeniser.m37093v(TokeniserState.Doctype);
                        return;
                    }
                    if (characterReader.m36902w("[CDATA[")) {
                        tokeniser.m37080i();
                        tokeniser.m37093v(TokeniserState.CdataSection);
                    } else {
                        tokeniser.m37090s(this);
                        tokeniser.m37076e();
                        tokeniser.m37072a(TokeniserState.BogusComment);
                    }
                }
            }
        };
        MarkupDeclarationOpen = tokeniserState43;
        TokeniserState tokeniserState44 = new TokeniserState("CommentStart", 44) { // from class: org.jsoup.parser.l.M
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37026p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.Comment);
                    return;
                }
                if (cM36884e == '-') {
                    tokeniser.m37093v(TokeniserState.CommentStartDash);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    characterReader.m36879K();
                    tokeniser.m37093v(TokeniserState.Comment);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        CommentStart = tokeniserState44;
        TokeniserState tokeniserState45 = new TokeniserState("CommentStartDash", 45) { // from class: org.jsoup.parser.l.N
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37026p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.Comment);
                    return;
                }
                if (cM36884e == '-') {
                    tokeniser.m37093v(TokeniserState.CommentStartDash);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.f39008n.m37026p(cM36884e);
                    tokeniser.m37093v(TokeniserState.Comment);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        CommentStartDash = tokeniserState45;
        TokeniserState tokeniserState46 = new TokeniserState("Comment", 46) { // from class: org.jsoup.parser.l.O
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36898s = characterReader.m36898s();
                if (cM36898s == 0) {
                    tokeniser.m37090s(this);
                    characterReader.m36881a();
                    tokeniser.f39008n.m37026p(TokeniserState.replacementChar);
                } else if (cM36898s == '-') {
                    tokeniser.m37072a(TokeniserState.CommentEndDash);
                } else {
                    if (cM36898s != 65535) {
                        tokeniser.f39008n.m37027q(characterReader.m36894o(CoreConstants.DASH_CHAR, TokeniserState.nullChar));
                        return;
                    }
                    tokeniser.m37088q(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        Comment = tokeniserState46;
        TokeniserState tokeniserState47 = new TokeniserState("CommentEndDash", 47) { // from class: org.jsoup.parser.l.P
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37026p(CoreConstants.DASH_CHAR).m37026p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.Comment);
                } else {
                    if (cM36884e == '-') {
                        tokeniser.m37093v(TokeniserState.CommentEnd);
                        return;
                    }
                    if (cM36884e != 65535) {
                        tokeniser.f39008n.m37026p(CoreConstants.DASH_CHAR).m37026p(cM36884e);
                        tokeniser.m37093v(TokeniserState.Comment);
                    } else {
                        tokeniser.m37088q(this);
                        tokeniser.m37085n();
                        tokeniser.m37093v(TokeniserState.Data);
                    }
                }
            }
        };
        CommentEndDash = tokeniserState47;
        TokeniserState tokeniserState48 = new TokeniserState("CommentEnd", 48) { // from class: org.jsoup.parser.l.Q
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37027q("--").m37026p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.Comment);
                    return;
                }
                if (cM36884e == '!') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.CommentEndBang);
                    return;
                }
                if (cM36884e == '-') {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37026p(CoreConstants.DASH_CHAR);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37027q("--").m37026p(cM36884e);
                    tokeniser.m37093v(TokeniserState.Comment);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        CommentEnd = tokeniserState48;
        TokeniserState tokeniserState49 = new TokeniserState("CommentEndBang", 49) { // from class: org.jsoup.parser.l.S
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39008n.m37027q("--!").m37026p(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.Comment);
                    return;
                }
                if (cM36884e == '-') {
                    tokeniser.f39008n.m37027q("--!");
                    tokeniser.m37093v(TokeniserState.CommentEndDash);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.f39008n.m37027q("--!").m37026p(cM36884e);
                    tokeniser.m37093v(TokeniserState.Comment);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.m37085n();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        CommentEndBang = tokeniserState49;
        TokeniserState tokeniserState50 = new TokeniserState("Doctype", 50) { // from class: org.jsoup.parser.l.T
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    tokeniser.m37093v(TokeniserState.BeforeDoctypeName);
                    return;
                }
                if (cM36884e != '>') {
                    if (cM36884e != 65535) {
                        tokeniser.m37090s(this);
                        tokeniser.m37093v(TokeniserState.BeforeDoctypeName);
                        return;
                    }
                    tokeniser.m37088q(this);
                }
                tokeniser.m37090s(this);
                tokeniser.m37078g();
                tokeniser.f39007m.f38981f = true;
                tokeniser.m37086o();
                tokeniser.m37093v(TokeniserState.Data);
            }
        };
        Doctype = tokeniserState50;
        TokeniserState tokeniserState51 = new TokeniserState("BeforeDoctypeName", 51) { // from class: org.jsoup.parser.l.U
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36874E()) {
                    tokeniser.m37078g();
                    tokeniser.m37093v(TokeniserState.DoctypeName);
                    return;
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.m37078g();
                    tokeniser.f39007m.f38977b.append(TokeniserState.replacementChar);
                    tokeniser.m37093v(TokeniserState.DoctypeName);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e == 65535) {
                        tokeniser.m37088q(this);
                        tokeniser.m37078g();
                        tokeniser.f39007m.f38981f = true;
                        tokeniser.m37086o();
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                    if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r') {
                        return;
                    }
                    tokeniser.m37078g();
                    tokeniser.f39007m.f38977b.append(cM36884e);
                    tokeniser.m37093v(TokeniserState.DoctypeName);
                }
            }
        };
        BeforeDoctypeName = tokeniserState51;
        TokeniserState tokeniserState52 = new TokeniserState("DoctypeName", 52) { // from class: org.jsoup.parser.l.V
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36874E()) {
                    tokeniser.f39007m.f38977b.append(characterReader.m36888i());
                    return;
                }
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38977b.append(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e != ' ') {
                    if (cM36884e == '>') {
                        tokeniser.m37086o();
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                    if (cM36884e == 65535) {
                        tokeniser.m37088q(this);
                        tokeniser.f39007m.f38981f = true;
                        tokeniser.m37086o();
                        tokeniser.m37093v(TokeniserState.Data);
                        return;
                    }
                    if (cM36884e != '\t' && cM36884e != '\n' && cM36884e != '\f' && cM36884e != '\r') {
                        tokeniser.f39007m.f38977b.append(cM36884e);
                        return;
                    }
                }
                tokeniser.m37093v(TokeniserState.AfterDoctypeName);
            }
        };
        DoctypeName = tokeniserState52;
        TokeniserState tokeniserState53 = new TokeniserState("AfterDoctypeName", 53) { // from class: org.jsoup.parser.l.W
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                if (characterReader.m36899t()) {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (characterReader.m36870A('\t', '\n', '\r', '\f', ' ')) {
                    characterReader.m36881a();
                    return;
                }
                if (characterReader.m36904y('>')) {
                    tokeniser.m37086o();
                    tokeniser.m37072a(TokeniserState.Data);
                    return;
                }
                if (characterReader.m36903x("PUBLIC")) {
                    tokeniser.f39007m.f38978c = "PUBLIC";
                    tokeniser.m37093v(TokeniserState.AfterDoctypePublicKeyword);
                } else if (characterReader.m36903x("SYSTEM")) {
                    tokeniser.f39007m.f38978c = "SYSTEM";
                    tokeniser.m37093v(TokeniserState.AfterDoctypeSystemKeyword);
                } else {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37072a(TokeniserState.BogusDoctype);
                }
            }
        };
        AfterDoctypeName = tokeniserState53;
        TokeniserState tokeniserState54 = new TokeniserState("AfterDoctypePublicKeyword", 54) { // from class: org.jsoup.parser.l.X
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    tokeniser.m37093v(TokeniserState.BeforeDoctypePublicIdentifier);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        AfterDoctypePublicKeyword = tokeniserState54;
        TokeniserState tokeniserState55 = new TokeniserState("BeforeDoctypePublicIdentifier", 55) { // from class: org.jsoup.parser.l.Y
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37093v(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37093v(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        BeforeDoctypePublicIdentifier = tokeniserState55;
        TokeniserState tokeniserState56 = new TokeniserState("DoctypePublicIdentifier_doubleQuoted", 56) { // from class: org.jsoup.parser.l.Z
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38979d.append(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37093v(TokeniserState.AfterDoctypePublicIdentifier);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.f39007m.f38979d.append(cM36884e);
                    return;
                }
                tokeniser.m37088q(this);
                tokeniser.f39007m.f38981f = true;
                tokeniser.m37086o();
                tokeniser.m37093v(TokeniserState.Data);
            }
        };
        DoctypePublicIdentifier_doubleQuoted = tokeniserState56;
        TokeniserState tokeniserState57 = new TokeniserState("DoctypePublicIdentifier_singleQuoted", 57) { // from class: org.jsoup.parser.l.a0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38979d.append(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37093v(TokeniserState.AfterDoctypePublicIdentifier);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.f39007m.f38979d.append(cM36884e);
                    return;
                }
                tokeniser.m37088q(this);
                tokeniser.f39007m.f38981f = true;
                tokeniser.m37086o();
                tokeniser.m37093v(TokeniserState.Data);
            }
        };
        DoctypePublicIdentifier_singleQuoted = tokeniserState57;
        TokeniserState tokeniserState58 = new TokeniserState("AfterDoctypePublicIdentifier", 58) { // from class: org.jsoup.parser.l.b0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    tokeniser.m37093v(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        AfterDoctypePublicIdentifier = tokeniserState58;
        TokeniserState tokeniserState59 = new TokeniserState("BetweenDoctypePublicAndSystemIdentifiers", 59) { // from class: org.jsoup.parser.l.d0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        BetweenDoctypePublicAndSystemIdentifiers = tokeniserState59;
        TokeniserState tokeniserState60 = new TokeniserState("AfterDoctypeSystemKeyword", 60) { // from class: org.jsoup.parser.l.e0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    tokeniser.m37093v(TokeniserState.BeforeDoctypeSystemIdentifier);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        AfterDoctypeSystemKeyword = tokeniserState60;
        TokeniserState tokeniserState61 = new TokeniserState("BeforeDoctypeSystemIdentifier", 61) { // from class: org.jsoup.parser.l.f0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37093v(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        BeforeDoctypeSystemIdentifier = tokeniserState61;
        TokeniserState tokeniserState62 = new TokeniserState("DoctypeSystemIdentifier_doubleQuoted", 62) { // from class: org.jsoup.parser.l.g0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38980e.append(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == '\"') {
                    tokeniser.m37093v(TokeniserState.AfterDoctypeSystemIdentifier);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.f39007m.f38980e.append(cM36884e);
                    return;
                }
                tokeniser.m37088q(this);
                tokeniser.f39007m.f38981f = true;
                tokeniser.m37086o();
                tokeniser.m37093v(TokeniserState.Data);
            }
        };
        DoctypeSystemIdentifier_doubleQuoted = tokeniserState62;
        TokeniserState tokeniserState63 = new TokeniserState("DoctypeSystemIdentifier_singleQuoted", 63) { // from class: org.jsoup.parser.l.h0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == 0) {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38980e.append(TokeniserState.replacementChar);
                    return;
                }
                if (cM36884e == '\'') {
                    tokeniser.m37093v(TokeniserState.AfterDoctypeSystemIdentifier);
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37090s(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                    return;
                }
                if (cM36884e != 65535) {
                    tokeniser.f39007m.f38980e.append(cM36884e);
                    return;
                }
                tokeniser.m37088q(this);
                tokeniser.f39007m.f38981f = true;
                tokeniser.m37086o();
                tokeniser.m37093v(TokeniserState.Data);
            }
        };
        DoctypeSystemIdentifier_singleQuoted = tokeniserState63;
        TokeniserState tokeniserState64 = new TokeniserState("AfterDoctypeSystemIdentifier", 64) { // from class: org.jsoup.parser.l.i0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                    return;
                }
                if (cM36884e == '>') {
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                } else if (cM36884e != 65535) {
                    tokeniser.m37090s(this);
                    tokeniser.m37093v(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.m37088q(this);
                    tokeniser.f39007m.f38981f = true;
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        AfterDoctypeSystemIdentifier = tokeniserState64;
        TokeniserState tokeniserState65 = new TokeniserState("BogusDoctype", 65) { // from class: org.jsoup.parser.l.j0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                char cM36884e = characterReader.m36884e();
                if (cM36884e == '>') {
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                } else {
                    if (cM36884e != 65535) {
                        return;
                    }
                    tokeniser.m37086o();
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        BogusDoctype = tokeniserState65;
        TokeniserState tokeniserState66 = new TokeniserState("CdataSection", 66) { // from class: org.jsoup.parser.l.k0
            {
                C12044k c12044k2 = null;
            }

            @Override // org.jsoup.parser.TokeniserState
            public void read(Tokeniser tokeniser, CharacterReader characterReader) {
                tokeniser.f39002h.append(characterReader.m36893n("]]>"));
                if (characterReader.m36902w("]]>") || characterReader.m36899t()) {
                    tokeniser.m37083l(new Token2.b(tokeniser.f39002h.toString()));
                    tokeniser.m37093v(TokeniserState.Data);
                }
            }
        };
        CdataSection = tokeniserState66;
        $VALUES = new TokeniserState[]{c12044k, tokeniserState, tokeniserState2, tokeniserState3, tokeniserState4, tokeniserState5, tokeniserState6, tokeniserState7, tokeniserState8, tokeniserState9, tokeniserState10, tokeniserState11, tokeniserState12, tokeniserState13, tokeniserState14, tokeniserState15, tokeniserState16, tokeniserState17, tokeniserState18, tokeniserState19, tokeniserState20, tokeniserState21, tokeniserState22, tokeniserState23, tokeniserState24, tokeniserState25, tokeniserState26, tokeniserState27, tokeniserState28, tokeniserState29, tokeniserState30, tokeniserState31, tokeniserState32, tokeniserState33, tokeniserState34, tokeniserState35, tokeniserState36, tokeniserState37, tokeniserState38, tokeniserState39, tokeniserState40, tokeniserState41, tokeniserState42, tokeniserState43, tokeniserState44, tokeniserState45, tokeniserState46, tokeniserState47, tokeniserState48, tokeniserState49, tokeniserState50, tokeniserState51, tokeniserState52, tokeniserState53, tokeniserState54, tokeniserState55, tokeniserState56, tokeniserState57, tokeniserState58, tokeniserState59, tokeniserState60, tokeniserState61, tokeniserState62, tokeniserState63, tokeniserState64, tokeniserState65, tokeniserState66};
        attributeSingleValueCharsSorted = new char[]{nullChar, '&', CoreConstants.SINGLE_QUOTE_CHAR};
        attributeDoubleValueCharsSorted = new char[]{nullChar, '\"', '&'};
        attributeNameCharsSorted = new char[]{nullChar, '\t', '\n', '\f', '\r', ' ', '\"', CoreConstants.SINGLE_QUOTE_CHAR, JsonPointer.SEPARATOR, '<', '=', '>'};
        attributeValueUnquoted = new char[]{nullChar, '\t', '\n', '\f', '\r', ' ', '\"', '&', CoreConstants.SINGLE_QUOTE_CHAR, '<', '=', '>', '`'};
        replacementStr = String.valueOf(replacementChar);
    }

    private TokeniserState(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.m36874E()) {
            String strM36888i = characterReader.m36888i();
            tokeniser.f39002h.append(strM36888i);
            tokeniser.m37082k(strM36888i);
            return;
        }
        char cM36884e = characterReader.m36884e();
        if (cM36884e != '\t' && cM36884e != '\n' && cM36884e != '\f' && cM36884e != '\r' && cM36884e != ' ' && cM36884e != '/' && cM36884e != '>') {
            characterReader.m36879K();
            tokeniser.m37093v(tokeniserState2);
        } else {
            if (tokeniser.f39002h.toString().equals("script")) {
                tokeniser.m37093v(tokeniserState);
            } else {
                tokeniser.m37093v(tokeniserState2);
            }
            tokeniser.m37081j(cM36884e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState) {
        if (characterReader.m36874E()) {
            String strM36888i = characterReader.m36888i();
            tokeniser.f39003i.m37048v(strM36888i);
            tokeniser.f39002h.append(strM36888i);
            return;
        }
        if (tokeniser.m37091t() && !characterReader.m36899t()) {
            char cM36884e = characterReader.m36884e();
            if (cM36884e == '\t' || cM36884e == '\n' || cM36884e == '\f' || cM36884e == '\r' || cM36884e == ' ') {
                tokeniser.m37093v(BeforeAttributeName);
                return;
            }
            if (cM36884e == '/') {
                tokeniser.m37093v(SelfClosingStartTag);
                return;
            } else {
                if (cM36884e == '>') {
                    tokeniser.m37087p();
                    tokeniser.m37093v(Data);
                    return;
                }
                tokeniser.f39002h.append(cM36884e);
            }
        }
        tokeniser.m37082k("</" + tokeniser.f39002h.toString());
        tokeniser.m37093v(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(Tokeniser tokeniser, TokeniserState tokeniserState) {
        int[] iArrM37075d = tokeniser.m37075d(null, false);
        if (iArrM37075d == null) {
            tokeniser.m37081j('&');
        } else {
            tokeniser.m37084m(iArrM37075d);
        }
        tokeniser.m37093v(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.m36874E()) {
            tokeniser.m37079h(false);
            tokeniser.m37093v(tokeniserState);
        } else {
            tokeniser.m37082k("</");
            tokeniser.m37093v(tokeniserState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readRawData(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char cM36898s = characterReader.m36898s();
        if (cM36898s == 0) {
            tokeniser.m37090s(tokeniserState);
            characterReader.m36881a();
            tokeniser.m37081j(replacementChar);
        } else if (cM36898s == '<') {
            tokeniser.m37072a(tokeniserState2);
        } else if (cM36898s != 65535) {
            tokeniser.m37082k(characterReader.m36890k());
        } else {
            tokeniser.m37083l(new Token2.f());
        }
    }

    public static TokeniserState valueOf(String str) {
        return (TokeniserState) Enum.valueOf(TokeniserState.class, str);
    }

    public static TokeniserState[] values() {
        return (TokeniserState[]) $VALUES.clone();
    }

    public abstract void read(Tokeniser tokeniser, CharacterReader characterReader);

    public /* synthetic */ TokeniserState(String str, int i10, C12044k c12044k) {
        this(str, i10);
    }
}
