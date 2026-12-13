.class public LS5/k;
.super Ljava/lang/Object;
.source "AnimatableTextProperties.java"


# instance fields
.field public final a:LS5/a;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final b:LS5/a;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final c:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final d:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS5/a;LS5/a;LS5/b;LS5/b;)V
    .locals 0
    .param p1    # LS5/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p2    # LS5/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS5/k;->a:LS5/a;

    .line 5
    .line 6
    iput-object p2, p0, LS5/k;->b:LS5/a;

    .line 7
    .line 8
    iput-object p3, p0, LS5/k;->c:LS5/b;

    .line 9
    .line 10
    iput-object p4, p0, LS5/k;->d:LS5/b;

    .line 11
    .line 12
    return-void
.end method
