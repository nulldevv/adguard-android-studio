.class public abstract Lx8/N0;
.super Lx8/v0;
.source "SingleNameBase.java"


# instance fields
.field public m:Lx8/j0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lx8/u;Lx8/n;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, Lx8/N0;->m:Lx8/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p2, p1, v0, p3}, Lx8/j0;->A(Lx8/u;Lx8/n;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public I()Lx8/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/N0;->m:Lx8/j0;

    .line 2
    .line 3
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 1

    .line 1
    new-instance v0, Lx8/j0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lx8/j0;-><init>(Lx8/s;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lx8/N0;->m:Lx8/j0;

    .line 7
    .line 8
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/N0;->m:Lx8/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx8/j0;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
