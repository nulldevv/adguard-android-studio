.class public final Ly0/a;
.super Lq3/a;
.source "Adaptation_N96.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly0/a$a;,
        Ly0/a$b;,
        Ly0/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0018\u0000 \u00132\u00020\u0001:\u0003\u0007!\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u000b2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010 \u00a8\u0006#"
    }
    d2 = {
        "Ly0/a;",
        "Lq3/a;",
        "Lm0/a;",
        "appAdapterFactory",
        "<init>",
        "(Lm0/a;)V",
        "Lq3/b;",
        "a",
        "()Lq3/b;",
        "Lcom/adguard/flm/FlmAdapter;",
        "target",
        "",
        "Ly0/a$b;",
        "filtersList",
        "Ly0/a$c;",
        "metaList",
        "",
        "standard",
        "Lm6/E;",
        "e",
        "(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V",
        "",
        "key",
        "label",
        "h",
        "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V",
        "d",
        "()V",
        "json",
        "g",
        "(Ljava/lang/String;)Ljava/util/List;",
        "f",
        "Lm0/a;",
        "b",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Ly0/a$a;

.field public static final f:LF2/n;


# instance fields
.field public final d:Lm0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly0/a;->e:Ly0/a$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Ly0/a;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ly0/a;->f:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lm0/a;)V
    .locals 1

    .line 1
    const-string v0, "appAdapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lq3/a;-><init>(Lq3/g;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ly0/a;->d:Lm0/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lq3/b;
    .locals 9

    .line 1
    iget-object v0, p0, Ly0/a;->d:Lm0/a;

    .line 2
    .line 3
    const-string v1, "base"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lm0/a;->b(Ljava/lang/String;)Lr3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lh3/d;

    .line 10
    .line 11
    const-string v2, "filters_list_meta"

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, Ly0/a;->g(Ljava/lang/String;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v3, Lh3/d;

    .line 26
    .line 27
    const-string v4, "filters_list"

    .line 28
    .line 29
    invoke-direct {v3, v4}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v3, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p0, v3}, Ly0/a;->f(Ljava/lang/String;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, Lh3/d;

    .line 41
    .line 42
    const-string v5, "dns_filters_meta"

    .line 43
    .line 44
    invoke-direct {v4, v5}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v4, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {p0, v4}, Ly0/a;->g(Ljava/lang/String;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    new-instance v5, Lh3/d;

    .line 56
    .line 57
    const-string v6, "dns_filters_list"

    .line 58
    .line 59
    invoke-direct {v5, v6}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v5, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Ly0/a;->f(Ljava/lang/String;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    const/4 v6, 0x1

    .line 75
    xor-int/2addr v5, v6

    .line 76
    if-nez v5, :cond_1

    .line 77
    .line 78
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    xor-int/2addr v5, v6

    .line 83
    if-eqz v5, :cond_0

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    sget-object v0, Ly0/a;->f:LF2/n;

    .line 87
    .line 88
    const-string v1, "No old filter data to migrate"

    .line 89
    .line 90
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ly0/a;->d()V

    .line 94
    .line 95
    .line 96
    sget-object v0, Lq3/b$a;->a:Lq3/b$a;

    .line 97
    .line 98
    return-object v0

    .line 99
    :cond_1
    :goto_0
    iget-object v5, p0, Ly0/a;->d:Lm0/a;

    .line 100
    .line 101
    sget-object v7, Lm0/f;->Filters:Lm0/f;

    .line 102
    .line 103
    invoke-interface {v5, v7}, Lm0/a;->e(Lm0/f;)Lk2/d;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const/4 v7, 0x0

    .line 108
    if-eqz v5, :cond_2

    .line 109
    .line 110
    :try_start_0
    invoke-virtual {v5}, Lk2/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-interface {v8}, Lcom/adguard/flm/FlmAdapter;->pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5}, Lk2/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {p0, v8, v3, v1, v6}, Ly0/a;->e(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5}, Lk2/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {p0, v3, v0, v4, v7}, Ly0/a;->e(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5}, Lk2/d;->close()V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    invoke-virtual {v5}, Lk2/d;->close()V

    .line 137
    .line 138
    .line 139
    throw v0

    .line 140
    :cond_2
    :goto_1
    iget-object v0, p0, Ly0/a;->d:Lm0/a;

    .line 141
    .line 142
    sget-object v3, Lm0/f;->DnsFilters:Lm0/f;

    .line 143
    .line 144
    invoke-interface {v0, v3}, Lm0/a;->e(Lm0/f;)Lk2/d;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_3

    .line 149
    .line 150
    :try_start_1
    invoke-virtual {v0}, Lk2/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-interface {v3}, Lcom/adguard/flm/FlmAdapter;->pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Lk2/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-static {v5}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    const/4 v8, 0x2

    .line 170
    invoke-static {v3, v5, v7, v8, v2}, Lcom/adguard/flm/FlmAdapter$DefaultImpls;->forceUpdateFiltersByIds$default(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;IILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, Lk2/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-static {v3}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-interface {v2, v3, v6}, Lcom/adguard/flm/FlmAdapter;->enableFilterLists(Ljava/util/List;Z)Ljava/lang/Long;

    .line 186
    .line 187
    .line 188
    sget-object v2, Ly0/a;->f:LF2/n;

    .line 189
    .line 190
    const-string v3, "DNS preset filter initialized with rules"

    .line 191
    .line 192
    invoke-interface {v2, v3}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Lk2/d;->close()V

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :catchall_1
    move-exception v1

    .line 200
    invoke-virtual {v0}, Lk2/d;->close()V

    .line 201
    .line 202
    .line 203
    throw v1

    .line 204
    :cond_3
    :goto_2
    const-string v0, "enabled_ids"

    .line 205
    .line 206
    const-string/jumbo v2, "standard"

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v1, v0, v2}, Ly0/a;->h(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    const-string v0, "dns_enabled_ids"

    .line 213
    .line 214
    const-string v1, "DNS"

    .line 215
    .line 216
    invoke-virtual {p0, v4, v0, v1}, Ly0/a;->h(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Ly0/a;->d()V

    .line 220
    .line 221
    .line 222
    sget-object v0, Lq3/b$a;->a:Lq3/b$a;

    .line 223
    .line 224
    return-object v0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly0/a;->d:Lm0/a;

    .line 2
    .line 3
    const-string v1, "flm_bootstrap"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lm0/a;->b(Ljava/lang/String;)Lr3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lh3/d;

    .line 10
    .line 11
    const-string v2, "initialized"

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final e(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/flm/FlmAdapter;",
            "Ljava/util/List<",
            "Ly0/a$b;",
            ">;",
            "Ljava/util/List<",
            "Ly0/a$c;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface/range {p3 .. p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    move-object v3, v2

    .line 21
    check-cast v3, Ly0/a$c;

    .line 22
    .line 23
    invoke-virtual {v3}, Ly0/a$c;->b()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/16 v4, 0x2710

    .line 28
    .line 29
    if-lt v3, v4, :cond_0

    .line 30
    .line 31
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    const/16 v1, 0xa

    .line 43
    .line 44
    move-object/from16 v2, p2

    .line 45
    .line 46
    invoke-static {v2, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-static {v1}, Ln6/L;->d(I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/16 v3, 0x10

    .line 55
    .line 56
    invoke-static {v1, v3}, LH6/l;->c(II)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    invoke-direct {v3, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    move-object v4, v2

    .line 80
    check-cast v4, Ly0/a$b;

    .line 81
    .line 82
    invoke-virtual {v4}, Ly0/a$b;->b()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    move-object/from16 v2, p0

    .line 95
    .line 96
    iget-object v1, v2, Ly0/a;->d:Lm0/a;

    .line 97
    .line 98
    invoke-interface {v1}, Lq3/g;->d()Lo3/a;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-interface {v1}, Lo3/a;->q()Lo3/c;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    const-string v5, "files"

    .line 107
    .line 108
    invoke-interface {v4, v5}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    if-eqz p4, :cond_4

    .line 113
    .line 114
    const-string v5, "filters"

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    const-string v5, "dns_filters"

    .line 118
    .line 119
    :goto_2
    invoke-interface {v4, v5}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_f

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast v5, Ly0/a$c;

    .line 138
    .line 139
    invoke-virtual {v5}, Ly0/a$c;->b()I

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    check-cast v6, Ly0/a$b;

    .line 152
    .line 153
    invoke-virtual {v5}, Ly0/a$c;->b()I

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    new-instance v8, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v9, "filter_"

    .line 163
    .line 164
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v7, ".txt"

    .line 171
    .line 172
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-interface {v4, v7}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-interface {v1, v7}, Lo3/a;->g(Lo3/c;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    const/4 v8, 0x0

    .line 188
    if-eqz v6, :cond_5

    .line 189
    .line 190
    invoke-virtual {v6}, Ly0/a$b;->d()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    goto :goto_4

    .line 195
    :cond_5
    move-object v9, v8

    .line 196
    :goto_4
    const-string v10, ""

    .line 197
    .line 198
    if-nez v9, :cond_6

    .line 199
    .line 200
    move-object v12, v10

    .line 201
    goto :goto_5

    .line 202
    :cond_6
    move-object v12, v9

    .line 203
    :goto_5
    if-eqz v7, :cond_7

    .line 204
    .line 205
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 206
    .line 207
    .line 208
    move-result v9

    .line 209
    if-nez v9, :cond_9

    .line 210
    .line 211
    :cond_7
    invoke-static {v12}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v9

    .line 215
    if-eqz v9, :cond_8

    .line 216
    .line 217
    sget-object v6, Ly0/a;->f:LF2/n;

    .line 218
    .line 219
    invoke-virtual {v5}, Ly0/a$c;->b()I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    new-instance v7, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v8, "Skipping custom filter id="

    .line 229
    .line 230
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v5, ": neither rules on disk nor a subscription URL"

    .line 237
    .line 238
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-interface {v6, v5}, LF2/n;->warn(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_8
    sget-object v9, Ly0/a;->f:LF2/n;

    .line 250
    .line 251
    invoke-virtual {v5}, Ly0/a$c;->b()I

    .line 252
    .line 253
    .line 254
    move-result v11

    .line 255
    new-instance v13, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    .line 259
    .line 260
    const-string v14, "Custom filter id="

    .line 261
    .line 262
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v11, " has no rules on disk, keeping it by its subscription URL"

    .line 269
    .line 270
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    invoke-interface {v9, v11}, LF2/n;->warn(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    :cond_9
    invoke-virtual {v5}, Ly0/a$c;->a()Z

    .line 281
    .line 282
    .line 283
    move-result v15

    .line 284
    invoke-virtual {v5}, Ly0/a$c;->c()Z

    .line 285
    .line 286
    .line 287
    move-result v16

    .line 288
    if-nez v7, :cond_a

    .line 289
    .line 290
    move-object/from16 v17, v10

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_a
    move-object/from16 v17, v7

    .line 294
    .line 295
    :goto_6
    if-eqz v6, :cond_b

    .line 296
    .line 297
    invoke-virtual {v6}, Ly0/a$b;->c()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v7

    .line 301
    move-object/from16 v18, v7

    .line 302
    .line 303
    goto :goto_7

    .line 304
    :cond_b
    move-object/from16 v18, v8

    .line 305
    .line 306
    :goto_7
    if-eqz v6, :cond_c

    .line 307
    .line 308
    invoke-virtual {v6}, Ly0/a$b;->a()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    move-object/from16 v19, v7

    .line 313
    .line 314
    goto :goto_8

    .line 315
    :cond_c
    move-object/from16 v19, v8

    .line 316
    .line 317
    :goto_8
    const-wide/16 v13, 0x0

    .line 318
    .line 319
    move-object/from16 v11, p1

    .line 320
    .line 321
    invoke-interface/range {v11 .. v19}, Lcom/adguard/flm/FlmAdapter;->installCustomFilterFromString(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 322
    .line 323
    .line 324
    sget-object v7, Ly0/a;->f:LF2/n;

    .line 325
    .line 326
    if-eqz p4, :cond_d

    .line 327
    .line 328
    const-string v9, "CL"

    .line 329
    .line 330
    goto :goto_9

    .line 331
    :cond_d
    const-string v9, "DNS"

    .line 332
    .line 333
    :goto_9
    invoke-virtual {v5}, Ly0/a$c;->b()I

    .line 334
    .line 335
    .line 336
    move-result v5

    .line 337
    if-eqz v6, :cond_e

    .line 338
    .line 339
    invoke-virtual {v6}, Ly0/a$b;->c()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    :cond_e
    new-instance v6, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    const-string v10, "Migrated custom "

    .line 349
    .line 350
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    const-string v9, " filter id="

    .line 357
    .line 358
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    const-string v5, " name="

    .line 365
    .line 366
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    invoke-interface {v7, v5}, LF2/n;->info(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    goto/16 :goto_3

    .line 380
    .line 381
    :cond_f
    return-void
.end method

.method public final f(Ljava/lang/String;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ly0/a$b;",
            ">;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "subscriptionUrl"

    .line 2
    .line 3
    .line 4
    const-string v1, "description"

    .line 5
    .line 6
    const-string v2, "name"

    .line 7
    .line 8
    if-eqz p1, :cond_9

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    goto/16 :goto_6

    .line 17
    .line 18
    :cond_0
    :try_start_0
    new-instance v3, Lorg/json/JSONArray;

    .line 19
    .line 20
    invoke-direct {v3, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v4, p1}, LH6/l;->o(II)LH6/h;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v4, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_6

    .line 46
    .line 47
    move-object v5, p1

    .line 48
    check-cast v5, Ln6/I;

    .line 49
    .line 50
    invoke-virtual {v5}, Ln6/I;->nextInt()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    const/4 v6, 0x0

    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v7, Ly0/a$b;

    .line 66
    .line 67
    const-string v8, "id"

    .line 68
    .line 69
    const/4 v9, -0x1

    .line 70
    invoke-virtual {v5, v8, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_3

    .line 79
    .line 80
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-nez v9, :cond_3

    .line 85
    .line 86
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    goto :goto_1

    .line 91
    :catch_0
    move-exception p1

    .line 92
    goto :goto_5

    .line 93
    :cond_3
    move-object v9, v6

    .line 94
    :goto_1
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-eqz v10, :cond_4

    .line 99
    .line 100
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-nez v10, :cond_4

    .line 105
    .line 106
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    move-object v10, v6

    .line 112
    :goto_2
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    if-eqz v11, :cond_5

    .line 117
    .line 118
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v11

    .line 122
    if-nez v11, :cond_5

    .line 123
    .line 124
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    :cond_5
    invoke-direct {v7, v8, v9, v10, v6}, Ly0/a$b;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    move-object v6, v7

    .line 132
    :goto_3
    if-eqz v6, :cond_1

    .line 133
    .line 134
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_6
    new-instance p1, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :cond_7
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_8

    .line 152
    .line 153
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    move-object v2, v1

    .line 158
    check-cast v2, Ly0/a$b;

    .line 159
    .line 160
    invoke-virtual {v2}, Ly0/a$b;->b()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-ltz v2, :cond_7

    .line 165
    .line 166
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 167
    .line 168
    .line 169
    goto :goto_4

    .line 170
    :goto_5
    sget-object v0, Ly0/a;->f:LF2/n;

    .line 171
    .line 172
    const-string v1, "Failed to parse filters list JSON"

    .line 173
    .line 174
    invoke-interface {v0, v1, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    :cond_8
    return-object p1

    .line 182
    :cond_9
    :goto_6
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    return-object p1
.end method

.method public final g(Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ly0/a$c;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v1, p1}, LH6/l;->o(II)LH6/h;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    move-object v3, p1

    .line 41
    check-cast v3, Ln6/I;

    .line 42
    .line 43
    invoke-virtual {v3}, Ln6/I;->nextInt()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance v4, Ly0/a$c;

    .line 59
    .line 60
    const-string v5, "id"

    .line 61
    .line 62
    const/4 v6, -0x1

    .line 63
    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const-string v6, "enabled"

    .line 68
    .line 69
    invoke-virtual {v3, v6, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    const-string/jumbo v7, "trusted"

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-direct {v4, v5, v6, v3}, Ly0/a$c;-><init>(IZZ)V

    .line 81
    .line 82
    .line 83
    move-object v3, v4

    .line 84
    :goto_1
    if-eqz v3, :cond_1

    .line 85
    .line 86
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception p1

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    new-instance p1, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    move-object v2, v1

    .line 112
    check-cast v2, Ly0/a$c;

    .line 113
    .line 114
    invoke-virtual {v2}, Ly0/a$c;->b()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-ltz v2, :cond_4

    .line 119
    .line 120
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :goto_3
    sget-object v0, Ly0/a;->f:LF2/n;

    .line 125
    .line 126
    const-string v1, "Failed to parse filter meta JSON"

    .line 127
    .line 128
    invoke-interface {v0, v1, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    :cond_5
    return-object p1

    .line 136
    :cond_6
    :goto_4
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    return-object p1
.end method

.method public final h(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly0/a$c;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    move-object v2, v1

    .line 21
    check-cast v2, Ly0/a$c;

    .line 22
    .line 23
    invoke-virtual {v2}, Ly0/a$c;->b()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x1

    .line 28
    if-gt v4, v3, :cond_0

    .line 29
    .line 30
    const/16 v4, 0x2710

    .line 31
    .line 32
    if-ge v3, v4, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2}, Ly0/a$c;->a()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 45
    .line 46
    const/16 v1, 0xa

    .line 47
    .line 48
    invoke-static {v0, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ly0/a$c;

    .line 70
    .line 71
    invoke-virtual {v1}, Ly0/a$c;->b()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    invoke-static {p1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    sget-object v0, Ly0/a;->f:LF2/n;

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v3, "Staging "

    .line 106
    .line 107
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, " enabled "

    .line 114
    .line 115
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string p3, " preset filter IDs"

    .line 122
    .line 123
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    invoke-interface {v0, p3}, LF2/n;->info(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object p3, p0, Ly0/a;->d:Lm0/a;

    .line 134
    .line 135
    const-string v0, "flm_staged_filter_states"

    .line 136
    .line 137
    invoke-interface {p3, v0}, Lm0/a;->b(Ljava/lang/String;)Lr3/b;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    new-instance v0, Lh3/d;

    .line 142
    .line 143
    invoke-direct {v0, p2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p3, v0, p1}, Lr3/b;->f(Lh3/c;Ljava/util/Set;)V

    .line 147
    .line 148
    .line 149
    return-void
.end method
