.class public final Lh1/a$a;
.super Ljava/lang/Object;
.source "Filter.kt"

# interfaces
.implements La3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La3/a<",
        "Lh1/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lh1/a$a;",
        "La3/a;",
        "Lh1/a;",
        "<init>",
        "()V",
        "Lf3/a;",
        "view",
        "b",
        "(Lf3/a;)Lh1/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lh1/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lf3/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh1/a$a;->b(Lf3/a;)Lh1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lf3/a;)Lh1/a;
    .locals 13

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "id"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lf3/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    move v3, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v3, v1

    .line 23
    :goto_0
    const-string v0, "displayOrder"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Lf3/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    move v4, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v4, v1

    .line 38
    :goto_1
    const-string v0, "name"

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v2, ""

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    move-object v5, v2

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move-object v5, v0

    .line 51
    :goto_2
    const-string v0, "description"

    .line 52
    .line 53
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    const-string/jumbo v0, "version"

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    move-object v7, v2

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    move-object v7, v0

    .line 69
    :goto_3
    const-string v0, "group"

    .line 70
    .line 71
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v8, 0x0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-static {}, Lcom/adguard/android/model/filter/FilterGroup;->values()[Lcom/adguard/android/model/filter/FilterGroup;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    array-length v10, v9

    .line 83
    :goto_4
    if-ge v1, v10, :cond_5

    .line 84
    .line 85
    aget-object v11, v9, v1

    .line 86
    .line 87
    invoke-virtual {v11}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v12

    .line 95
    if-eqz v12, :cond_4

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_5
    move-object v11, v8

    .line 102
    :goto_5
    const-string/jumbo v0, "subscriptionUrl"

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    const-string v0, "homepage"

    .line 110
    .line 111
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_6

    .line 116
    .line 117
    move-object v10, v2

    .line 118
    goto :goto_6

    .line 119
    :cond_6
    move-object v10, v0

    .line 120
    :goto_6
    const-string v0, "lastTimeDownloaded"

    .line 121
    .line 122
    invoke-interface {p1, v0}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_7

    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    new-instance v2, Ljava/util/Date;

    .line 133
    .line 134
    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 135
    .line 136
    .line 137
    move-object v12, v2

    .line 138
    goto :goto_7

    .line 139
    :cond_7
    move-object v12, v8

    .line 140
    :goto_7
    const-string/jumbo v0, "tags"

    .line 141
    .line 142
    .line 143
    sget-object v1, Lh1/a$a$a;->e:Lh1/a$a$a;

    .line 144
    .line 145
    invoke-interface {p1, v0, v1}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-eqz p1, :cond_8

    .line 150
    .line 151
    invoke-static {p1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_8
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    :goto_8
    new-instance v0, Lh1/a;

    .line 163
    .line 164
    move-object v2, v0

    .line 165
    move-object v8, v11

    .line 166
    move-object v11, p1

    .line 167
    invoke-direct/range {v2 .. v12}, Lh1/a;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V

    .line 168
    .line 169
    .line 170
    return-object v0
.end method
