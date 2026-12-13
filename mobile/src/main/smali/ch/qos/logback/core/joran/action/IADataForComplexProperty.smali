.class public Lch/qos/logback/core/joran/action/IADataForComplexProperty;
.super Ljava/lang/Object;


# instance fields
.field final aggregationType:Lch/qos/logback/core/util/AggregationType;

.field final complexPropertyName:Ljava/lang/String;

.field inError:Z

.field private nestedComplexProperty:Ljava/lang/Object;

.field final parentBean:Lch/qos/logback/core/joran/util/PropertySetter;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/joran/util/PropertySetter;Lch/qos/logback/core/util/AggregationType;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->parentBean:Lch/qos/logback/core/joran/util/PropertySetter;

    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->aggregationType:Lch/qos/logback/core/util/AggregationType;

    .line 7
    .line 8
    iput-object p3, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->complexPropertyName:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getAggregationType()Lch/qos/logback/core/util/AggregationType;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->aggregationType:Lch/qos/logback/core/util/AggregationType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getComplexPropertyName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->complexPropertyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNestedComplexProperty()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->nestedComplexProperty:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public setNestedComplexProperty(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/joran/action/IADataForComplexProperty;->nestedComplexProperty:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
