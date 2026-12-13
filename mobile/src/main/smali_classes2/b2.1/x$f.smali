.class public final Lb2/x$f;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x;->k(Lb2/w;Landroidx/activity/ComponentActivity;LN2/a;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "c",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN2/a;

.field public final synthetic i:Landroid/net/Uri;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroidx/activity/ComponentActivity;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN2/a;Landroid/net/Uri;Ljava/lang/String;Landroidx/activity/ComponentActivity;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN2/a;",
            "Landroid/net/Uri;",
            "Ljava/lang/String;",
            "Landroidx/activity/ComponentActivity;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$f;->e:LN2/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$f;->i:Landroid/net/Uri;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$f;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$f;->k:Landroidx/activity/ComponentActivity;

    .line 8
    .line 9
    iput-object p5, p0, Lb2/x$f;->l:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(LC5/c;Lkotlin/jvm/internal/G;LN2/a;Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIIILy4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p11}, Lb2/x$f;->d(LC5/c;Lkotlin/jvm/internal/G;LN2/a;Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIIILy4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LN2/a;LC5/c;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lb2/x$f;->e(LN2/a;LC5/c;Lkotlin/jvm/internal/G;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(LC5/c;Lkotlin/jvm/internal/G;LN2/a;Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIIILy4/p;)V
    .locals 14

    .line 1
    move-object v10, p0

    .line 2
    move-object v9, p1

    .line 3
    move-object/from16 v11, p2

    .line 4
    .line 5
    move-object/from16 v0, p11

    .line 6
    .line 7
    const-string v1, "$dialogHolder"

    .line 8
    .line 9
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "$currentActId"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "$exportViewModel"

    .line 18
    .line 19
    invoke-static {v11, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "$currentState"

    .line 23
    .line 24
    move-object/from16 v2, p3

    .line 25
    .line 26
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "$buttonViewsWeakHolder"

    .line 30
    .line 31
    move-object/from16 v3, p4

    .line 32
    .line 33
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "$recyclerAssistant"

    .line 37
    .line 38
    move-object/from16 v4, p5

    .line 39
    .line 40
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "dialog"

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LC5/c;->a()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/4 v5, 0x0

    .line 57
    if-nez v1, :cond_0

    .line 58
    .line 59
    iput-object v5, v9, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 60
    .line 61
    :cond_0
    invoke-virtual {p0, v0}, LC5/c;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    instance-of v1, v0, Landroidx/lifecycle/LifecycleOwner;

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    move-object v5, v0

    .line 69
    check-cast v5, Landroidx/lifecycle/LifecycleOwner;

    .line 70
    .line 71
    :cond_1
    if-nez v5, :cond_2

    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    invoke-static {v5}, Lcom/adguard/mobile/multikit/common/ui/extension/j;->a(Landroidx/lifecycle/LifecycleOwner;)LB3/b;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    new-instance v13, Lb2/x$f$a;

    .line 79
    .line 80
    move-object v0, v13

    .line 81
    move-object/from16 v1, p3

    .line 82
    .line 83
    move-object/from16 v2, p4

    .line 84
    .line 85
    move-object/from16 v3, p5

    .line 86
    .line 87
    move/from16 v4, p6

    .line 88
    .line 89
    move/from16 v5, p7

    .line 90
    .line 91
    move/from16 v6, p8

    .line 92
    .line 93
    move/from16 v7, p9

    .line 94
    .line 95
    move/from16 v8, p10

    .line 96
    .line 97
    move-object v9, p1

    .line 98
    move-object v10, p0

    .line 99
    invoke-direct/range {v0 .. v10}, Lb2/x$f$a;-><init>(Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIIILkotlin/jvm/internal/G;LC5/c;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v11, v12, v13}, LM5/b;->i(LB3/b;Lkotlin/jvm/functions/Function1;)V

    .line 103
    .line 104
    .line 105
    sget-object v0, LO2/d$c;->a:LO2/d$c;

    .line 106
    .line 107
    invoke-virtual {v11, v0}, LN2/a;->z(LO2/d;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public static final e(LN2/a;LC5/c;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "$exportViewModel"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$dialogHolder"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$currentActId"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "it"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object p3, LO2/d$b;->a:LO2/d$b;

    .line 22
    .line 23
    invoke-virtual {p0, p3}, LN2/a;->z(LO2/d;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    invoke-virtual {p1, p0}, LC5/c;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object p0, p2, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final c(LC4/h;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "$this$sceneDialog"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v15

    .line 18
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 23
    .line 24
    .line 25
    move-result v13

    .line 26
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 27
    .line 28
    .line 29
    move-result v12

    .line 30
    new-instance v11, Lkotlin/jvm/internal/G;

    .line 31
    .line 32
    invoke-direct {v11}, Lkotlin/jvm/internal/G;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v10, Lkotlin/jvm/internal/G;

    .line 36
    .line 37
    invoke-direct {v10}, Lkotlin/jvm/internal/G;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v9, Lkotlin/jvm/internal/G;

    .line 41
    .line 42
    invoke-direct {v9}, Lkotlin/jvm/internal/G;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v8, LC5/c;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x1

    .line 49
    invoke-direct {v8, v3, v4, v3}, LC5/c;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 50
    .line 51
    .line 52
    new-instance v7, LC5/c;

    .line 53
    .line 54
    invoke-direct {v7, v3, v4, v3}, LC5/c;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 55
    .line 56
    .line 57
    sget-object v3, Ly4/l;->Close:Ly4/l;

    .line 58
    .line 59
    invoke-virtual {v1, v3}, LC4/h;->k(Ly4/l;)V

    .line 60
    .line 61
    .line 62
    iget-object v6, v0, Lb2/x$f;->e:LN2/a;

    .line 63
    .line 64
    new-instance v5, Lb2/z;

    .line 65
    .line 66
    move-object v3, v5

    .line 67
    move-object v4, v7

    .line 68
    move-object v0, v5

    .line 69
    move-object v5, v10

    .line 70
    move-object/from16 v16, v7

    .line 71
    .line 72
    move-object v7, v11

    .line 73
    move-object/from16 v17, v8

    .line 74
    .line 75
    move-object/from16 v18, v9

    .line 76
    .line 77
    move-object/from16 v19, v10

    .line 78
    .line 79
    move v10, v15

    .line 80
    move/from16 v20, v15

    .line 81
    .line 82
    move-object v15, v11

    .line 83
    move v11, v14

    .line 84
    move/from16 v21, v12

    .line 85
    .line 86
    move v12, v13

    .line 87
    move/from16 v22, v13

    .line 88
    .line 89
    move/from16 v13, v21

    .line 90
    .line 91
    move/from16 v23, v14

    .line 92
    .line 93
    move v14, v2

    .line 94
    invoke-direct/range {v3 .. v14}, Lb2/z;-><init>(LC5/c;Lkotlin/jvm/internal/G;LN2/a;Lkotlin/jvm/internal/G;LC5/c;Lkotlin/jvm/internal/G;IIIII)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v0}, LC4/h;->i(Ly4/d$f;)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Lb2/x$f$b;

    .line 101
    .line 102
    move-object/from16 v3, p0

    .line 103
    .line 104
    iget-object v4, v3, Lb2/x$f;->e:LN2/a;

    .line 105
    .line 106
    invoke-direct {v0, v4}, Lb2/x$f$b;-><init>(LN2/a;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v0}, LC4/h;->j(Lkotlin/jvm/functions/Function1;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, v3, Lb2/x$f;->e:LN2/a;

    .line 113
    .line 114
    new-instance v4, Lb2/A;

    .line 115
    .line 116
    move-object/from16 v6, v16

    .line 117
    .line 118
    move-object/from16 v5, v19

    .line 119
    .line 120
    invoke-direct {v4, v0, v6, v5}, Lb2/A;-><init>(LN2/a;LC5/c;Lkotlin/jvm/internal/G;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v4}, LC4/h;->g(Ly4/d$c;)V

    .line 124
    .line 125
    .line 126
    new-instance v0, Lb2/x$f$c;

    .line 127
    .line 128
    iget-object v4, v3, Lb2/x$f;->e:LN2/a;

    .line 129
    .line 130
    iget-object v5, v3, Lb2/x$f;->i:Landroid/net/Uri;

    .line 131
    .line 132
    invoke-direct {v0, v4, v5}, Lb2/x$f$c;-><init>(LN2/a;Landroid/net/Uri;)V

    .line 133
    .line 134
    .line 135
    const-string v4, "Initialising"

    .line 136
    .line 137
    invoke-virtual {v1, v2, v4, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 138
    .line 139
    .line 140
    new-instance v0, Lb2/x$f$d;

    .line 141
    .line 142
    iget-object v2, v3, Lb2/x$f;->e:LN2/a;

    .line 143
    .line 144
    move-object/from16 v5, v17

    .line 145
    .line 146
    move-object/from16 v4, v18

    .line 147
    .line 148
    invoke-direct {v0, v5, v4, v15, v2}, Lb2/x$f$d;-><init>(LC5/c;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;LN2/a;)V

    .line 149
    .line 150
    .line 151
    const-string v2, "Choose categories"

    .line 152
    .line 153
    move/from16 v4, v20

    .line 154
    .line 155
    invoke-virtual {v1, v4, v2, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 156
    .line 157
    .line 158
    new-instance v0, Lb2/x$f$e;

    .line 159
    .line 160
    iget-object v2, v3, Lb2/x$f;->j:Ljava/lang/String;

    .line 161
    .line 162
    iget-object v4, v3, Lb2/x$f;->k:Landroidx/activity/ComponentActivity;

    .line 163
    .line 164
    iget-object v5, v3, Lb2/x$f;->i:Landroid/net/Uri;

    .line 165
    .line 166
    invoke-direct {v0, v2, v4, v5}, Lb2/x$f$e;-><init>(Ljava/lang/String;Landroidx/activity/ComponentActivity;Landroid/net/Uri;)V

    .line 167
    .line 168
    .line 169
    const-string v2, "Settings exported successfully"

    .line 170
    .line 171
    move/from16 v4, v23

    .line 172
    .line 173
    invoke-virtual {v1, v4, v2, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 174
    .line 175
    .line 176
    new-instance v0, Lb2/x$f$f;

    .line 177
    .line 178
    iget-object v2, v3, Lb2/x$f;->l:Lkotlin/jvm/functions/Function1;

    .line 179
    .line 180
    invoke-direct {v0, v2}, Lb2/x$f$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 181
    .line 182
    .line 183
    const-string v2, "Unable to export"

    .line 184
    .line 185
    move/from16 v4, v21

    .line 186
    .line 187
    invoke-virtual {v1, v4, v2, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 188
    .line 189
    .line 190
    new-instance v0, Lb2/x$f$g;

    .line 191
    .line 192
    iget-object v2, v3, Lb2/x$f;->l:Lkotlin/jvm/functions/Function1;

    .line 193
    .line 194
    invoke-direct {v0, v2}, Lb2/x$f$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 195
    .line 196
    .line 197
    const-string v2, "Couldn\'t compress"

    .line 198
    .line 199
    move/from16 v4, v22

    .line 200
    .line 201
    invoke-virtual {v1, v4, v2, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 202
    .line 203
    .line 204
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$f;->c(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
