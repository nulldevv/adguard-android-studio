.class public final Lcom/adguard/android/timevariance/timeline_type/N86/f$a;
.super Ljava/lang/Object;
.source "Filter_N86_4509e61d.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/timevariance/timeline_type/N86/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lcom/adguard/android/timevariance/timeline_type/N86/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/timevariance/timeline_type/N86/f$a;",
        "LX3/a;",
        "Lcom/adguard/android/timevariance/timeline_type/N86/f;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/f;",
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
    invoke-direct {p0}, Lcom/adguard/android/timevariance/timeline_type/N86/f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/timevariance/timeline_type/N86/f$a;->b(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/f;
    .locals 13

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "id"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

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
    invoke-interface {p1, v0}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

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
    move-result v1

    .line 35
    :cond_1
    move v4, v1

    .line 36
    const-string v0, "name"

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, ""

    .line 43
    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    move-object v5, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v5, v0

    .line 49
    :goto_1
    const-string v0, "description"

    .line 50
    .line 51
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const-string/jumbo v0, "version"

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    move-object v7, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    move-object v7, v0

    .line 67
    :goto_2
    sget-object v0, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;->Companion:Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;

    .line 68
    .line 69
    const-string v2, "group"

    .line 70
    .line 71
    invoke-interface {p1, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;->a(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    const-string v0, "subscriptionUrl"

    .line 80
    .line 81
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    const-string v0, "homepage"

    .line 86
    .line 87
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-nez v0, :cond_4

    .line 92
    .line 93
    move-object v10, v1

    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move-object v10, v0

    .line 96
    :goto_3
    const-string v0, "lastTimeDownloaded"

    .line 97
    .line 98
    invoke-interface {p1, v0}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_5

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 105
    .line 106
    .line 107
    move-result-wide v0

    .line 108
    new-instance v2, Ljava/util/Date;

    .line 109
    .line 110
    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 111
    .line 112
    .line 113
    move-object v12, v2

    .line 114
    goto :goto_4

    .line 115
    :cond_5
    const/4 v0, 0x0

    .line 116
    move-object v12, v0

    .line 117
    :goto_4
    const-string v0, "tags"

    .line 118
    .line 119
    sget-object v1, Lcom/adguard/android/timevariance/timeline_type/N86/f$a$a;->e:Lcom/adguard/android/timevariance/timeline_type/N86/f$a$a;

    .line 120
    .line 121
    invoke-interface {p1, v0, v1}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_6

    .line 126
    .line 127
    invoke-static {p1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_6

    .line 132
    .line 133
    :goto_5
    move-object v11, p1

    .line 134
    goto :goto_6

    .line 135
    :cond_6
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    goto :goto_5

    .line 140
    :goto_6
    new-instance p1, Lcom/adguard/android/timevariance/timeline_type/N86/f;

    .line 141
    .line 142
    move-object v2, p1

    .line 143
    invoke-direct/range {v2 .. v12}, Lcom/adguard/android/timevariance/timeline_type/N86/f;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V

    .line 144
    .line 145
    .line 146
    return-object p1
.end method
