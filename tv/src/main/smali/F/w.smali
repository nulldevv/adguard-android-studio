.class public abstract LF/w;
.super LF/A;
.source "FirewallStrategies.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF/w$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B#\u0008\u0004\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u0082\u0001\n\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"\u00a8\u0006#"
    }
    d2 = {
        "LF/w;",
        "LF/A;",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "networkType",
        "",
        "code",
        "",
        "reason",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;)V",
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "serialize",
        "(Lf3/b;)V",
        "i",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "c",
        "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "j",
        "I",
        "b",
        "()I",
        "k",
        "a",
        "LF/k;",
        "LF/l;",
        "LF/m;",
        "LF/n;",
        "LF/o;",
        "LF/p;",
        "LF/q;",
        "LF/r;",
        "LF/s;",
        "LF/t;",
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
.field public static final k:LF/w$a;


# instance fields
.field public final i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/w$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF/w;->k:LF/w$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p3, v0}, LF/A;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 3
    iput-object p1, p0, LF/w;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 4
    iput p2, p0, LF/w;->j:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LF/w;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LF/w;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public final c()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 1

    .line 1
    iget-object v0, p0, LF/w;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lf3/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LF/w;->k:LF/w$a;

    .line 8
    .line 9
    invoke-static {v0, p0}, LF/w$a;->c(LF/w$a;LF/w;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, LF/w$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LF/w$b;-><init>(LF/w;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0, v1}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
