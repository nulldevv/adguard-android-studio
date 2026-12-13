.class public final LT0/g$h0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->K0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lo3/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo3/i;",
        "it",
        "Le7/E;",
        "a",
        "(Lo3/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT0/g;

.field public final synthetic i:Lcom/adguard/android/management/protection/PauseDuration;


# direct methods
.method public constructor <init>(LT0/g;Lcom/adguard/android/management/protection/PauseDuration;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 2
    .line 3
    iput-object p2, p0, LT0/g$h0;->i:Lcom/adguard/android/management/protection/PauseDuration;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lo3/i;)V
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 7
    .line 8
    invoke-static {p1}, LT0/g;->C(LT0/g;)LT0/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v0, LT0/i$d;->Paused:LT0/i$d;

    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 21
    .line 22
    invoke-static {p1}, LT0/g;->a0(LT0/g;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    iget-object p1, p0, LT0/g$h0;->i:Lcom/adguard/android/management/protection/PauseDuration;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/adguard/android/management/protection/PauseDuration;->getMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    add-long/2addr v1, v3

    .line 36
    iget-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 37
    .line 38
    new-instance v3, LT0/i;

    .line 39
    .line 40
    invoke-direct {v3, v0}, LT0/i;-><init>(LT0/i$d;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, LT0/i$c$e;

    .line 44
    .line 45
    iget-object v4, p0, LT0/g$h0;->i:Lcom/adguard/android/management/protection/PauseDuration;

    .line 46
    .line 47
    invoke-direct {v0, v1, v2, v4}, LT0/i$c$e;-><init>(JLcom/adguard/android/management/protection/PauseDuration;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v0}, LT0/i;->i(LT0/i$c;)LT0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p1, v0}, LT0/g;->X(LT0/g;LT0/i;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 58
    .line 59
    invoke-static {p1}, LT0/g;->u(LT0/g;)Ln0/b;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1}, Ln0/b;->u8()Ln0/d;

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LT0/g$h0;->e:LT0/g;

    .line 67
    .line 68
    invoke-static {p1}, LT0/g;->x(LT0/g;)LT0/c;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, LT0/g$h0$a;

    .line 73
    .line 74
    iget-object v3, p0, LT0/g$h0;->e:LT0/g;

    .line 75
    .line 76
    invoke-direct {v0, v3}, LT0/g$h0$a;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1, v2, v0}, LT0/c;->h(JLt7/a;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo3/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$h0;->a(Lo3/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
