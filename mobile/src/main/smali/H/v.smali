.class public abstract LH/v;
.super LH/A;
.source "FirewallStrategies.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/v$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u001b\u0008\u0004\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u0082\u0001\n\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "LH/v;",
        "LH/A;",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "networkType",
        "",
        "reason",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "i",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "b",
        "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "j",
        "a",
        "LH/a;",
        "LH/b;",
        "LH/c;",
        "LH/d;",
        "LH/e;",
        "LH/f;",
        "LH/g;",
        "LH/h;",
        "LH/i;",
        "LH/j;",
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
.field public static final j:LH/v$a;


# instance fields
.field public final i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/v$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH/v$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/v;->j:LH/v$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, v0}, LH/A;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 3
    iput-object p1, p0, LH/v;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LH/v;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 1

    .line 1
    iget-object v0, p0, LH/v;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lc4/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LH/v;->j:LH/v$a;

    .line 8
    .line 9
    invoke-static {v0, p0}, LH/v$a;->c(LH/v$a;LH/v;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, LH/v$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LH/v$b;-><init>(LH/v;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0, v1}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
