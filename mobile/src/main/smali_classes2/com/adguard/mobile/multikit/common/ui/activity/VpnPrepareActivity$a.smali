.class public final Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;
.super Ljava/lang/Object;
.source "VpnPrepareActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lm3/e;",
        "bus",
        "Le7/E;",
        "a",
        "(Landroid/content/Context;Lm3/e;)V",
        "LC3/a;",
        "LOG",
        "LC3/a;",
        "common_release"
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
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;Lm3/e;)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    const-string v1, "context"

    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "bus"

    .line 10
    .line 11
    move-object/from16 v2, p2

    .line 12
    .line 13
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lv3/d;->a:Lv3/d;

    .line 17
    .line 18
    const-class v3, Lm3/N;

    .line 19
    .line 20
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v14, 0x0

    .line 25
    invoke-virtual {v1, v3, v14}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lm3/N;

    .line 30
    .line 31
    invoke-interface {v1}, Lm3/N;->a()Lm3/L;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3}, Lm3/L;->c()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_4

    .line 40
    .line 41
    invoke-interface {v1}, Lm3/N;->getBackground()Lm3/P;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    const-class v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 46
    .line 47
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v4, 0x1

    .line 52
    new-array v6, v4, [Lkotlin/reflect/KClass;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    aput-object v1, v6, v4

    .line 56
    .line 57
    new-instance v11, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a$a;

    .line 58
    .line 59
    invoke-direct {v11, v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a$a;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    const/16 v12, 0xf0

    .line 63
    .line 64
    const/4 v13, 0x0

    .line 65
    const-wide/16 v4, 0x7530

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    move-object/from16 v2, p2

    .line 72
    .line 73
    invoke-static/range {v2 .. v13}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 78
    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;->a()Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    goto :goto_0

    .line 86
    :catchall_0
    move-exception v0

    .line 87
    goto :goto_2

    .line 88
    :cond_0
    move-object v0, v14

    .line 89
    :goto_0
    instance-of v1, v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;

    .line 90
    .line 91
    if-eqz v1, :cond_1

    .line 92
    .line 93
    invoke-static {}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->n()LC3/a;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-string v1, "User has allowed the creation of a VPN connection."

    .line 98
    .line 99
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    monitor-exit p0

    .line 103
    return-void

    .line 104
    :cond_1
    :try_start_1
    instance-of v1, v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$c;

    .line 105
    .line 106
    if-nez v1, :cond_3

    .line 107
    .line 108
    instance-of v1, v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;

    .line 109
    .line 110
    if-eqz v1, :cond_2

    .line 111
    .line 112
    invoke-static {}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->n()LC3/a;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v2, "An error occurred while creating the dialog"

    .line 117
    .line 118
    move-object v3, v0

    .line 119
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;

    .line 120
    .line 121
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;->a()Ljava/lang/Exception;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v1, v2, v3}, LC3/a;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;->a()Ljava/lang/Exception;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    goto :goto_1

    .line 135
    :cond_2
    invoke-static {}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->n()LC3/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "The dialog did not return any result"

    .line 140
    .line 141
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_3
    invoke-static {}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->n()LC3/a;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v1, "User didn\'t allow the creation of a VPN connection."

    .line 150
    .line 151
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :goto_1
    new-instance v0, LV4/a;

    .line 155
    .line 156
    invoke-direct {v0, v14}, LV4/a;-><init>(Ljava/lang/Exception;)V

    .line 157
    .line 158
    .line 159
    throw v0

    .line 160
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    const-string v1, "This method cannot be called from the UI thread"

    .line 163
    .line 164
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    :goto_2
    monitor-exit p0

    .line 169
    throw v0
.end method
