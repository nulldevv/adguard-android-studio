.class public final LL2/d$c$b;
.super Ljava/lang/Object;
.source "DnsModuleViewModel.kt"

# interfaces
.implements LL2/d$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL2/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\u0008\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LL2/d$c$b;",
        "LL2/d$c;",
        "LI3/b;",
        "server",
        "LI3/a;",
        "dnsProvider",
        "<init>",
        "(LI3/b;LI3/a;)V",
        "a",
        "LI3/b;",
        "b",
        "()LI3/b;",
        "LI3/a;",
        "()LI3/a;",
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
.field public final a:LI3/b;

.field public final b:LI3/a;


# direct methods
.method public constructor <init>(LI3/b;LI3/a;)V
    .locals 1

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dnsProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LL2/d$c$b;->a:LI3/b;

    .line 15
    .line 16
    iput-object p2, p0, LL2/d$c$b;->b:LI3/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()LI3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LL2/d$c$b;->b:LI3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LI3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL2/d$c$b;->a:LI3/b;

    .line 2
    .line 3
    return-object v0
.end method
