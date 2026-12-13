.class public final La8/d$a;
.super Ljava/lang/Object;
.source "typeEnhancement.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LA8/G;

.field public final b:I


# direct methods
.method public constructor <init>(LA8/G;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La8/d$a;->a:LA8/G;

    .line 5
    .line 6
    iput p2, p0, La8/d$a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget v0, p0, La8/d$a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final b()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, La8/d$a;->a:LA8/G;

    .line 2
    .line 3
    return-object v0
.end method
