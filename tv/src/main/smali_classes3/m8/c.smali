.class public Lm8/c;
.super Lm8/p;
.source "BulletList.java"


# instance fields
.field public g:C


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm8/p;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lm8/y;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lm8/y;->b(Lm8/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p()C
    .locals 1

    .line 1
    iget-char v0, p0, Lm8/c;->g:C

    .line 2
    .line 3
    return v0
.end method

.method public q(C)V
    .locals 0

    .line 1
    iput-char p1, p0, Lm8/c;->g:C

    .line 2
    .line 3
    return-void
.end method
