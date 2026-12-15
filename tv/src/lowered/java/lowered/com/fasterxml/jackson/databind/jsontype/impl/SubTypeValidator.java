package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** SubTypeValidator.java (com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator) */
public final class SubTypeValidator {
    /** Ljava/util/Set; */
    public static Object DEFAULT_NO_DESER_CLASS_NAMES;
    public static final String PREFIX_C3P0 = "com.mchange.v2.c3p0.";
    public static final String PREFIX_SPRING = "org.springframework.";
    /** Lcom/fasterxml/jackson/databind/jsontype/impl/SubTypeValidator; */
    public static Object instance;
    /** Ljava/util/Set; */
    public Object _cfgIllegalClassNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        o1 = "org.apache.commons.collections.functors.InvokerTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.collections.functors.InstantiateTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.collections4.functors.InvokerTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.collections4.functors.InstantiateTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.codehaus.groovy.runtime.ConvertedClosure";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.codehaus.groovy.runtime.MethodClosure";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.springframework.beans.factory.ObjectFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.sun.org.apache.xalan.internal.xsltc.trax.TemplatesImpl";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.xalan.xsltc.trax.TemplatesImpl";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.sun.rowset.JdbcRowSetImpl";
        ((api.java.util.Set) o0).add(o1);
        o1 = "java.util.logging.FileHandler";
        ((api.java.util.Set) o0).add(o1);
        o1 = "java.rmi.server.UnicastRemoteObject";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.springframework.beans.factory.config.PropertyPathFactoryBean";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.springframework.aop.config.MethodLocatingFactoryBean";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.springframework.beans.factory.config.BeanReferenceFactoryBean";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.tomcat.dbcp.dbcp2.BasicDataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.sun.org.apache.bcel.internal.util.ClassLoader";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.hibernate.jmx.StatisticsService";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.ibatis.datasource.jndi.JndiDataSourceFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.ibatis.parsing.XPathParser";
        ((api.java.util.Set) o0).add(o1);
        o1 = "jodd.db.connection.DataSourceConnectionProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jdbc.connector.OracleManagedConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jdbc.rowset.OracleJDBCRowSet";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.slf4j.ext.EventData";
        ((api.java.util.Set) o0).add(o1);
        o1 = "flex.messaging.util.concurrent.AsynchBeansWorkManagerExecutor";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.sun.deploy.security.ruleset.DRSHelper";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.axis2.jaxws.spi.handler.HandlerResolverImpl";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.jboss.util.propertyeditor.DocumentEditor";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.openjpa.ee.RegistryManagedRuntime";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.openjpa.ee.JNDIManagedRuntime";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.openjpa.ee.WASRegistryManagedRuntime";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.axis2.transport.jms.JMSOutTransportInfo";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.mysql.cj.jdbc.admin.MiniAdmin";
        ((api.java.util.Set) o0).add(o1);
        o1 = "ch.qos.logback.core.db.DriverManagerConnectionSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.jdom.transform.XSLTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.jdom2.transform.XSLTransformer";
        ((api.java.util.Set) o0).add(o1);
        o1 = "net.sf.ehcache.transaction.manager.DefaultTransactionManagerLookup";
        ((api.java.util.Set) o0).add(o1);
        o1 = "net.sf.ehcache.hibernate.EhcacheJtaTransactionManagerLookup";
        ((api.java.util.Set) o0).add(o1);
        o1 = "ch.qos.logback.core.db.JNDIConnectionSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.zaxxer.hikari.HikariConfig";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.zaxxer.hikari.HikariDataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.cxf.jaxrs.provider.XSLTJaxbProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.configuration.JNDIConfiguration";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.configuration2.JNDIConfiguration";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.xalan.lib.sql.JNDIConnectionPool";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.sun.org.apache.xalan.internal.lib.sql.JNDIConnectionPool";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.dbcp.datasources.PerUserPoolDataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.dbcp.datasources.SharedPoolDataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.p6spy.engine.spy.P6DataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.log4j.receivers.db.DriverManagerConnectionSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.log4j.receivers.db.JNDIConnectionSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "net.sf.ehcache.transaction.manager.selector.GenericJndiSelector";
        ((api.java.util.Set) o0).add(o1);
        o1 = "net.sf.ehcache.transaction.manager.selector.GlassfishSelector";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.xbean.propertyeditor.JndiConverter";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.hadoop.shaded.com.zaxxer.hikari.HikariConfig";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.ibatis.sqlmap.engine.transaction.jta.JtaTransactionConfig";
        ((api.java.util.Set) o0).add(o1);
        o1 = "br.com.anteros.dbcp.AnterosDBCPConfig";
        ((api.java.util.Set) o0).add(o1);
        o1 = "br.com.anteros.dbcp.AnterosDBCPDataSource";
        ((api.java.util.Set) o0).add(o1);
        o1 = "javax.swing.JEditorPane";
        ((api.java.util.Set) o0).add(o1);
        o1 = "javax.swing.JTextPane";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.shiro.realm.jndi.JndiRealmFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.shiro.jndi.JndiObjectFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.ignite.cache.jta.jndi.CacheJndiTmLookup";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.ignite.cache.jta.jndi.CacheJndiTmFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.quartz.utils.JNDIConnectionProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.aries.transaction.jms.internal.XaPooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.aries.transaction.jms.RecoverablePooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.caucho.config.types.ResourceRef";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.aoju.bus.proxy.provider.RmiProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.aoju.bus.proxy.provider.remoting.RmiProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.ActiveMQConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.ActiveMQXAConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.spring.ActiveMQConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.spring.ActiveMQXAConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.pool.JcaPooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.pool.PooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.pool.XaPooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.jms.pool.XaPooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.activemq.jms.pool.JcaPooledConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.proxy.provider.remoting.RmiProvider";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.apache.commons.jelly.impl.Embedded";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oadd.org.apache.xalan.lib.sql.JNDIConnectionPool";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jms.AQjmsQueueConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jms.AQjmsXATopicConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jms.AQjmsTopicConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jms.AQjmsXAQueueConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "oracle.jms.AQjmsXAConnectionFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.jsecurity.realm.jndi.JndiRealmFactory";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.pastdev.httpcomponents.configuration.JndiConfiguration";
        ((api.java.util.Set) o0).add(o1);
        o1 = "com.nqadmin.rowset.JdbcRowSetImpl";
        ((api.java.util.Set) o0).add(o1);
        o1 = "org.arrah.framework.rdbms.UpdatableJdbcRowsetImpl";
        ((api.java.util.Set) o0).add(o1);
        o0 = api.java.util.Collections.unmodifiableSet(o0);
        api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.DEFAULT_NO_DESER_CLASS_NAMES = o0;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.$allocate();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator) o0).$init();
        api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.DEFAULT_NO_DESER_CLASS_NAMES;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator) self)._cfgIllegalClassNames = o0;
        return;
    }

    /** instance()Lcom/fasterxml/jackson/databind/jsontype/impl/SubTypeValidator; */
    public static Object instance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator.instance;
        return o0;
    }

    /** validateSubType(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void validateSubType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = ((api.java.lang.Class) arg2).getName();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator) self)._cfgIllegalClassNames;
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 13; continue;
                case 2:
                    i1 = ((api.java.lang.Class) arg2).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    o1 = "org.springframework.";
                    i1 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 5:
                    if (arg2 == null) { block = 14; continue; }
                case 6:
                    o1 = api.java.lang.Object.class;
                    if (arg2 == o1) { block = 14; continue; }
                case 7:
                    o1 = ((api.java.lang.Class) arg2).getSimpleName();
                    o2 = "AbstractPointcutAdvisor";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 != 0) { block = 13; continue; }
                case 8:
                    o2 = "AbstractApplicationContext";
                    i1 = ((api.java.lang.String) o2).$equals(o1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    arg2 = ((api.java.lang.Class) arg2).getSuperclass();
                    block = 5; continue;
                case 11:
                    arg2 = "com.mchange.v2.c3p0.";
                    iA2 = ((api.java.lang.String) o0).startsWith(arg2);
                    if (iA2 == 0) { block = 14; continue; }
                case 12:
                    arg2 = "DataSource";
                    iA2 = ((api.java.lang.String) o0).endsWith(arg2);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg2 = "Illegal type (%s) to deserialize: prevented for security reasons";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg3, arg2, o0);
                case 14:
                    return;
            }
        }
    }
}
