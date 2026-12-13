.class public final LG7/h$b;
.super Ljava/lang/Object;
.source "DeserializedMemberScope.kt"

# interfaces
.implements LG7/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG7/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# static fields
.field public static final synthetic o:[LI6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LI6/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll7/i;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll7/n;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll7/r;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LH7/i;

.field public final e:LH7/i;

.field public final f:LH7/i;

.field public final g:LH7/i;

.field public final h:LH7/i;

.field public final i:LH7/i;

.field public final j:LH7/i;

.field public final k:LH7/i;

.field public final l:LH7/i;

.field public final m:LH7/i;

.field public final synthetic n:LG7/h;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LG7/h$b;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "declaredFunctions"

    .line 10
    .line 11
    const-string v4, "getDeclaredFunctions()Ljava/util/List;"

    .line 12
    .line 13
    invoke-direct {v0, v2, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "declaredProperties"

    .line 27
    .line 28
    const-string v5, "getDeclaredProperties()Ljava/util/List;"

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Lkotlin/jvm/internal/B;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    const-string v5, "allTypeAliases"

    .line 44
    .line 45
    const-string v6, "getAllTypeAliases()Ljava/util/List;"

    .line 46
    .line 47
    invoke-direct {v3, v4, v5, v6}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    new-instance v4, Lkotlin/jvm/internal/B;

    .line 55
    .line 56
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    const-string v6, "allFunctions"

    .line 61
    .line 62
    const-string v7, "getAllFunctions()Ljava/util/List;"

    .line 63
    .line 64
    invoke-direct {v4, v5, v6, v7}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v4}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    new-instance v5, Lkotlin/jvm/internal/B;

    .line 72
    .line 73
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    const-string v7, "allProperties"

    .line 78
    .line 79
    const-string v8, "getAllProperties()Ljava/util/List;"

    .line 80
    .line 81
    invoke-direct {v5, v6, v7, v8}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v5}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    new-instance v6, Lkotlin/jvm/internal/B;

    .line 89
    .line 90
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    const-string v8, "typeAliasesByName"

    .line 95
    .line 96
    const-string v9, "getTypeAliasesByName()Ljava/util/Map;"

    .line 97
    .line 98
    invoke-direct {v6, v7, v8, v9}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v6}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    new-instance v7, Lkotlin/jvm/internal/B;

    .line 106
    .line 107
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    const-string v9, "functionsByName"

    .line 112
    .line 113
    const-string v10, "getFunctionsByName()Ljava/util/Map;"

    .line 114
    .line 115
    invoke-direct {v7, v8, v9, v10}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v7}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    new-instance v8, Lkotlin/jvm/internal/B;

    .line 123
    .line 124
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    const-string v10, "propertiesByName"

    .line 129
    .line 130
    const-string v11, "getPropertiesByName()Ljava/util/Map;"

    .line 131
    .line 132
    invoke-direct {v8, v9, v10, v11}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v8}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    new-instance v9, Lkotlin/jvm/internal/B;

    .line 140
    .line 141
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    const-string v11, "functionNames"

    .line 146
    .line 147
    const-string v12, "getFunctionNames()Ljava/util/Set;"

    .line 148
    .line 149
    invoke-direct {v9, v10, v11, v12}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v9}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    new-instance v10, Lkotlin/jvm/internal/B;

    .line 157
    .line 158
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const-string v11, "variableNames"

    .line 163
    .line 164
    const-string v12, "getVariableNames()Ljava/util/Set;"

    .line 165
    .line 166
    invoke-direct {v10, v1, v11, v12}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v10}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    const/16 v10, 0xa

    .line 174
    .line 175
    new-array v10, v10, [LI6/k;

    .line 176
    .line 177
    const/4 v11, 0x0

    .line 178
    aput-object v0, v10, v11

    .line 179
    .line 180
    const/4 v0, 0x1

    .line 181
    aput-object v2, v10, v0

    .line 182
    .line 183
    const/4 v0, 0x2

    .line 184
    aput-object v3, v10, v0

    .line 185
    .line 186
    const/4 v0, 0x3

    .line 187
    aput-object v4, v10, v0

    .line 188
    .line 189
    const/4 v0, 0x4

    .line 190
    aput-object v5, v10, v0

    .line 191
    .line 192
    const/4 v0, 0x5

    .line 193
    aput-object v6, v10, v0

    .line 194
    .line 195
    const/4 v0, 0x6

    .line 196
    aput-object v7, v10, v0

    .line 197
    .line 198
    const/4 v0, 0x7

    .line 199
    aput-object v8, v10, v0

    .line 200
    .line 201
    const/16 v0, 0x8

    .line 202
    .line 203
    aput-object v9, v10, v0

    .line 204
    .line 205
    const/16 v0, 0x9

    .line 206
    .line 207
    aput-object v1, v10, v0

    .line 208
    .line 209
    sput-object v10, LG7/h$b;->o:[LI6/k;

    .line 210
    .line 211
    return-void
.end method

.method public constructor <init>(LG7/h;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ll7/i;",
            ">;",
            "Ljava/util/List<",
            "Ll7/n;",
            ">;",
            "Ljava/util/List<",
            "Ll7/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "functionList"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "propertyList"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeAliasList"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LG7/h$b;->n:LG7/h;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, LG7/h$b;->a:Ljava/util/List;

    .line 22
    .line 23
    iput-object p3, p0, LG7/h$b;->b:Ljava/util/List;

    .line 24
    .line 25
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, LE7/m;->c()LE7/k;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, LE7/k;->g()LE7/l;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-interface {p2}, LE7/l;->g()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p4

    .line 48
    :goto_0
    iput-object p4, p0, LG7/h$b;->c:Ljava/util/List;

    .line 49
    .line 50
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    new-instance p3, LG7/h$b$d;

    .line 59
    .line 60
    invoke-direct {p3, p0}, LG7/h$b$d;-><init>(LG7/h$b;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iput-object p2, p0, LG7/h$b;->d:LH7/i;

    .line 68
    .line 69
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    new-instance p3, LG7/h$b$e;

    .line 78
    .line 79
    invoke-direct {p3, p0}, LG7/h$b$e;-><init>(LG7/h$b;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iput-object p2, p0, LG7/h$b;->e:LH7/i;

    .line 87
    .line 88
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    new-instance p3, LG7/h$b$c;

    .line 97
    .line 98
    invoke-direct {p3, p0}, LG7/h$b$c;-><init>(LG7/h$b;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iput-object p2, p0, LG7/h$b;->f:LH7/i;

    .line 106
    .line 107
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    new-instance p3, LG7/h$b$a;

    .line 116
    .line 117
    invoke-direct {p3, p0}, LG7/h$b$a;-><init>(LG7/h$b;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    iput-object p2, p0, LG7/h$b;->g:LH7/i;

    .line 125
    .line 126
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    new-instance p3, LG7/h$b$b;

    .line 135
    .line 136
    invoke-direct {p3, p0}, LG7/h$b$b;-><init>(LG7/h$b;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    iput-object p2, p0, LG7/h$b;->h:LH7/i;

    .line 144
    .line 145
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    new-instance p3, LG7/h$b$i;

    .line 154
    .line 155
    invoke-direct {p3, p0}, LG7/h$b$i;-><init>(LG7/h$b;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iput-object p2, p0, LG7/h$b;->i:LH7/i;

    .line 163
    .line 164
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    new-instance p3, LG7/h$b$g;

    .line 173
    .line 174
    invoke-direct {p3, p0}, LG7/h$b$g;-><init>(LG7/h$b;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    iput-object p2, p0, LG7/h$b;->j:LH7/i;

    .line 182
    .line 183
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    new-instance p3, LG7/h$b$h;

    .line 192
    .line 193
    invoke-direct {p3, p0}, LG7/h$b$h;-><init>(LG7/h$b;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    iput-object p2, p0, LG7/h$b;->k:LH7/i;

    .line 201
    .line 202
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    new-instance p3, LG7/h$b$f;

    .line 211
    .line 212
    invoke-direct {p3, p0, p1}, LG7/h$b$f;-><init>(LG7/h$b;LG7/h;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    iput-object p2, p0, LG7/h$b;->l:LH7/i;

    .line 220
    .line 221
    invoke-virtual {p1}, LG7/h;->p()LE7/m;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p2}, LE7/m;->h()LH7/n;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    new-instance p3, LG7/h$b$j;

    .line 230
    .line 231
    invoke-direct {p3, p0, p1}, LG7/h$b$j;-><init>(LG7/h$b;LG7/h;)V

    .line 232
    .line 233
    .line 234
    invoke-interface {p2, p3}, LH7/n;->a(LB6/a;)LH7/i;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    iput-object p1, p0, LG7/h$b;->m:LH7/i;

    .line 239
    .line 240
    return-void
.end method

.method public static final synthetic h(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->t()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->u()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic j(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->v()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->y()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->z()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->A()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->B()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->C()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->D()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/h$b;->E()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic r(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/h$b;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s(LG7/h$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/h$b;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->g:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public final B()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->h:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public final C()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/f0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->f:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public final D()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->d:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public final E()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->e:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public final F()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->j:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public final G()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Ljava/util/Collection<",
            "LR6/V;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->k:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public final H()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "LR6/f0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->i:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public a(Lq7/f;LZ6/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "LZ6/b;",
            ")",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LG7/h$b;->b()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-virtual {p0}, LG7/h$b;->F()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/util/Collection;

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_1
    return-object p1
.end method

.method public b()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->l:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    aget-object v1, v1, v2

    .line 8
    .line 9
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/Set;

    .line 14
    .line 15
    return-object v0
.end method

.method public c(Lq7/f;LZ6/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "LZ6/b;",
            ")",
            "Ljava/util/Collection<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LG7/h$b;->d()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-virtual {p0}, LG7/h$b;->G()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/util/Collection;

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_1
    return-object p1
.end method

.method public d()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->m:LH7/i;

    .line 2
    .line 3
    sget-object v1, LG7/h$b;->o:[LI6/k;

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    aget-object v1, v1, v2

    .line 8
    .line 9
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/Set;

    .line 14
    .line 15
    return-object v0
.end method

.method public e(Ljava/util/Collection;LB7/d;Lkotlin/jvm/functions/Function1;LZ6/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LR6/m;",
            ">;",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;",
            "LZ6/b;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kindFilter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "nameFilter"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "location"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object p4, LB7/d;->c:LB7/d$a;

    .line 22
    .line 23
    invoke-virtual {p4}, LB7/d$a;->i()I

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    invoke-virtual {p2, p4}, LB7/d;->a(I)Z

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    const-string v0, "getName(...)"

    .line 32
    .line 33
    if-eqz p4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, LG7/h$b;->B()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p4

    .line 39
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    :cond_0
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    move-object v2, v1

    .line 54
    check-cast v2, LR6/V;

    .line 55
    .line 56
    invoke-interface {v2}, LR6/J;->getName()Lq7/f;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    sget-object p4, LB7/d;->c:LB7/d$a;

    .line 80
    .line 81
    invoke-virtual {p4}, LB7/d$a;->d()I

    .line 82
    .line 83
    .line 84
    move-result p4

    .line 85
    invoke-virtual {p2, p4}, LB7/d;->a(I)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, LG7/h$b;->A()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    if-eqz p4, :cond_3

    .line 104
    .line 105
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    move-object v1, p4

    .line 110
    check-cast v1, LR6/a0;

    .line 111
    .line 112
    invoke-interface {v1}, LR6/J;->getName()Lq7/f;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_2

    .line 130
    .line 131
    invoke-interface {p1, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    return-void
.end method

.method public f()Ljava/util/Set;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->c:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LG7/h$b;->n:LG7/h;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ls7/q;

    .line 25
    .line 26
    invoke-virtual {v2}, LG7/h;->p()LE7/m;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, LE7/m;->g()Ln7/c;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v3, Ll7/r;

    .line 35
    .line 36
    invoke-virtual {v3}, Ll7/r;->X()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-static {v4, v3}, LE7/y;->b(Ln7/c;I)Lq7/f;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v1
.end method

.method public g(Lq7/f;)LR6/f0;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG7/h$b;->H()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LR6/f0;

    .line 15
    .line 16
    return-object p1
.end method

.method public final t()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->n:LG7/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LG7/h;->t()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lq7/f;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, LG7/h$b;->w(Lq7/f;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v1, v2}, Ln6/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v1
.end method

.method public final u()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->n:LG7/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LG7/h;->u()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lq7/f;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, LG7/h$b;->x(Lq7/f;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v1, v2}, Ln6/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v1
.end method

.method public final v()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LG7/h$b;->n:LG7/h;

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_2

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ls7/q;

    .line 25
    .line 26
    invoke-virtual {v1}, LG7/h;->p()LE7/m;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, LE7/m;->f()LE7/x;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v3, Ll7/i;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, LE7/x;->j(Ll7/i;)LR6/a0;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v3}, LG7/h;->x(LR6/a0;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v3, 0x0

    .line 48
    :goto_1
    if-eqz v3, :cond_0

    .line 49
    .line 50
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-object v2
.end method

.method public final w(Lq7/f;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            ")",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG7/h$b;->D()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LG7/h$b;->n:LG7/h;

    .line 6
    .line 7
    new-instance v2, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    move-object v4, v3

    .line 27
    check-cast v4, LR6/m;

    .line 28
    .line 29
    invoke-interface {v4}, LR6/J;->getName()Lq7/f;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-static {v4, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {v1, p1, v2}, LG7/h;->k(Lq7/f;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-interface {v2, v0, p1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method public final x(Lq7/f;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            ")",
            "Ljava/util/List<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG7/h$b;->E()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LG7/h$b;->n:LG7/h;

    .line 6
    .line 7
    new-instance v2, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    move-object v4, v3

    .line 27
    check-cast v4, LR6/m;

    .line 28
    .line 29
    invoke-interface {v4}, LR6/J;->getName()Lq7/f;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-static {v4, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {v1, p1, v2}, LG7/h;->l(Lq7/f;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-interface {v2, v0, p1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method public final y()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->b:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LG7/h$b;->n:LG7/h;

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ls7/q;

    .line 25
    .line 26
    invoke-virtual {v1}, LG7/h;->p()LE7/m;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, LE7/m;->f()LE7/x;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v3, Ll7/n;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, LE7/x;->l(Ll7/n;)LR6/V;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-object v2
.end method

.method public final z()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/f0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/h$b;->c:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LG7/h$b;->n:LG7/h;

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ls7/q;

    .line 25
    .line 26
    invoke-virtual {v1}, LG7/h;->p()LE7/m;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, LE7/m;->f()LE7/x;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v3, Ll7/r;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, LE7/x;->m(Ll7/r;)LR6/f0;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-object v2
.end method
