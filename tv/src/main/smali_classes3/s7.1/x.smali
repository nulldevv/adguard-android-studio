.class public Ls7/x;
.super Ljava/util/AbstractList;
.source "UnmodifiableLazyStringList.java"

# interfaces
.implements Ljava/util/RandomAccess;
.implements Ls7/o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractList<",
        "Ljava/lang/String;",
        ">;",
        "Ljava/util/RandomAccess;",
        "Ls7/o;"
    }
.end annotation


# instance fields
.field public final e:Ls7/o;


# direct methods
.method public constructor <init>(Ls7/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/x;->e:Ls7/o;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ls7/x;)Ls7/o;
    .locals 0

    .line 1
    iget-object p0, p0, Ls7/x;->e:Ls7/o;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A0(Ls7/d;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public b(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/x;->e:Ls7/o;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ls7/x;->b(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls7/x;->e:Ls7/o;

    .line 2
    .line 3
    invoke-interface {v0}, Ls7/o;->i()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls7/x$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls7/x$b;-><init>(Ls7/x;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls7/x$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ls7/x$a;-><init>(Ls7/x;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public m()Ls7/o;
    .locals 0

    .line 1
    return-object p0
.end method

.method public s0(I)Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/x;->e:Ls7/o;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ls7/o;->s0(I)Ls7/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/x;->e:Ls7/o;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
