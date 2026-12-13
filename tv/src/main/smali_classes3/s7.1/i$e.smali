.class public final Ls7/i$e;
.super Ljava/lang/Object;
.source "GeneratedMessageLite.java"

# interfaces
.implements Ls7/h$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls7/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ls7/h$b<",
        "Ls7/i$e;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Ls7/j$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/j$b<",
            "*>;"
        }
    .end annotation
.end field

.field public final i:I

.field public final j:Ls7/z$b;

.field public final k:Z

.field public final l:Z


# direct methods
.method public constructor <init>(Ls7/j$b;ILs7/z$b;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/j$b<",
            "*>;I",
            "Ls7/z$b;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/i$e;->e:Ls7/j$b;

    .line 5
    .line 6
    iput p2, p0, Ls7/i$e;->i:I

    .line 7
    .line 8
    iput-object p3, p0, Ls7/i$e;->j:Ls7/z$b;

    .line 9
    .line 10
    iput-boolean p4, p0, Ls7/i$e;->k:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Ls7/i$e;->l:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Ls7/z$b;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/i$e;->j:Ls7/z$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ls7/z$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/i$e;->j:Ls7/z$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls7/z$b;->getJavaType()Ls7/z$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(Ls7/q$a;Ls7/q;)Ls7/q$a;
    .locals 0

    .line 1
    check-cast p1, Ls7/i$b;

    .line 2
    .line 3
    check-cast p2, Ls7/i;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ls7/i$b;->l(Ls7/i;)Ls7/i$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ls7/i$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ls7/i$e;->d(Ls7/i$e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Ls7/i$e;)I
    .locals 1

    .line 1
    iget v0, p0, Ls7/i$e;->i:I

    .line 2
    .line 3
    iget p1, p1, Ls7/i$e;->i:I

    .line 4
    .line 5
    sub-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public e()Ls7/j$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls7/j$b<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls7/i$e;->e:Ls7/j$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Ls7/i$e;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public isPacked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls7/i$e;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public isRepeated()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls7/i$e;->k:Z

    .line 2
    .line 3
    return v0
.end method
