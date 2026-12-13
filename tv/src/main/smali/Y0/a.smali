.class public final LY0/a;
.super Ljava/lang/Object;
.source "PeriodicStatisticsMergeJobFactory.kt"

# interfaces
.implements LO2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY0/a$a;,
        LY0/a$b;,
        LY0/a$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LO2/b<",
        "LY0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000b\tB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LY0/a;",
        "LO2/b;",
        "LY0/b;",
        "LW0/d;",
        "statisticsManager",
        "<init>",
        "(LW0/d;)V",
        "id",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "b",
        "(LY0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "a",
        "LW0/d;",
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
.field public static final b:LY0/a$a;


# instance fields
.field public final a:LW0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LY0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LY0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LY0/a;->b:LY0/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LW0/d;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "statisticsManager"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LY0/a;->a:LW0/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LO2/a;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
    .locals 0

    .line 1
    check-cast p1, LY0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY0/a;->b(LY0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(LY0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LY0/a$c;->a:[I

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
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Lm6/l;

    .line 23
    .line 24
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    new-instance p1, LY0/a$b;

    .line 29
    .line 30
    iget-object v0, p0, LY0/a;->a:LW0/d;

    .line 31
    .line 32
    invoke-direct {p1, v0}, LY0/a$b;-><init>(LW0/d;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-object p1
.end method
