.class public LO4/k;
.super Ljava/lang/Object;
.source "AnimatableTextProperties.java"


# instance fields
.field public final a:LO4/a;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final b:LO4/a;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final c:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final d:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO4/a;LO4/a;LO4/b;LO4/b;)V
    .locals 0
    .param p1    # LO4/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p2    # LO4/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO4/k;->a:LO4/a;

    .line 5
    .line 6
    iput-object p2, p0, LO4/k;->b:LO4/a;

    .line 7
    .line 8
    iput-object p3, p0, LO4/k;->c:LO4/b;

    .line 9
    .line 10
    iput-object p4, p0, LO4/k;->d:LO4/b;

    .line 11
    .line 12
    return-void
.end method
