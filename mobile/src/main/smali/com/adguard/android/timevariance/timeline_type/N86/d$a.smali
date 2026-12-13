.class public final Lcom/adguard/android/timevariance/timeline_type/N86/d$a;
.super Ljava/lang/Object;
.source "FilterMetaJsonDto_N86_4509e61d.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/timevariance/timeline_type/N86/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lcom/adguard/android/timevariance/timeline_type/N86/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/timevariance/timeline_type/N86/d$a;",
        "LX3/a;",
        "Lcom/adguard/android/timevariance/timeline_type/N86/d;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/d;",
        "base_mobileRelease"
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
    invoke-direct {p0}, Lcom/adguard/android/timevariance/timeline_type/N86/d$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/timevariance/timeline_type/N86/d$a;->b(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/d;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "id"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    move v4, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v4, v2

    .line 25
    :goto_0
    const-string v1, "displayOrder"

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :cond_1
    move v5, v2

    .line 38
    const-string v1, "name"

    .line 39
    .line 40
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    const-string v1, "description"

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    const-string/jumbo v1, "version"

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, ""

    .line 58
    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    move-object v8, v2

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move-object v8, v1

    .line 64
    :goto_1
    sget-object v1, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;->Companion:Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;

    .line 65
    .line 66
    const-string v3, "group"

    .line 67
    .line 68
    invoke-interface {v0, v3}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v1, v3}, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;->a(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    const-string v1, "subscriptionUrl"

    .line 77
    .line 78
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    const-string v1, "homepage"

    .line 83
    .line 84
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-nez v1, :cond_3

    .line 89
    .line 90
    move-object v11, v2

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    move-object v11, v1

    .line 93
    :goto_2
    const-string v1, "lastTimeDownloaded"

    .line 94
    .line 95
    invoke-interface {v0, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v1

    .line 105
    new-instance v3, Ljava/util/Date;

    .line 106
    .line 107
    invoke-direct {v3, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 108
    .line 109
    .line 110
    move-object v13, v3

    .line 111
    goto :goto_3

    .line 112
    :cond_4
    const/4 v1, 0x0

    .line 113
    move-object v13, v1

    .line 114
    :goto_3
    const-string v1, "enabled"

    .line 115
    .line 116
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    const-string/jumbo v1, "trusted"

    .line 121
    .line 122
    .line 123
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 124
    .line 125
    .line 126
    move-result-object v15

    .line 127
    const-string v1, "tags"

    .line 128
    .line 129
    sget-object v2, Lcom/adguard/android/timevariance/timeline_type/N86/d$a$a;->e:Lcom/adguard/android/timevariance/timeline_type/N86/d$a$a;

    .line 130
    .line 131
    invoke-interface {v0, v1, v2}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_5

    .line 136
    .line 137
    invoke-static {v0}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    :goto_4
    move-object v12, v0

    .line 144
    goto :goto_5

    .line 145
    :cond_5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    goto :goto_4

    .line 150
    :goto_5
    new-instance v0, Lcom/adguard/android/timevariance/timeline_type/N86/d;

    .line 151
    .line 152
    move-object v3, v0

    .line 153
    invoke-direct/range {v3 .. v15}, Lcom/adguard/android/timevariance/timeline_type/N86/d;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 154
    .line 155
    .line 156
    return-object v0
.end method
