.class public final Lk8/i$e;
.super Ljava/lang/Object;
.source "GeneratedMessageLite.java"

# interfaces
.implements Lk8/h$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lk8/h$b<",
        "Lk8/i$e;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Lk8/j$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/j$b<",
            "*>;"
        }
    .end annotation
.end field

.field public final i:I

.field public final j:Lk8/z$b;

.field public final k:Z

.field public final l:Z


# direct methods
.method public constructor <init>(Lk8/j$b;ILk8/z$b;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/j$b<",
            "*>;I",
            "Lk8/z$b;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/i$e;->e:Lk8/j$b;

    .line 5
    .line 6
    iput p2, p0, Lk8/i$e;->i:I

    .line 7
    .line 8
    iput-object p3, p0, Lk8/i$e;->j:Lk8/z$b;

    .line 9
    .line 10
    iput-boolean p4, p0, Lk8/i$e;->k:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lk8/i$e;->l:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Lk8/z$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lk8/i$e;->j:Lk8/z$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lk8/z$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lk8/i$e;->j:Lk8/z$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk8/z$b;->getJavaType()Lk8/z$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(Lk8/i$e;)I
    .locals 1

    .line 1
    iget v0, p0, Lk8/i$e;->i:I

    .line 2
    .line 3
    iget p1, p1, Lk8/i$e;->i:I

    .line 4
    .line 5
    sub-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lk8/i$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lk8/i$e;->c(Lk8/i$e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d()Lk8/j$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk8/j$b<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk8/i$e;->e:Lk8/j$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Lk8/q$a;Lk8/q;)Lk8/q$a;
    .locals 0

    .line 1
    check-cast p1, Lk8/i$b;

    .line 2
    .line 3
    check-cast p2, Lk8/i;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lk8/i$b;->l(Lk8/i;)Lk8/i$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lk8/i$e;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public isPacked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lk8/i$e;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public isRepeated()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lk8/i$e;->k:Z

    .line 2
    .line 3
    return v0
.end method
