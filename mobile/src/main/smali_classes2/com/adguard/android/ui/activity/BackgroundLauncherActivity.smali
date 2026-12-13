.class public final Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;
.super LN1/t;
.source "BackgroundLauncherActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0008\u001a\u0004\u0008\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0008\u001a\u0004\u0008\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0008\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;",
        "LN1/t;",
        "<init>",
        "()V",
        "Le7/E;",
        "N",
        "LT0/g;",
        "v",
        "Le7/g;",
        "O",
        "()LT0/g;",
        "protectionManager",
        "LY0/c;",
        "w",
        "P",
        "()LY0/c;",
        "protectionSettingsManager",
        "Lm3/e;",
        "x",
        "B",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "y",
        "Q",
        "()Lm3/N;",
        "threading",
        "z",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final A:LC3/n;

.field public static final z:Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$a;


# instance fields
.field public final v:Le7/g;

.field public final w:Le7/g;

.field public final x:Le7/g;

.field public final y:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->z:Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->A:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "background-launcher"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LN1/t;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$c;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$c;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->v:Le7/g;

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$d;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->w:Le7/g;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$e;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$e;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->x:Le7/g;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$f;

    .line 43
    .line 44
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$f;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->y:Le7/g;

    .line 52
    .line 53
    return-void
.end method

.method private final B()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->x:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method private final Q()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->y:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public N()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, "START_PROTECTION_FROM_NOTIFICATION"

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    sget-object v2, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->A:LC3/n;

    .line 18
    .line 19
    const-string v3, "Processing notification Connect button tap"

    .line 20
    .line 21
    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "START_PROTECTION_FROM_TILE"

    .line 30
    .line 31
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    sget-object v2, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->A:LC3/n;

    .line 38
    .line 39
    const-string v3, "Processing Quick Settings tile tap"

    .line 40
    .line 41
    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->P()LY0/c;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    sget-object v3, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 53
    .line 54
    if-ne v2, v3, :cond_1

    .line 55
    .line 56
    sget-object v2, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 57
    .line 58
    invoke-virtual {v2, v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->o(Landroid/content/Context;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_1

    .line 63
    .line 64
    move v2, v1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v2, v4

    .line 67
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->O()LT0/g;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v5, LC5/c;

    .line 72
    .line 73
    invoke-direct {v5, v0}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v5}, LT0/g;->a(LC5/c;)V

    .line 77
    .line 78
    .line 79
    if-nez v2, :cond_2

    .line 80
    .line 81
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finish()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_2
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->B()Lm3/e;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->Q()Lm3/N;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v2}, Lm3/N;->getBackground()Lm3/P;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const-class v2, LT0/j;

    .line 98
    .line 99
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-class v3, LT0/i;

    .line 104
    .line 105
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    const/4 v5, 0x2

    .line 110
    new-array v10, v5, [Lkotlin/reflect/KClass;

    .line 111
    .line 112
    aput-object v2, v10, v4

    .line 113
    .line 114
    aput-object v3, v10, v1

    .line 115
    .line 116
    sget-object v14, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$b;->e:Lcom/adguard/android/ui/activity/BackgroundLauncherActivity$b;

    .line 117
    .line 118
    const/16 v16, 0x170

    .line 119
    .line 120
    const/16 v17, 0x0

    .line 121
    .line 122
    const-wide/16 v8, 0x2710

    .line 123
    .line 124
    const/4 v11, 0x0

    .line 125
    const/4 v12, 0x0

    .line 126
    const/4 v13, 0x0

    .line 127
    const/4 v15, 0x0

    .line 128
    invoke-static/range {v6 .. v17}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finish()V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_3
    sget-object v1, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->A:LC3/n;

    .line 136
    .line 137
    const-string v2, "Unknown launch source"

    .line 138
    .line 139
    invoke-interface {v1, v2}, LC3/n;->warn(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finish()V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public final O()LT0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->v:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LT0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final P()LY0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;->w:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LY0/c;

    .line 8
    .line 9
    return-object v0
.end method
