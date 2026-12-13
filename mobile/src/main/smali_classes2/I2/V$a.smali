.class public final LI2/V$a;
.super Ljava/lang/Object;
.source "ProxyServerViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u000c\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LI2/V$a;",
        "",
        "",
        "outboundProxyEnabled",
        "",
        "LI0/c;",
        "proxies",
        "selectedProxy",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(ZLjava/util/List;LI0/c;LX4/a;)V",
        "a",
        "Z",
        "b",
        "()Z",
        "Ljava/util/List;",
        "c",
        "()Ljava/util/List;",
        "LI0/c;",
        "d",
        "()LI0/c;",
        "LX4/a;",
        "()LX4/a;",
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
.field public final a:Z

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI0/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LI0/c;

.field public final d:LX4/a;


# direct methods
.method public constructor <init>(ZLjava/util/List;LI0/c;LX4/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "LI0/c;",
            ">;",
            "LI0/c;",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "proxies"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-boolean p1, p0, LI2/V$a;->a:Z

    .line 15
    .line 16
    iput-object p2, p0, LI2/V$a;->b:Ljava/util/List;

    .line 17
    .line 18
    iput-object p3, p0, LI2/V$a;->c:LI0/c;

    .line 19
    .line 20
    iput-object p4, p0, LI2/V$a;->d:LX4/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/V$a;->d:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/V$a;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI0/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/V$a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LI0/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/V$a;->c:LI0/c;

    .line 2
    .line 3
    return-object v0
.end method
