.class public final LK7/d$a;
.super Lkotlin/jvm/internal/r;
.source "ErrorModuleDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LO6/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:LK7/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK7/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, LK7/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK7/d$a;->e:LK7/d$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()LO6/e;
    .locals 1

    .line 1
    sget-object v0, LO6/e;->h:LO6/e$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LO6/e$b;->a()LO6/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK7/d$a;->a()LO6/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
