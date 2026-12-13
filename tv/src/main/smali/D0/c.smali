.class public final LD0/c;
.super LO2/c;
.source "PeriodicUpdatesManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD0/c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO2/c<",
        "LD0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00162\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "LD0/c;",
        "LO2/c;",
        "LD0/b;",
        "Landroid/content/Context;",
        "context",
        "Ls1/a;",
        "configurations",
        "Lp2/e;",
        "bus",
        "LU0/a;",
        "settingsManager",
        "LD0/a;",
        "jobFactory",
        "<init>",
        "(Landroid/content/Context;Ls1/a;Lp2/e;LU0/a;LD0/a;)V",
        "Lh3/b;",
        "event",
        "Lm6/E;",
        "k",
        "(Lh3/b;)V",
        "f",
        "LU0/a;",
        "g",
        "b",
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
.field public static final g:LD0/c$b;

.field public static final h:[LD0/b;

.field public static final i:[LD0/b;


# instance fields
.field public final f:LU0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LD0/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LD0/c$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LD0/c;->g:LD0/c$b;

    .line 8
    .line 9
    sget-object v0, LD0/b;->Filters:LD0/b;

    .line 10
    .line 11
    sget-object v1, LD0/b;->DnsFilters:LD0/b;

    .line 12
    .line 13
    sget-object v2, LD0/b;->Extension:LD0/b;

    .line 14
    .line 15
    sget-object v3, LD0/b;->Safebrowsing:LD0/b;

    .line 16
    .line 17
    filled-new-array {v0, v1, v2, v3}, [LD0/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LD0/c;->h:[LD0/b;

    .line 22
    .line 23
    sget-object v0, LD0/b;->ApplicationUpdate:LD0/b;

    .line 24
    .line 25
    sget-object v1, LD0/b;->CrLiteDbUpdate:LD0/b;

    .line 26
    .line 27
    filled-new-array {v0, v1}, [LD0/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LD0/c;->i:[LD0/b;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ls1/a;Lp2/e;LU0/a;LD0/a;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configurations"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bus"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "settingsManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "jobFactory"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2}, Ls1/a;->b()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-direct {p0, p1, p2, p5}, LO2/c;-><init>(Landroid/content/Context;Ljava/lang/String;LO2/b;)V

    .line 31
    .line 32
    .line 33
    iput-object p4, p0, LD0/c;->f:LU0/a;

    .line 34
    .line 35
    new-instance v5, LD0/c$a;

    .line 36
    .line 37
    invoke-direct {v5, p0}, LD0/c$a;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const-class p1, Lh3/b;

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x1

    .line 49
    move-object v0, p3

    .line 50
    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static final synthetic h()[LD0/b;
    .locals 1

    .line 1
    sget-object v0, LD0/c;->h:[LD0/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic i()[LD0/b;
    .locals 1

    .line 1
    sget-object v0, LD0/c;->i:[LD0/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic j(LD0/c;Lh3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LD0/c;->k(Lh3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final k(Lh3/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lh3/b;->a()Lh3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lo1/p;->AutoUpdatePeriod:Lo1/p;

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LD0/c;->f:LU0/a;

    .line 10
    .line 11
    invoke-interface {p1}, LU0/a;->B()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget-object p1, LD0/c;->i:[LD0/b;

    .line 18
    .line 19
    sget-object v0, LD0/c;->h:[LD0/b;

    .line 20
    .line 21
    invoke-static {p1, v0}, Ln6/i;->t([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, [LD0/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object p1, LD0/c;->i:[LD0/b;

    .line 29
    .line 30
    :goto_0
    array-length v0, p1

    .line 31
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, [LO2/a;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, LO2/c;->c([LO2/a;)V

    .line 38
    .line 39
    .line 40
    array-length v0, p1

    .line 41
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, [LO2/a;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LO2/c;->g([LO2/a;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :cond_1
    sget-object v0, Lo1/p;->AutoUpdateEnabled:Lo1/p;

    .line 53
    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, LD0/c;->f:LU0/a;

    .line 57
    .line 58
    invoke-interface {p1}, LU0/a;->B()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    sget-object p1, LD0/c;->h:[LD0/b;

    .line 65
    .line 66
    array-length v0, p1

    .line 67
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, [LO2/a;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, LO2/c;->g([LO2/a;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    sget-object p1, LD0/c;->h:[LD0/b;

    .line 78
    .line 79
    array-length v0, p1

    .line 80
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, [LO2/a;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, LO2/c;->c([LO2/a;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    sget-object v0, Lo1/p;->BrowsingSecurityRecommendedUpdateTime:Lo1/p;

    .line 91
    .line 92
    if-ne p1, v0, :cond_5

    .line 93
    .line 94
    iget-object p1, p0, LD0/c;->f:LU0/a;

    .line 95
    .line 96
    invoke-interface {p1}, LU0/a;->B()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-nez p1, :cond_4

    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    sget-object p1, LO2/c;->d:LO2/c$a;

    .line 104
    .line 105
    invoke-virtual {p1}, LO2/c$a;->a()LF2/n;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string v0, "Next recommended update time for Browsing Security has been changed"

    .line 110
    .line 111
    invoke-interface {p1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    sget-object p1, LD0/b;->Safebrowsing:LD0/b;

    .line 115
    .line 116
    filled-new-array {p1}, [LD0/b;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, [LO2/a;

    .line 121
    .line 122
    invoke-virtual {p0, v0}, LO2/c;->c([LO2/a;)V

    .line 123
    .line 124
    .line 125
    filled-new-array {p1}, [LD0/b;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, [LO2/a;

    .line 130
    .line 131
    invoke-virtual {p0, p1}, LO2/c;->g([LO2/a;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_5
    sget-object v0, Lo1/p;->CRLiteRecommendedUpdateTime:Lo1/p;

    .line 136
    .line 137
    if-ne p1, v0, :cond_6

    .line 138
    .line 139
    sget-object p1, LO2/c;->d:LO2/c$a;

    .line 140
    .line 141
    invoke-virtual {p1}, LO2/c$a;->a()LF2/n;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-string v0, "Next recommended update time for CRLite has been changed"

    .line 146
    .line 147
    invoke-interface {p1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sget-object p1, LD0/b;->CrLiteDbUpdate:LD0/b;

    .line 151
    .line 152
    filled-new-array {p1}, [LD0/b;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, [LO2/a;

    .line 157
    .line 158
    invoke-virtual {p0, v0}, LO2/c;->c([LO2/a;)V

    .line 159
    .line 160
    .line 161
    filled-new-array {p1}, [LD0/b;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    check-cast p1, [LO2/a;

    .line 166
    .line 167
    invoke-virtual {p0, p1}, LO2/c;->g([LO2/a;)V

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_1
    return-void
.end method
