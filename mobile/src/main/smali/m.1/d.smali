.class public final Lm/d;
.super Ljava/lang/Object;
.source "UpdatesAutomatableModule.kt"

# interfaces
.implements Lm/a$b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0019\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\"\u001a\u0004\u0008#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Lm/d;",
        "Lm/a$b;",
        "Landroid/content/Context;",
        "context",
        "Lk1/d;",
        "updateManager",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lm/b;",
        "automationManager",
        "Ly/c;",
        "dnsFilteringManager",
        "LC/d;",
        "extensionsManager",
        "<init>",
        "(Landroid/content/Context;Lk1/d;Lcom/adguard/android/management/filtering/a;Lm/b;Ly/c;LC/d;)V",
        "",
        "c",
        "()Ljava/lang/String;",
        "updateId",
        "Le7/E;",
        "d",
        "(Ljava/lang/String;)V",
        "a",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "b",
        "Lk1/d;",
        "getUpdateManager",
        "()Lk1/d;",
        "Lcom/adguard/android/management/filtering/a;",
        "getFilteringManager",
        "()Lcom/adguard/android/management/filtering/a;",
        "Lm/b;",
        "getAutomationManager",
        "()Lm/b;",
        "e",
        "Ly/c;",
        "getDnsFilteringManager",
        "()Ly/c;",
        "f",
        "LC/d;",
        "getExtensionsManager",
        "()LC/d;",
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
.field public final a:Landroid/content/Context;

.field public final b:Lk1/d;

.field public final c:Lcom/adguard/android/management/filtering/a;

.field public final d:Lm/b;

.field public final e:Ly/c;

.field public final f:LC/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lk1/d;Lcom/adguard/android/management/filtering/a;Lm/b;Ly/c;LC/d;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "updateManager"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "filteringManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "automationManager"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "dnsFilteringManager"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "extensionsManager"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lm/d;->a:Landroid/content/Context;

    .line 36
    .line 37
    iput-object p2, p0, Lm/d;->b:Lk1/d;

    .line 38
    .line 39
    iput-object p3, p0, Lm/d;->c:Lcom/adguard/android/management/filtering/a;

    .line 40
    .line 41
    iput-object p4, p0, Lm/d;->d:Lm/b;

    .line 42
    .line 43
    iput-object p5, p0, Lm/d;->e:Ly/c;

    .line 44
    .line 45
    iput-object p6, p0, Lm/d;->f:LC/d;

    .line 46
    .line 47
    const-string/jumbo p1, "update"

    .line 48
    .line 49
    .line 50
    invoke-interface {p4, p1, p0}, Lm/b;->K9(Ljava/lang/String;Lm/a;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lm/d;->b:Lk1/d;

    .line 2
    .line 3
    const-string v1, "dns-filters"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LM3/c;->a(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lm/d;->e:Ly/c;

    .line 13
    .line 14
    invoke-interface {v0}, Ly/c;->i3()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lm/d;->e:Ly/c;

    .line 21
    .line 22
    invoke-interface {v0}, Ly/c;->d2()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v1, v2

    .line 30
    :goto_0
    iget-object v0, p0, Lm/d;->b:Lk1/d;

    .line 31
    .line 32
    const-string v3, "filters"

    .line 33
    .line 34
    invoke-virtual {v0, v3}, LM3/c;->a(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-object v0, p0, Lm/d;->c:Lcom/adguard/android/management/filtering/a;

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->f8()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v3, v2

    .line 50
    :goto_1
    iget-object v0, p0, Lm/d;->b:Lk1/d;

    .line 51
    .line 52
    const-string/jumbo v4, "userscripts"

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v4}, LM3/c;->a(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lm/d;->f:LC/d;

    .line 62
    .line 63
    invoke-interface {v0}, LC/d;->V0()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    iget-object v0, p0, Lm/d;->f:LC/d;

    .line 70
    .line 71
    invoke-interface {v0}, LC/d;->z5()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    xor-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    move-object v4, v2

    .line 85
    :goto_2
    iget-object v0, p0, Lm/d;->b:Lk1/d;

    .line 86
    .line 87
    const-string v5, "safebrowsing"

    .line 88
    .line 89
    invoke-virtual {v0, v5}, LM3/c;->a(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    iget-object v0, p0, Lm/d;->c:Lcom/adguard/android/management/filtering/a;

    .line 96
    .line 97
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->j3()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_3
    move-object v5, v2

    .line 105
    :goto_3
    iget-object v0, p0, Lm/d;->b:Lk1/d;

    .line 106
    .line 107
    const-string v6, "application"

    .line 108
    .line 109
    invoke-virtual {v0, v6}, LM3/c;->a(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    move-object v2, v6

    .line 116
    :cond_4
    filled-new-array {v1, v3, v4, v5, v2}, [Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {v0}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_5

    .line 133
    .line 134
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p0, v2}, Lm/d;->d(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iget-object v1, p0, Lm/d;->a:Landroid/content/Context;

    .line 149
    .line 150
    if-eqz v0, :cond_6

    .line 151
    .line 152
    sget v0, Le/l;->W3:I

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_6
    sget v0, Le/l;->N3:I

    .line 156
    .line 157
    :goto_5
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    const-string v1, "getString(...)"

    .line 162
    .line 163
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-object v0
.end method

.method public final d(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lm/d;->b:Lk1/d;

    .line 8
    .line 9
    new-instance v2, Lm/d$a;

    .line 10
    .line 11
    invoke-direct {v2, v0}, Lm/d$a;-><init>(Ljava/util/concurrent/CountDownLatch;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1, v2}, LM3/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
