.class public final LC0/a;
.super Ln4/a;
.source "Adaptation_N95.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LC0/a;",
        "Ln4/a;",
        "Ln4/g;",
        "adapterFactory",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Ln4/g;Landroid/content/Context;)V",
        "Ln4/b;",
        "a",
        "()Ln4/b;",
        "Le7/E;",
        "d",
        "()V",
        "Landroid/content/Context;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final d:Landroid/content/Context;


# direct methods
.method public constructor <init>(Ln4/g;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Ln4/a;-><init>(Ln4/g;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LC0/a;->d:Landroid/content/Context;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Ln4/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/a;->d()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 5
    .line 6
    return-object v0
.end method

.method public final d()V
    .locals 8

    .line 1
    new-instance v0, Lo4/c$a;

    .line 2
    .line 3
    const-string v1, "base"

    .line 4
    .line 5
    iget-object v2, p0, LC0/a;->d:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lo4/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ln4/a;->c()Ln4/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1, v0}, Ln4/g;->e(Lo4/c;)Lo4/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Le4/d;

    .line 19
    .line 20
    const-string v2, "ad_blocking_enabled"

    .line 21
    .line 22
    invoke-direct {v1, v2}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v1, v3

    .line 40
    :goto_0
    new-instance v4, Le4/d;

    .line 41
    .line 42
    const-string v5, "allow_list_enabled"

    .line 43
    .line 44
    invoke-direct {v4, v5}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v4, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move v4, v3

    .line 59
    :goto_1
    new-instance v6, Le4/d;

    .line 60
    .line 61
    const-string/jumbo v7, "user_filter_enabled"

    .line 62
    .line 63
    .line 64
    invoke-direct {v6, v7}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v6, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    move v2, v3

    .line 79
    :goto_2
    new-instance v6, Le4/d;

    .line 80
    .line 81
    invoke-direct {v6, v5}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    if-eqz v4, :cond_3

    .line 88
    .line 89
    move v4, v3

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    move v4, v5

    .line 92
    :goto_3
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-interface {v0, v6, v4}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 97
    .line 98
    .line 99
    new-instance v4, Le4/d;

    .line 100
    .line 101
    invoke-direct {v4, v7}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_4
    move v3, v5

    .line 110
    :goto_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v0, v4, v1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method
