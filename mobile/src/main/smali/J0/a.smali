.class public final LJ0/a;
.super Ljava/lang/Object;
.source "PeriodicUpdateJobFactory.kt"

# interfaces
.implements LL3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ0/a$a;,
        LJ0/a$b;,
        LJ0/a$c;,
        LJ0/a$d;,
        LJ0/a$e;,
        LJ0/a$f;,
        LJ0/a$g;,
        LJ0/a$h;,
        LJ0/a$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LL3/b<",
        "LJ0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 #2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0008\u0019\u0018\u0016\u0013\u001f#$%B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u001bR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00158BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u0017\u00a8\u0006&"
    }
    d2 = {
        "LJ0/a;",
        "LL3/b;",
        "LJ0/b;",
        "La1/a;",
        "settingsManager",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lh/e;",
        "crLiteManager",
        "Lk1/d;",
        "updateManager",
        "LG0/c;",
        "notificationManager",
        "Ly2/j;",
        "notificationIntentFactory",
        "<init>",
        "(La1/a;Lcom/adguard/android/management/filtering/a;Lh/e;Lk1/d;LG0/c;Ly2/j;)V",
        "id",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "d",
        "(LJ0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "",
        "c",
        "()J",
        "b",
        "a",
        "La1/a;",
        "Lcom/adguard/android/management/filtering/a;",
        "Lh/e;",
        "Lk1/d;",
        "LJ0/a$a;",
        "e",
        "LJ0/a$a;",
        "appUpdateAssistant",
        "periodicInterval",
        "f",
        "g",
        "h",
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
.field public static final f:LJ0/a$c;

.field public static final g:LC3/n;


# instance fields
.field public final a:La1/a;

.field public final b:Lcom/adguard/android/management/filtering/a;

.field public final c:Lh/e;

.field public final d:Lk1/d;

.field public final e:LJ0/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ0/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ0/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ0/a;->f:LJ0/a$c;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LJ0/a;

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
    sput-object v0, LJ0/a;->g:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(La1/a;Lcom/adguard/android/management/filtering/a;Lh/e;Lk1/d;LG0/c;Ly2/j;)V
    .locals 1

    .line 1
    const-string v0, "settingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "filteringManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "crLiteManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string/jumbo v0, "updateManager"

    .line 17
    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "notificationManager"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "notificationIntentFactory"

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
    iput-object p1, p0, LJ0/a;->a:La1/a;

    .line 36
    .line 37
    iput-object p2, p0, LJ0/a;->b:Lcom/adguard/android/management/filtering/a;

    .line 38
    .line 39
    iput-object p3, p0, LJ0/a;->c:Lh/e;

    .line 40
    .line 41
    iput-object p4, p0, LJ0/a;->d:Lk1/d;

    .line 42
    .line 43
    new-instance p2, LJ0/a$a;

    .line 44
    .line 45
    invoke-direct {p2, p1, p5, p6}, LJ0/a$a;-><init>(La1/a;LG0/c;Ly2/j;)V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, LJ0/a;->e:LJ0/a$a;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LL3/a;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
    .locals 0

    .line 1
    check-cast p1, LJ0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LJ0/a;->d(LJ0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final b()J
    .locals 5

    .line 1
    iget-object v0, p0, LJ0/a;->c:Lh/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh/e;->N6()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    sget-object v2, LJ0/a;->g:LC3/n;

    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v4, "Recommended periodic interval for CRLite DB update is "

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v2, v3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-wide v0
.end method

.method public final c()J
    .locals 5

    .line 1
    iget-object v0, p0, LJ0/a;->b:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->Z2()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/32 v2, 0xdbba0

    .line 13
    .line 14
    .line 15
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    const-wide/32 v2, 0x1b7740

    .line 20
    .line 21
    .line 22
    cmp-long v2, v0, v2

    .line 23
    .line 24
    if-gez v2, :cond_0

    .line 25
    .line 26
    const-wide/32 v0, 0x1c61a0

    .line 27
    .line 28
    .line 29
    :cond_0
    sget-object v2, LJ0/a;->g:LC3/n;

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v4, "Recommended periodic interval for Safebrowsing update is "

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v2, v3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-wide v0
.end method

.method public d(LJ0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
    .locals 4

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LJ0/a$i;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    packed-switch p1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p1, Le7/l;

    .line 18
    .line 19
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :pswitch_0
    const/4 p1, 0x0

    .line 24
    goto :goto_0

    .line 25
    :pswitch_1
    new-instance p1, LJ0/a$d;

    .line 26
    .line 27
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 28
    .line 29
    invoke-virtual {p0}, LJ0/a;->b()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    invoke-direct {p1, v0, v1, v2}, LJ0/a$d;-><init>(Lk1/d;J)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_2
    new-instance p1, LJ0/a$h;

    .line 38
    .line 39
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 40
    .line 41
    invoke-virtual {p0}, LJ0/a;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-direct {p1, v0, v1, v2}, LJ0/a$h;-><init>(Lk1/d;J)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_3
    new-instance p1, LJ0/a$f;

    .line 50
    .line 51
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 52
    .line 53
    invoke-virtual {p0}, LJ0/a;->e()J

    .line 54
    .line 55
    .line 56
    move-result-wide v1

    .line 57
    invoke-direct {p1, v0, v1, v2}, LJ0/a$f;-><init>(Lk1/d;J)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_4
    new-instance p1, LJ0/a$e;

    .line 62
    .line 63
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 64
    .line 65
    invoke-virtual {p0}, LJ0/a;->e()J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    invoke-direct {p1, v0, v1, v2}, LJ0/a$e;-><init>(Lk1/d;J)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_5
    new-instance p1, LJ0/a$g;

    .line 74
    .line 75
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 76
    .line 77
    invoke-virtual {p0}, LJ0/a;->e()J

    .line 78
    .line 79
    .line 80
    move-result-wide v1

    .line 81
    invoke-direct {p1, v0, v1, v2}, LJ0/a$g;-><init>(Lk1/d;J)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_6
    new-instance p1, LJ0/a$b;

    .line 86
    .line 87
    iget-object v0, p0, LJ0/a;->d:Lk1/d;

    .line 88
    .line 89
    iget-object v1, p0, LJ0/a;->e:LJ0/a$a;

    .line 90
    .line 91
    invoke-virtual {p0}, LJ0/a;->e()J

    .line 92
    .line 93
    .line 94
    move-result-wide v2

    .line 95
    invoke-direct {p1, v0, v1, v2, v3}, LJ0/a$b;-><init>(Lk1/d;LJ0/a$a;J)V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-object p1

    .line 99
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()J
    .locals 4

    .line 1
    iget-object v0, p0, LJ0/a;->a:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->q2()Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/adguard/android/storage/AutoUpdatePeriod;->getHours()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    mul-int/lit16 v0, v0, 0xe10

    .line 12
    .line 13
    int-to-long v0, v0

    .line 14
    const-wide/16 v2, 0x3e8

    .line 15
    .line 16
    mul-long/2addr v0, v2

    .line 17
    return-wide v0
.end method
