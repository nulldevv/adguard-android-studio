.class public abstract LU6/t;
.super Ljava/lang/Object;
.source "ModuleAwareClassDescriptor.kt"

# interfaces
.implements LR6/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU6/t$a;
    }
.end annotation


# static fields
.field public static final e:LU6/t$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU6/t$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU6/t$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU6/t;->e:LU6/t$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract E(LI7/o0;LJ7/g;)LB7/h;
.end method

.method public bridge synthetic a()LR6/h;
    .locals 1

    .line 1
    invoke-interface {p0}, LR6/e;->a()LR6/e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/m;
    .locals 1

    .line 2
    invoke-interface {p0}, LR6/e;->a()LR6/e;

    move-result-object v0

    return-object v0
.end method

.method public abstract n0(LJ7/g;)LB7/h;
.end method
