package board.configuration;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

/* 
 * @Configuration: 스프링 컨테이너에 어떤 빈을 등록하고 
 * 어떤 설정을 적용할지 정의하는 클래스임을 나타낸다.
 * 
 * @PropertySource: application.properties를 사용할 수 있도록 설정 파일의 위치를 지정한다.
 * 어노테이션을 추가해서 다른 설정 파일도 사용할 수 있다.
 */
@Configuration
@PropertySource("classpath:/application.properties")
public class DatabaseConfiguration {
	
	/* 필드 주입: 
	 * 스프링 컨테이너가 DatabaseConfiguration를 먼저 생성한 후,
	 * 필드에 ApplicationContext 객체를 주입한다.
	 * 
	 * @Autowired
	 * private ApplicationContext applicationContext;
	 */
	
	private final ApplicationContext applicationContext;
	/* 생성자 주입: 
	 * 스프링 컨테이너가 ApplicationContext 객체를 준비한 뒤, 
	 * DatabaseConfiguration 객체를 생성하면서 생성자에 전달한다.
	 * (객체 생성과 동시에 바로 사용할 수 있다.)
	 * 
	 * 권장: 
	 * 필요한 의존성이 없으면 객체를 정상적으로 생성할 수 없기 때문
	 */
	public DatabaseConfiguration(ApplicationContext applicationContext) {
	    this.applicationContext = applicationContext;
	}
	
	@Bean
	@ConfigurationProperties(prefix="spring.datasource.hikari")
	public HikariConfig hikariConfig() {
		return new HikariConfig();
	}
	
	@Bean
	public DataSource dataSource() throws Exception {
		DataSource dataSource = new HikariDataSource(hikariConfig());
		System.out.println(dataSource.toString());
		return dataSource;
	}
	
	@Bean
	public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
		SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
		sqlSessionFactoryBean.setDataSource(dataSource);  // 데이터 소스 설정
		sqlSessionFactoryBean.setMapperLocations(applicationContext.getResources("classpath:/mapper/**/sql-*.xml")); // Mapper 파일 위치 설정
		sqlSessionFactoryBean.setConfiguration(mybatisConfig()); // mapUnderscoreToCamelCase 설정값 적용
		
		return sqlSessionFactoryBean.getObject();
	}
	
	@Bean
	public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) {
		return new SqlSessionTemplate(sqlSessionFactory);
	}
	
	// MyBatis 설정을 자바 클래스로 만들어서 반환
	@Bean
	@ConfigurationProperties(prefix="mybatis.configuration")
	public org.apache.ibatis.session.Configuration mybatisConfig() {
		return new org.apache.ibatis.session.Configuration();
	}

}
