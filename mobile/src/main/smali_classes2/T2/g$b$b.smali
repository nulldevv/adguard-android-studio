.class public LT2/g$b$b;
.super Ljava/lang/Object;
.source "RequestDetailsViewModel.kt"

# interfaces
.implements LT2/g$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT2/g$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT2/g$b$b$a;,
        LT2/g$b$b$b;,
        LT2/g$b$b$c;,
        LT2/g$b$b$d;,
        LT2/g$b$b$e;,
        LT2/g$b$b$f;,
        LT2/g$b$b$g;,
        LT2/g$b$b$h;,
        LT2/g$b$b$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LG/h;",
        ">",
        "Ljava/lang/Object;",
        "LT2/g$b;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0013\u0008\u0016\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\t\u000b\u000e\u0010\u0014\u0015\u0016\u0017\u0018\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0004\u001a\u00028\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0012\u001a\u0004\u0008\u000e\u0010\u0013\u00a8\u0006\u001a"
    }
    d2 = {
        "LT2/g$b$b;",
        "LG/h;",
        "T",
        "LT2/g$b;",
        "event",
        "",
        "uid",
        "",
        "label",
        "<init>",
        "(LG/h;ILjava/lang/String;)V",
        "a",
        "LG/h;",
        "()LG/h;",
        "b",
        "I",
        "c",
        "()I",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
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
.field public final a:LG/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LG/h;ILjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "label"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LT2/g$b$b;->a:LG/h;

    .line 15
    .line 16
    iput p2, p0, LT2/g$b$b;->b:I

    .line 17
    .line 18
    iput-object p3, p0, LT2/g$b$b;->c:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()LG/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT2/g$b$b;->a:LG/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT2/g$b$b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, LT2/g$b$b;->b:I

    .line 2
    .line 3
    return v0
.end method
