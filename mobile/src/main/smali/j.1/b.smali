.class public final Lj/b;
.super Ljava/lang/Object;
.source "DataToApply.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u001b\u001a\u0004\u0008\u0005\u0010\u001c\"\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lj/b;",
        "",
        "<init>",
        "()V",
        "Ly/f;",
        "a",
        "Ly/f;",
        "b",
        "()Ly/f;",
        "setDnsSettings",
        "(Ly/f;)V",
        "dnsSettings",
        "LD/g;",
        "LD/g;",
        "c",
        "()LD/g;",
        "setFilteringSettings",
        "(LD/g;)V",
        "filteringSettings",
        "LK0/c;",
        "LK0/c;",
        "d",
        "()LK0/c;",
        "setPlusSettings",
        "(LK0/c;)V",
        "plusSettings",
        "Lx/c;",
        "Lx/c;",
        "()Lx/c;",
        "setDistributionSettings",
        "(Lx/c;)V",
        "distributionSettings",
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
.field public a:Ly/f;

.field public b:LD/g;

.field public c:LK0/c;

.field public d:Lx/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ly/f;

    .line 5
    .line 6
    invoke-direct {v0}, Ly/f;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lj/b;->a:Ly/f;

    .line 10
    .line 11
    new-instance v0, LD/g;

    .line 12
    .line 13
    invoke-direct {v0}, LD/g;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lj/b;->b:LD/g;

    .line 17
    .line 18
    new-instance v0, LK0/c;

    .line 19
    .line 20
    invoke-direct {v0}, LK0/c;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lj/b;->c:LK0/c;

    .line 24
    .line 25
    new-instance v0, Lx/c;

    .line 26
    .line 27
    invoke-direct {v0}, Lx/c;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lj/b;->d:Lx/c;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()Lx/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lj/b;->d:Lx/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ly/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lj/b;->a:Ly/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LD/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lj/b;->b:LD/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LK0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lj/b;->c:LK0/c;

    .line 2
    .line 3
    return-object v0
.end method
