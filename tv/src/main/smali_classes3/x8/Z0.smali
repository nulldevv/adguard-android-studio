.class public abstract Lx8/Z0;
.super Lx8/v0;
.source "U16NameBase.java"


# instance fields
.field public m:I

.field public n:Lx8/j0;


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
    iget p2, p0, Lx8/Z0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lx8/Z0;->n:Lx8/j0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, p1, v0, p3}, Lx8/j0;->A(Lx8/u;Lx8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public I()Lx8/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/Z0;->n:Lx8/j0;

    .line 2
    .line 3
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lx8/s;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lx8/Z0;->m:I

    .line 6
    .line 7
    new-instance v0, Lx8/j0;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lx8/j0;-><init>(Lx8/s;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lx8/Z0;->n:Lx8/j0;

    .line 13
    .line 14
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lx8/Z0;->m:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lx8/Z0;->n:Lx8/j0;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
