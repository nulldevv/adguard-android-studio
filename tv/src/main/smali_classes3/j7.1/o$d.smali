.class public final Lj7/o$d;
.super Lj7/o;
.source "methodSignatureMapping.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj7/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final j:Lz7/e;


# direct methods
.method public constructor <init>(Lz7/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lj7/o;-><init>(Lkotlin/jvm/internal/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lj7/o$d;->j:Lz7/e;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final i()Lz7/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lj7/o$d;->j:Lz7/e;

    .line 2
    .line 3
    return-object v0
.end method
