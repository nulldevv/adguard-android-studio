.class public final Lb8/h;
.super Ljava/lang/Object;
.source "DeserializationComponentsForJava.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/h$a;
    }
.end annotation


# static fields
.field public static final b:Lb8/h$a;


# instance fields
.field public final a:Lw8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb8/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb8/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb8/h;->b:Lb8/h$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lz8/n;LJ7/H;Lw8/l;Lb8/k;Lb8/e;LV7/f;LJ7/K;Lw8/r;LR7/c;Lw8/j;LB8/l;LD8/a;)V
    .locals 24

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v0, "storageManager"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "moduleDescriptor"

    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "configuration"

    .line 16
    .line 17
    move-object/from16 v3, p3

    .line 18
    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "classDataFinder"

    .line 23
    .line 24
    move-object/from16 v4, p4

    .line 25
    .line 26
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "annotationAndConstantLoader"

    .line 30
    .line 31
    move-object/from16 v5, p5

    .line 32
    .line 33
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "packageFragmentProvider"

    .line 37
    .line 38
    move-object/from16 v6, p6

    .line 39
    .line 40
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "notFoundClasses"

    .line 44
    .line 45
    move-object/from16 v12, p7

    .line 46
    .line 47
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "errorReporter"

    .line 51
    .line 52
    move-object/from16 v8, p8

    .line 53
    .line 54
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, "lookupTracker"

    .line 58
    .line 59
    move-object/from16 v9, p9

    .line 60
    .line 61
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v0, "contractDeserializer"

    .line 65
    .line 66
    move-object/from16 v13, p10

    .line 67
    .line 68
    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "kotlinTypeChecker"

    .line 72
    .line 73
    move-object/from16 v15, p11

    .line 74
    .line 75
    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "typeAttributeTranslators"

    .line 79
    .line 80
    move-object/from16 v7, p12

    .line 81
    .line 82
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface/range {p2 .. p2}, LJ7/H;->o()LG7/h;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    instance-of v10, v0, LI7/f;

    .line 93
    .line 94
    if-eqz v10, :cond_0

    .line 95
    .line 96
    check-cast v0, LI7/f;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    const/4 v0, 0x0

    .line 100
    :goto_0
    new-instance v14, Lw8/k;

    .line 101
    .line 102
    sget-object v10, Lw8/w$a;->a:Lw8/w$a;

    .line 103
    .line 104
    sget-object v11, Lb8/l;->a:Lb8/l;

    .line 105
    .line 106
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v17

    .line 110
    if-eqz v0, :cond_1

    .line 111
    .line 112
    invoke-virtual {v0}, LI7/f;->I0()LI7/i;

    .line 113
    .line 114
    .line 115
    move-result-object v16

    .line 116
    if-eqz v16, :cond_1

    .line 117
    .line 118
    :goto_1
    move-object/from16 v21, v16

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_1
    sget-object v16, LL7/a$a;->a:LL7/a$a;

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :goto_2
    if-eqz v0, :cond_2

    .line 125
    .line 126
    invoke-virtual {v0}, LI7/f;->I0()LI7/i;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_2

    .line 131
    .line 132
    :goto_3
    move-object/from16 v22, v0

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_2
    sget-object v0, LL7/c$b;->a:LL7/c$b;

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :goto_4
    sget-object v0, Lh8/i;->a:Lh8/i;

    .line 139
    .line 140
    invoke-virtual {v0}, Lh8/i;->a()Lk8/g;

    .line 141
    .line 142
    .line 143
    move-result-object v16

    .line 144
    new-instance v0, Ls8/b;

    .line 145
    .line 146
    move-object/from16 v18, v0

    .line 147
    .line 148
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v0, v1, v2}, Ls8/b;-><init>(Lz8/n;Ljava/lang/Iterable;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual/range {p12 .. p12}, LD8/a;->a()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v19

    .line 159
    sget-object v20, Lw8/u;->a:Lw8/u;

    .line 160
    .line 161
    move-object v0, v14

    .line 162
    move-object/from16 v1, p1

    .line 163
    .line 164
    move-object/from16 v2, p2

    .line 165
    .line 166
    move-object/from16 v3, p3

    .line 167
    .line 168
    move-object/from16 v4, p4

    .line 169
    .line 170
    move-object/from16 v5, p5

    .line 171
    .line 172
    move-object/from16 v6, p6

    .line 173
    .line 174
    move-object v7, v10

    .line 175
    move-object/from16 v8, p8

    .line 176
    .line 177
    move-object/from16 v9, p9

    .line 178
    .line 179
    move-object v10, v11

    .line 180
    move-object/from16 v11, v17

    .line 181
    .line 182
    move-object/from16 v12, p7

    .line 183
    .line 184
    move-object/from16 v13, p10

    .line 185
    .line 186
    move-object/from16 v23, v14

    .line 187
    .line 188
    move-object/from16 v14, v21

    .line 189
    .line 190
    move-object/from16 v15, v22

    .line 191
    .line 192
    move-object/from16 v17, p11

    .line 193
    .line 194
    invoke-direct/range {v0 .. v20}, Lw8/k;-><init>(Lz8/n;LJ7/H;Lw8/l;Lw8/h;Lw8/c;LJ7/M;Lw8/w;Lw8/r;LR7/c;Lw8/s;Ljava/lang/Iterable;LJ7/K;Lw8/j;LL7/a;LL7/c;Lk8/g;LB8/l;Ls8/a;Ljava/util/List;Lw8/q;)V

    .line 195
    .line 196
    .line 197
    move-object/from16 v0, p0

    .line 198
    .line 199
    move-object/from16 v1, v23

    .line 200
    .line 201
    iput-object v1, v0, Lb8/h;->a:Lw8/k;

    .line 202
    .line 203
    return-void
.end method


# virtual methods
.method public final a()Lw8/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/h;->a:Lw8/k;

    .line 2
    .line 3
    return-object v0
.end method
