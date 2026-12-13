.class public Lch/qos/logback/core/pattern/parser/OptionTokenizer;
.super Ljava/lang/Object;


# static fields
.field private static final EXPECTING_STATE:I = 0x0

.field private static final QUOTED_COLLECTING_STATE:I = 0x2

.field private static final RAW_COLLECTING_STATE:I = 0x1


# instance fields
.field final escapeUtil:Lch/qos/logback/core/pattern/util/IEscapeUtil;

.field final pattern:Ljava/lang/String;

.field final patternLength:I

.field quoteChar:C

.field state:I

.field final tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/pattern/parser/TokenStream;)V
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/core/pattern/util/AsIsEscapeUtil;

    invoke-direct {v0}, Lch/qos/logback/core/pattern/util/AsIsEscapeUtil;-><init>()V

    invoke-direct {p0, p1, v0}, Lch/qos/logback/core/pattern/parser/OptionTokenizer;-><init>(Lch/qos/logback/core/pattern/parser/TokenStream;Lch/qos/logback/core/pattern/util/IEscapeUtil;)V

    return-void
.end method

.method public constructor <init>(Lch/qos/logback/core/pattern/parser/TokenStream;Lch/qos/logback/core/pattern/util/IEscapeUtil;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    iput-object p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    iget-object v0, p1, Lch/qos/logback/core/pattern/parser/TokenStream;->pattern:Ljava/lang/String;

    iput-object v0, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->pattern:Ljava/lang/String;

    iget p1, p1, Lch/qos/logback/core/pattern/parser/TokenStream;->patternLength:I

    iput p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->patternLength:I

    iput-object p2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->escapeUtil:Lch/qos/logback/core/pattern/util/IEscapeUtil;

    return-void
.end method


# virtual methods
.method public emitOptionToken(Ljava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/pattern/parser/Token;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/core/pattern/parser/Token;

    .line 2
    .line 3
    const/16 v1, 0x3ee

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lch/qos/logback/core/pattern/parser/Token;-><init>(ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 12
    .line 13
    sget-object p2, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->LITERAL_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 14
    .line 15
    iput-object p2, p1, Lch/qos/logback/core/pattern/parser/TokenStream;->state:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 16
    .line 17
    return-void
.end method

.method public escape(Ljava/lang/String;Ljava/lang/StringBuffer;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 2
    .line 3
    iget v1, v0, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 4
    .line 5
    iget v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->patternLength:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->pattern:Ljava/lang/String;

    .line 10
    .line 11
    add-int/lit8 v3, v1, 0x1

    .line 12
    .line 13
    iput v3, v0, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->escapeUtil:Lch/qos/logback/core/pattern/util/IEscapeUtil;

    .line 20
    .line 21
    iget-object v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 22
    .line 23
    iget v2, v2, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 24
    .line 25
    invoke-interface {v1, p1, p2, v0, v2}, Lch/qos/logback/core/pattern/util/IEscapeUtil;->escape(Ljava/lang/String;Ljava/lang/StringBuffer;CI)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public tokenize(CLjava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(C",
            "Ljava/util/List<",
            "Lch/qos/logback/core/pattern/parser/Token;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 12
    .line 13
    iget v2, v2, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 14
    .line 15
    iget v3, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->patternLength:I

    .line 16
    .line 17
    const/16 v4, 0x7d

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    if-ge v2, v3, :cond_a

    .line 21
    .line 22
    iget v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    .line 23
    .line 24
    const/16 v3, 0x2c

    .line 25
    .line 26
    const/4 v6, 0x2

    .line 27
    if-eqz v2, :cond_6

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    if-eq v2, v5, :cond_3

    .line 31
    .line 32
    if-eq v2, v6, :cond_0

    .line 33
    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_0
    iget-char v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->quoteChar:C

    .line 37
    .line 38
    if-ne p1, v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_1
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->setLength(I)V

    .line 48
    .line 49
    .line 50
    iput v7, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_1
    const/16 v3, 0x5c

    .line 54
    .line 55
    if-ne p1, v3, :cond_2

    .line 56
    .line 57
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1, v0}, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->escape(Ljava/lang/String;Ljava/lang/StringBuffer;)V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_2
    :goto_2
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    if-eq p1, v3, :cond_5

    .line 70
    .line 71
    if-eq p1, v4, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p2, v1}, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->emitOptionToken(Ljava/util/List;Ljava/util/List;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_1

    .line 98
    :cond_6
    const/16 v2, 0x9

    .line 99
    .line 100
    if-eq p1, v2, :cond_9

    .line 101
    .line 102
    const/16 v2, 0xa

    .line 103
    .line 104
    if-eq p1, v2, :cond_9

    .line 105
    .line 106
    const/16 v2, 0xd

    .line 107
    .line 108
    if-eq p1, v2, :cond_9

    .line 109
    .line 110
    const/16 v2, 0x20

    .line 111
    .line 112
    if-eq p1, v2, :cond_9

    .line 113
    .line 114
    const/16 v2, 0x22

    .line 115
    .line 116
    if-eq p1, v2, :cond_8

    .line 117
    .line 118
    const/16 v2, 0x27

    .line 119
    .line 120
    if-eq p1, v2, :cond_8

    .line 121
    .line 122
    if-eq p1, v3, :cond_9

    .line 123
    .line 124
    if-eq p1, v4, :cond_7

    .line 125
    .line 126
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 127
    .line 128
    .line 129
    iput v5, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    invoke-virtual {p0, p2, v1}, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->emitOptionToken(Ljava/util/List;Ljava/util/List;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_8
    iput v6, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    .line 137
    .line 138
    iput-char p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->quoteChar:C

    .line 139
    .line 140
    :cond_9
    :goto_3
    iget-object p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->pattern:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 143
    .line 144
    iget v2, v2, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 145
    .line 146
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iget-object v2, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->tokenStream:Lch/qos/logback/core/pattern/parser/TokenStream;

    .line 151
    .line 152
    iget v3, v2, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 153
    .line 154
    add-int/2addr v3, v5

    .line 155
    iput v3, v2, Lch/qos/logback/core/pattern/parser/TokenStream;->pointer:I

    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_a
    const-string v2, "Unexpected end of pattern string in OptionTokenizer"

    .line 160
    .line 161
    if-ne p1, v4, :cond_d

    .line 162
    .line 163
    iget p1, p0, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->state:I

    .line 164
    .line 165
    if-nez p1, :cond_b

    .line 166
    .line 167
    :goto_4
    invoke-virtual {p0, p2, v1}, Lch/qos/logback/core/pattern/parser/OptionTokenizer;->emitOptionToken(Ljava/util/List;Ljava/util/List;)V

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_b
    if-ne p1, v5, :cond_c

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    goto :goto_4

    .line 185
    :goto_5
    return-void

    .line 186
    :cond_c
    new-instance p1, Lch/qos/logback/core/spi/ScanException;

    .line 187
    .line 188
    invoke-direct {p1, v2}, Lch/qos/logback/core/spi/ScanException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_d
    new-instance p1, Lch/qos/logback/core/spi/ScanException;

    .line 193
    .line 194
    invoke-direct {p1, v2}, Lch/qos/logback/core/spi/ScanException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1
.end method
