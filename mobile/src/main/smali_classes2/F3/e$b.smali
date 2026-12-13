.class public final LF3/e$b;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "ConnectivityManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LF3/e$b;",
        "Landroid/net/ConnectivityManager$NetworkCallback;",
        "<init>",
        "(LF3/e;)V",
        "Landroid/net/Network;",
        "network",
        "Le7/E;",
        "onLost",
        "(Landroid/net/Network;)V",
        "onAvailable",
        "Landroid/net/NetworkCapabilities;",
        "networkCapabilities",
        "onCapabilitiesChanged",
        "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:LF3/e;


# direct methods
.method public constructor <init>(LF3/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF3/e$b;->a:LF3/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAvailable(Landroid/net/Network;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "network"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onAvailable(Landroid/net/Network;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, LF3/e;->c()LC3/n;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v4, "Network available: "

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v2, v3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v1, LF3/e$b;->a:LF3/e;

    .line 38
    .line 39
    invoke-static {v2}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    iget-object v14, v1, LF3/e$b;->a:LF3/e;

    .line 44
    .line 45
    monitor-enter v15

    .line 46
    :try_start_0
    new-instance v13, LF3/k;

    .line 47
    .line 48
    sget-object v4, LF3/j;->Connecting:LF3/j;

    .line 49
    .line 50
    sget-object v5, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 51
    .line 52
    invoke-static {v14}, LF3/e;->b(LF3/e;)LF3/i;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-static {v14}, LF3/e;->e(LF3/e;)Lm3/P;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    new-instance v12, LF3/e$b$a;

    .line 61
    .line 62
    invoke-direct {v12, v14}, LF3/e$b$a;-><init>(LF3/e;)V

    .line 63
    .line 64
    .line 65
    const/16 v16, 0xc0

    .line 66
    .line 67
    const/16 v17, 0x0

    .line 68
    .line 69
    const/4 v6, 0x0

    .line 70
    const/4 v9, 0x0

    .line 71
    const-wide/16 v10, 0x0

    .line 72
    .line 73
    move-object v2, v13

    .line 74
    move-object/from16 v3, p1

    .line 75
    .line 76
    move-object v0, v13

    .line 77
    move/from16 v13, v16

    .line 78
    .line 79
    move-object/from16 v16, v14

    .line 80
    .line 81
    move-object/from16 v14, v17

    .line 82
    .line 83
    invoke-direct/range {v2 .. v14}, LF3/k;-><init>(Ljava/lang/Object;LF3/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLF3/i;Lm3/P;IJLt7/a;ILkotlin/jvm/internal/h;)V

    .line 84
    .line 85
    .line 86
    const-wide/16 v2, 0xa

    .line 87
    .line 88
    invoke-virtual {v0, v2, v3}, LF3/k;->q(J)V

    .line 89
    .line 90
    .line 91
    invoke-static/range {v16 .. v16}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    monitor-exit v15

    .line 99
    return-void

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    monitor-exit v15

    .line 102
    throw v0
.end method

.method public onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 6

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "networkCapabilities"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LF3/e$b;->a:LF3/e;

    .line 12
    .line 13
    invoke-static {v0}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LF3/e$b;->a:LF3/e;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    invoke-static {v1}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v3, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    move-object v5, v4

    .line 44
    check-cast v5, LF3/k;

    .line 45
    .line 46
    invoke-virtual {v5}, LF3/k;->k()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-static {v5, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_0

    .line 55
    .line 56
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_4

    .line 62
    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_6

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, LF3/k;

    .line 77
    .line 78
    invoke-static {v1, p2}, LF3/e;->f(LF3/e;Landroid/net/NetworkCapabilities;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    invoke-virtual {v2, v3}, LF3/k;->p(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, LF3/k;->l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    sget-object v4, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 90
    .line 91
    if-ne v3, v4, :cond_3

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-virtual {p2, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_2

    .line 99
    .line 100
    sget-object v3, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Cellular:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_2
    sget-object v3, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 104
    .line 105
    :goto_2
    invoke-virtual {v2, v3}, LF3/k;->o(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    const/16 v3, 0x11

    .line 109
    .line 110
    invoke-virtual {p2, v3}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    invoke-virtual {v2}, LF3/k;->i()V

    .line 117
    .line 118
    .line 119
    sget-object v3, LF3/j;->Unavailable:LF3/j;

    .line 120
    .line 121
    invoke-virtual {v2, v3}, LF3/k;->n(LF3/j;)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    invoke-virtual {v2}, LF3/k;->j()LF3/j;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    sget-object v4, LF3/j;->Unavailable:LF3/j;

    .line 130
    .line 131
    if-ne v3, v4, :cond_5

    .line 132
    .line 133
    const-wide/16 v3, 0xa

    .line 134
    .line 135
    invoke-virtual {v2, v3, v4}, LF3/k;->q(J)V

    .line 136
    .line 137
    .line 138
    :cond_5
    :goto_3
    invoke-static {v1}, LF3/e;->h(LF3/e;)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    .line 144
    monitor-exit v0

    .line 145
    return-void

    .line 146
    :goto_4
    monitor-exit v0

    .line 147
    throw p1
.end method

.method public onLost(Landroid/net/Network;)V
    .locals 4

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onLost(Landroid/net/Network;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LF3/e;->c()LC3/n;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "Network lost: "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LF3/e$b;->a:LF3/e;

    .line 34
    .line 35
    invoke-static {v0}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, LF3/e$b;->a:LF3/e;

    .line 40
    .line 41
    monitor-enter v0

    .line 42
    :try_start_0
    invoke-static {v1}, LF3/e;->d(LF3/e;)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    new-instance v3, LF3/e$b$b;

    .line 47
    .line 48
    invoke-direct {v3, p1}, LF3/e$b$b;-><init>(Landroid/net/Network;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v3}, Lf7/q;->I(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    invoke-static {v1}, LF3/e;->h(LF3/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    :goto_0
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_1
    monitor-exit v0

    .line 66
    throw p1
.end method
