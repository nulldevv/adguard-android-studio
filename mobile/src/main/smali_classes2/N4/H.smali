.class public LN4/H;
.super Ljava/lang/Object;
.source "DividerHandlers.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0017\u0018\u00002\u00020\u0001B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u001c\u0010\u0008\u001a\u0018\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bR:\u0010\u0011\u001a\u001a\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u000bR,\u0010\u0018\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00050\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R,\u0010\u001b\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00050\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0013\u001a\u0004\u0008\u0019\u0010\u0015\"\u0004\u0008\u001a\u0010\u0017R\"\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u001d\u001a\u0004\u0008\u000c\u0010\u001e\"\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "LN4/H;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function2;",
        "LN4/S;",
        "",
        "",
        "lambda",
        "Le7/E;",
        "e",
        "(Lkotlin/jvm/functions/Function2;)V",
        "a",
        "Lkotlin/jvm/functions/Function2;",
        "b",
        "()Lkotlin/jvm/functions/Function2;",
        "setHideIfLambda",
        "hideIfLambda",
        "LN4/d;",
        "LN4/d;",
        "d",
        "()LN4/d;",
        "setHideUnderTypes",
        "(LN4/d;)V",
        "hideUnderTypes",
        "c",
        "setHideOnTypes",
        "hideOnTypes",
        "LN4/c;",
        "LN4/c;",
        "()LN4/c;",
        "setHideBetweenTypes",
        "(LN4/c;)V",
        "hideBetweenTypes",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LN4/S<",
            "*>;-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public b:LN4/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LN4/d<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation
.end field

.field public c:LN4/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LN4/d<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation
.end field

.field public d:LN4/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN4/d;

    .line 5
    .line 6
    invoke-direct {v0}, LN4/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/H;->b:LN4/d;

    .line 10
    .line 11
    new-instance v0, LN4/d;

    .line 12
    .line 13
    invoke-direct {v0}, LN4/d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LN4/H;->c:LN4/d;

    .line 17
    .line 18
    new-instance v0, LN4/c;

    .line 19
    .line 20
    invoke-direct {v0}, LN4/c;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LN4/H;->d:LN4/c;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()LN4/c;
    .locals 1

    .line 1
    iget-object v0, p0, LN4/H;->d:LN4/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "LN4/S<",
            "*>;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/H;->a:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LN4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LN4/d<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/H;->c:LN4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LN4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LN4/d<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/H;->b:LN4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LN4/S<",
            "*>;-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "lambda"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LN4/H;->a:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    return-void
.end method
