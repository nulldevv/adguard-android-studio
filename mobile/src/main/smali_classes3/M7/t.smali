.class public abstract LM7/t;
.super Ljava/lang/Object;
.source "ModuleAwareClassDescriptor.kt"

# interfaces
.implements LJ7/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM7/t$a;
    }
.end annotation


# static fields
.field public static final e:LM7/t$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM7/t$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM7/t$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM7/t;->e:LM7/t$a;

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
.method public abstract G(LA8/o0;LB8/g;)Lt8/h;
.end method

.method public bridge synthetic a()LJ7/h;
    .locals 1

    .line 1
    invoke-interface {p0}, LJ7/e;->a()LJ7/e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/m;
    .locals 1

    .line 2
    invoke-interface {p0}, LJ7/e;->a()LJ7/e;

    move-result-object v0

    return-object v0
.end method

.method public abstract u0(LB8/g;)Lt8/h;
.end method
