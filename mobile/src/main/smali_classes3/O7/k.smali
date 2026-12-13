.class public final LO7/k;
.super Ljava/lang/Object;
.source "RuntimeModuleData.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO7/k$a;
    }
.end annotation


# static fields
.field public static final c:LO7/k$a;


# instance fields
.field public final a:Lw8/k;

.field public final b:LO7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO7/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LO7/k$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LO7/k;->c:LO7/k$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lw8/k;LO7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LO7/k;->a:Lw8/k;

    .line 4
    iput-object p2, p0, LO7/k;->b:LO7/a;

    return-void
.end method

.method public synthetic constructor <init>(Lw8/k;LO7/a;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LO7/k;-><init>(Lw8/k;LO7/a;)V

    return-void
.end method


# virtual methods
.method public final a()Lw8/k;
    .locals 1

    .line 1
    iget-object v0, p0, LO7/k;->a:Lw8/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LJ7/H;
    .locals 1

    .line 1
    iget-object v0, p0, LO7/k;->a:Lw8/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw8/k;->q()LJ7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final c()LO7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LO7/k;->b:LO7/a;

    .line 2
    .line 3
    return-object v0
.end method
