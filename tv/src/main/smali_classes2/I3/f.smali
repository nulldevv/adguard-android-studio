.class public final LI3/f;
.super Ljava/lang/Object;
.source "DialogViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        "T:",
        "LB3/n<",
        "TS;>;E:",
        "LI3/d;",
        "R:",
        "LI3/e<",
        "TS;TT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u000e\u0008\u0001\u0010\u0004*\u0008\u0012\u0004\u0012\u00028\u00000\u0003*\u0008\u0008\u0002\u0010\u0006*\u00020\u0005*\u0014\u0008\u0003\u0010\u0008*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u00020\u0001B+\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0003\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00030\t\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0017\u0010\u000b\u001a\u00028\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014R\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00030\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0010\u001a\u0004\u0008\u0015\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "LI3/f;",
        "",
        "S",
        "LB3/n;",
        "T",
        "LI3/d;",
        "E",
        "LI3/e;",
        "R",
        "Lkotlin/reflect/KClass;",
        "dialogConfiguredEventClass",
        "dialogCreatedEvent",
        "dialogCreatedEventType",
        "<init>",
        "(Lkotlin/reflect/KClass;LI3/e;Lkotlin/reflect/KClass;)V",
        "a",
        "Lkotlin/reflect/KClass;",
        "()Lkotlin/reflect/KClass;",
        "b",
        "LI3/e;",
        "()LI3/e;",
        "c",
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
.field public final a:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final b:LI3/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field public final c:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/reflect/KClass;LI3/e;Lkotlin/reflect/KClass;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "TE;>;TR;",
            "Lkotlin/reflect/KClass<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "dialogConfiguredEventClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialogCreatedEvent"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialogCreatedEventType"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI3/f;->a:Lkotlin/reflect/KClass;

    .line 20
    .line 21
    iput-object p2, p0, LI3/f;->b:LI3/e;

    .line 22
    .line 23
    iput-object p3, p0, LI3/f;->c:Lkotlin/reflect/KClass;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/f;->a:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LI3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TR;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/f;->b:LI3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/f;->c:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    return-object v0
.end method
