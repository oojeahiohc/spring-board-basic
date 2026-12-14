package board;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * @EnableAutoConfiguration: 의존성과 설정 정보를 기반으로 필요한 빈을 자동으로 구성한다.
 * @ComponentScan: 컴포넌트를 자동으로 탐색하여 스프링 빈으로 등록한다.
 * @SpringBootConfiguration: 스프링 부트의 자바 기반 설정 클래스임을 나타낸다. (@Configuration 포함)
 */
@SpringBootApplication
public class BoardApplication {

	public static void main(String[] args) {
		SpringApplication.run(BoardApplication.class, args);
	}

}
