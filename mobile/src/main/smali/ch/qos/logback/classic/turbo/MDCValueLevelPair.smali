.class public Lch/qos/logback/classic/turbo/MDCValueLevelPair;
.super Ljava/lang/Object;


# instance fields
.field private level:Lch/qos/logback/classic/Level;

.field private value:Ljava/lang/String;


# direct methods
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
.method public getLevel()Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->level:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-object v0
.end method

.method public getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setLevel(Lch/qos/logback/classic/Level;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->level:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-void
.end method

.method public setValue(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
