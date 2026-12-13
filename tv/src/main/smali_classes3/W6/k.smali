.class public final LW6/k;
.super Ljava/lang/Object;
.source "RuntimeModuleData.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW6/k$a;
    }
.end annotation


# static fields
.field public static final c:LW6/k$a;


# instance fields
.field public final a:LE7/k;

.field public final b:LW6/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LW6/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW6/k$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW6/k;->c:LW6/k$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LE7/k;LW6/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LW6/k;->a:LE7/k;

    .line 4
    iput-object p2, p0, LW6/k;->b:LW6/a;

    return-void
.end method

.method public synthetic constructor <init>(LE7/k;LW6/a;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LW6/k;-><init>(LE7/k;LW6/a;)V

    return-void
.end method


# virtual methods
.method public final a()LE7/k;
    .locals 1

    .line 1
    iget-object v0, p0, LW6/k;->a:LE7/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LR6/H;
    .locals 1

    .line 1
    iget-object v0, p0, LW6/k;->a:LE7/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LE7/k;->q()LR6/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final c()LW6/a;
    .locals 1

    .line 1
    iget-object v0, p0, LW6/k;->b:LW6/a;

    .line 2
    .line 3
    return-object v0
.end method
