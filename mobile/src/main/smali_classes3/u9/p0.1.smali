.class public Lu9/p0;
.super Lu9/v0;
.source "PXRecord.java"


# instance fields
.field public m:I

.field public n:Lu9/j0;

.field public o:Lu9/j0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu9/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 1

    .line 1
    iget p2, p0, Lu9/p0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lu9/p0;->n:Lu9/j0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, p1, v0, p3}, Lu9/j0;->A(Lu9/u;Lu9/n;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lu9/p0;->o:Lu9/j0;

    .line 13
    .line 14
    invoke-virtual {p2, p1, v0, p3}, Lu9/j0;->A(Lu9/u;Lu9/n;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/p0;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/p0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lu9/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lu9/p0;->m:I

    .line 6
    .line 7
    new-instance v0, Lu9/j0;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lu9/j0;-><init>(Lu9/s;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lu9/p0;->n:Lu9/j0;

    .line 13
    .line 14
    new-instance v0, Lu9/j0;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lu9/j0;-><init>(Lu9/s;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lu9/p0;->o:Lu9/j0;

    .line 20
    .line 21
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lu9/p0;->m:I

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
    iget-object v2, p0, Lu9/p0;->n:Lu9/j0;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lu9/p0;->o:Lu9/j0;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
