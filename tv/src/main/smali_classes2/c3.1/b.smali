.class public final Lc3/b;
.super Ljava/lang/Object;
.source "PreparsedObjectView.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000c\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\u0008\u0000\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000b\u001a\u0004\u0008\r\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lc3/b;",
        "",
        "",
        "typeFirst",
        "typeSecond",
        "",
        "valueStart",
        "valueEnd",
        "<init>",
        "(CCII)V",
        "a",
        "C",
        "()C",
        "b",
        "c",
        "I",
        "d",
        "()I",
        "jsoner_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:C

.field public final b:C

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(CCII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-char p1, p0, Lc3/b;->a:C

    .line 5
    .line 6
    iput-char p2, p0, Lc3/b;->b:C

    .line 7
    .line 8
    iput p3, p0, Lc3/b;->c:I

    .line 9
    .line 10
    iput p4, p0, Lc3/b;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()C
    .locals 1

    .line 1
    iget-char v0, p0, Lc3/b;->a:C

    .line 2
    .line 3
    return v0
.end method

.method public final b()C
    .locals 1

    .line 1
    iget-char v0, p0, Lc3/b;->b:C

    .line 2
    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Lc3/b;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Lc3/b;->c:I

    .line 2
    .line 3
    return v0
.end method
