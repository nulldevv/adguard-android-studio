.class public final LL2/b$b$b;
.super Ljava/lang/Object;
.source "DnsCustomServerDetailsViewModel.kt"

# interfaces
.implements LL2/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL2/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\n\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000f\u001a\u0004\u0008\u0011\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "LL2/b$b$b;",
        "LL2/b$b;",
        "LI3/b;",
        "server",
        "",
        "dnsProtectionEnabled",
        "manualProxyEnabled",
        "privateDnsEnabled",
        "<init>",
        "(LI3/b;ZZZ)V",
        "a",
        "LI3/b;",
        "d",
        "()LI3/b;",
        "b",
        "Z",
        "()Z",
        "c",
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

.field public final b:Z

.field public final c:Z

.field public final d:Z


# direct methods
.method public constructor <init>(LI3/b;ZZZ)V
    .locals 1

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LL2/b$b$b;->a:LI3/b;

    .line 10
    .line 11
    iput-boolean p2, p0, LL2/b$b$b;->b:Z

    .line 12
    .line 13
    iput-boolean p3, p0, LL2/b$b$b;->c:Z

    .line 14
    .line 15
    iput-boolean p4, p0, LL2/b$b$b;->d:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL2/b$b$b;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL2/b$b$b;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL2/b$b$b;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d()LI3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL2/b$b$b;->a:LI3/b;

    .line 2
    .line 3
    return-object v0
.end method
