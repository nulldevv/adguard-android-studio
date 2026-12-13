.class public Lm8/v;
.super Lm8/r;
.source "StrongEmphasis.java"


# instance fields
.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm8/r;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lm8/r;-><init>()V

    .line 3
    iput-object p1, p0, Lm8/v;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a(Lm8/y;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lm8/y;->f(Lm8/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
