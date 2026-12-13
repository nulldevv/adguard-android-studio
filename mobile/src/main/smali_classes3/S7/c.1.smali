.class public final LS7/c;
.super Ljava/lang/Object;
.source "AnnotationQualifiersFqNames.kt"


# static fields
.field public static final a:Li8/c;

.field public static final b:Li8/c;

.field public static final c:Li8/c;

.field public static final d:Li8/c;

.field public static final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS7/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Li8/c;",
            "LS7/r;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Li8/c;",
            "LS7/r;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Li8/c;

    .line 2
    .line 3
    const-string v1, "javax.annotation.meta.TypeQualifierNickname"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LS7/c;->a:Li8/c;

    .line 9
    .line 10
    new-instance v0, Li8/c;

    .line 11
    .line 12
    const-string v1, "javax.annotation.meta.TypeQualifier"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LS7/c;->b:Li8/c;

    .line 18
    .line 19
    new-instance v0, Li8/c;

    .line 20
    .line 21
    const-string v1, "javax.annotation.meta.TypeQualifierDefault"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LS7/c;->c:Li8/c;

    .line 27
    .line 28
    new-instance v0, Li8/c;

    .line 29
    .line 30
    const-string v1, "kotlin.annotations.jvm.UnderMigration"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LS7/c;->d:Li8/c;

    .line 36
    .line 37
    sget-object v0, LS7/b;->FIELD:LS7/b;

    .line 38
    .line 39
    sget-object v1, LS7/b;->METHOD_RETURN_TYPE:LS7/b;

    .line 40
    .line 41
    sget-object v2, LS7/b;->VALUE_PARAMETER:LS7/b;

    .line 42
    .line 43
    sget-object v3, LS7/b;->TYPE_PARAMETER_BOUNDS:LS7/b;

    .line 44
    .line 45
    sget-object v4, LS7/b;->TYPE_USE:LS7/b;

    .line 46
    .line 47
    filled-new-array {v0, v1, v2, v3, v4}, [LS7/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, LS7/c;->e:Ljava/util/List;

    .line 56
    .line 57
    invoke-static {}, LS7/C;->l()Li8/c;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v3, LS7/r;

    .line 62
    .line 63
    new-instance v4, La8/i;

    .line 64
    .line 65
    sget-object v5, La8/h;->NOT_NULL:La8/h;

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v7, 0x2

    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-direct {v4, v5, v6, v7, v8}, La8/i;-><init>(La8/h;ZILkotlin/jvm/internal/h;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v3, v4, v0, v6}, LS7/r;-><init>(La8/i;Ljava/util/Collection;Z)V

    .line 74
    .line 75
    .line 76
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {}, LS7/C;->i()Li8/c;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    new-instance v4, LS7/r;

    .line 85
    .line 86
    new-instance v9, La8/i;

    .line 87
    .line 88
    invoke-direct {v9, v5, v6, v7, v8}, La8/i;-><init>(La8/h;ZILkotlin/jvm/internal/h;)V

    .line 89
    .line 90
    .line 91
    invoke-direct {v4, v9, v0, v6}, LS7/r;-><init>(La8/i;Ljava/util/Collection;Z)V

    .line 92
    .line 93
    .line 94
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    filled-new-array {v1, v0}, [Le7/n;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sput-object v0, LS7/c;->f:Ljava/util/Map;

    .line 107
    .line 108
    new-instance v1, Li8/c;

    .line 109
    .line 110
    const-string v3, "javax.annotation.ParametersAreNullableByDefault"

    .line 111
    .line 112
    invoke-direct {v1, v3}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance v3, LS7/r;

    .line 116
    .line 117
    new-instance v10, La8/i;

    .line 118
    .line 119
    sget-object v4, La8/h;->NULLABLE:La8/h;

    .line 120
    .line 121
    invoke-direct {v10, v4, v6, v7, v8}, La8/i;-><init>(La8/h;ZILkotlin/jvm/internal/h;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    const/4 v13, 0x4

    .line 129
    const/4 v14, 0x0

    .line 130
    const/4 v12, 0x0

    .line 131
    move-object v9, v3

    .line 132
    invoke-direct/range {v9 .. v14}, LS7/r;-><init>(La8/i;Ljava/util/Collection;ZILkotlin/jvm/internal/h;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    new-instance v3, Li8/c;

    .line 140
    .line 141
    const-string v4, "javax.annotation.ParametersAreNonnullByDefault"

    .line 142
    .line 143
    invoke-direct {v3, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    new-instance v4, LS7/r;

    .line 147
    .line 148
    new-instance v10, La8/i;

    .line 149
    .line 150
    invoke-direct {v10, v5, v6, v7, v8}, La8/i;-><init>(La8/h;ZILkotlin/jvm/internal/h;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v11

    .line 157
    move-object v9, v4

    .line 158
    invoke-direct/range {v9 .. v14}, LS7/r;-><init>(La8/i;Ljava/util/Collection;ZILkotlin/jvm/internal/h;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    filled-new-array {v1, v2}, [Le7/n;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-static {v1}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v1, v0}, Lf7/L;->p(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    sput-object v0, LS7/c;->g:Ljava/util/Map;

    .line 178
    .line 179
    invoke-static {}, LS7/C;->f()Li8/c;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {}, LS7/C;->e()Li8/c;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    filled-new-array {v0, v1}, [Li8/c;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    sput-object v0, LS7/c;->h:Ljava/util/Set;

    .line 196
    .line 197
    return-void
.end method

.method public static final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Li8/c;",
            "LS7/r;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/c;->g:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/c;->h:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Li8/c;",
            "LS7/r;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/c;->f:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final d()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/c;->d:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final e()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/c;->c:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final f()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/c;->b:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final g()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/c;->a:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method
