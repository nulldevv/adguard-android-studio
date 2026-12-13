.class public Lj8/p$b;
.super Ljava/lang/Object;
.source "ListBlockParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj8/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lm8/p;

.field public final b:I


# direct methods
.method public constructor <init>(Lm8/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/p$b;->a:Lm8/p;

    .line 5
    .line 6
    iput p2, p0, Lj8/p$b;->b:I

    .line 7
    .line 8
    return-void
.end method
