### Spring Starter Project

- gradle: 의존성 관리, 컴파일, 테스트, 빌드 등을 자동화하는 빌드 도구 [build.gradle](./build.gradle)
    - 의존성
        - AOP, JDBC, MyBatis, Spring Boot DevTools, Lombok, Spring Configuration Processor, Spring Data JPA, MySQL Driver, Thymeleaf, Spring Web

### 데이터베이스 연결하기

1. 데이터 소스 설정하기 [application.properties](./src/main/resources/application.properties)
    - 데이터 소스(DataSource): 데이터베이스 연결을 제공하고 관리하는 객체
    - HikariCP: 애플리케이션과 데이터베이스 사이의 연결을 효율적으로 관리하기 위한 커넥션 풀 라이브러리
    - Connection Pool: SQL 실행에 필요한 데이터베이스 커넥션을 미리 생성해 두고, 필요할 때 빌려주고 반환받아 재사용하는 관리 공간
        - 연결 생성 및 종료에 필요한 자원 소모를 줄이고, 데이터베이스 접근 성능을 향상시키기 위해 사용한다.
        - 동시에 사용할 수 있는 데이터베이스 연결 수를 제한하고 관리하여 데이터베이스의 과도한 자원 사용을 방지한다.
        
2. DatabaseConfiguration 클래스 만들기 [DatabaseConfiguration.java](./src/main/java/board/configuration/DatabaseConfiguration.java)
    - 데이터베이스 연결 및 MyBatis 사용 환경을 구성하는 설정 클래스.
    - hikariConfig(): application.properties에서 spring.datasource.hikari로 시작하는 설정 정보를 HikariConfig 객체에 바인딩한다.
        - HikariConfig: HikariCP의 데이터베이스 연결 및 커넥션 풀 설정 정보를 담는 객체이다.
    - dataSource(): HikariConfig 설정 객체를 이용하여 DataSource를 생성한다.
        - HikariDataSource: HikariConfig의 설정 정보를 기반으로 커넥션 풀을 생성하고 관리하는 DataSource 구현체이다.
        
3. 마이바티스 연동하기 [DatabaseConfiguration.java](./src/main/java/board/configuration/DatabaseConfiguration.java)
    - 마이바티스(MyBatis): SQL 매퍼(Mapper) 프레임워크이다. DataSource가 제공하는 DB 연결을 이용하여 SQL문을 실행하고 조회 결과를 자바 객체에 매핑한다.
    - ApplicationContext: 스프링 빈을 생성하고 관리하는 컨테이너 인터페이스
    - SqlSessionFactory: MyBatis의 SqlSession을 생성하는 객체
        - SqlSession: SQL 실행 및 트랜잭션 처리를 담당하는 객체
    - SqlSessionTemplate: SqlSession의 생성, 사용, 종료를 관리하고 스프링의 트랜잭션과 연동하는 객체

4. 매퍼 폴더 생성하기 [sql-board.xml](./src/main/resources/mapper/board/sql-board.xml)
    - 매퍼는 애플리케이션에서 사용할 SQL을 담고 있는 XML 파일이다.

5. 마이바티스 연결 확인하기 [BoardApplicationTests.java](./src/test/java/board/BoardApplicationTests.java)

### 게시판 구현하기

1. 데이터베이스 구성하기 [schema.sql](./src/main/resources/sql/schema.sql)
    - `root` 계정으로 실습
    - 데이터베이스 접속 후 `CREATE DATABASE`, `CREATE TABLE`문 실행

2. 스타일 시트 추가하기 [style.css](./src/main/resources/static/css/style.css)
    - [github](https://github.com/insightbook/Spring-Boot) 참고

3. 롬복 추가하기
    - 롬복(Lombok): DTO에서 만드는 getter, setter 메서드나 상황에 따라 자주 만드는 toString, equals, hashCode와 같은 메서드들을 어노테이션을 이용해서 자동으로 만들어주는 라이브러리
    - 롬복 설치: [Lombok](https://projectlombok.org/download)
        - lombok.jar 실행 - Specify location... - 이클립스, STS 폴더 선택

#### 게시글 목록 만들기

1. DTO 만들기 [BoardDto.java](./src/main/java/board/board/dto/BoardDto.java)
    - DTO(Data Transfer Object): 애플리케이션내의 각 계층 간 데이터를 주고받는 데 사용되는 객체이다.
        - VO(Value Object)는 객체의 고유한 식별보다 값 자체를 표현(객체가 달라도 내부 값이 같다면 동등하다고 보는 객체) ex) 금액, 주소, 좌표
    - 데이터베이스의 게시판 테이블 컬럼과 매칭

2. 마이바티스 설정하기
    - 자바는 카멜 표기법을 사용하고 데이터베이스는 스네이크 표기법을 사용하기 때문에 설정이 필요하다.
        - 데이터베이스에서는 board_idx로 조회되지만 DTO의 변수는 boardIdx라는 이름을 가지고 있기 때문에 양측의 데이터를 매핑해 주어야 한다.
    - [application.properties](./src/main/resources/application.properties) 설정 추가: 마이바티스가 제공하는 설정 중 mapUnderscoreToCamelCase를 true로 설정한다.
    - [DatabaseConfiguration.java](./src/main/java/board/configuration/DatabaseConfiguration.java)에 설정값 적용

3. 컨트롤러 영역 [BoardController.java](./src/main/java/board/board/controller/BoardController.java)
    - 전달받은 요청에 필요한 비즈니스 로직(Service)을 호출하고 응답을 구성한다.

4. 서비스 영역 [BoardService.java](./src/main/java/board/board/service/BoardService.java), [BoardServiceImpl.java](./src/main/java/board/board/service/BoardServiceImpl.java)
    - 일반적으로 서비스 영역은 Service 인터페이스와 이를 구현한 ServiceImpl 클래스로 구성한다.
        - 하나의 인터페이스를 여러 클래스가 구현할 수 있다. 
        - 컨트롤러는 구체적인 구현 클래스가 아닌 인터페이스에 의존한다. => 구현체를 교체해도 컨트롤러의 타입을 변경할 필요가 없다.(느슨한 결합: loose coupling)
        - 해당 인터페이스의 구현체가 Spring Bean으로 한 개만 등록되어 있다면 스프링이 자동 주입하며, 여러 개 등록되어 있다면 주입 대상을 지정하기 위해 @Primary 또는 @Qualifier 어노테이션이 필요할 수 있다. 또는 주입받는 변수명을 해당 구현체의 Bean 이름과 일치시켜 주입 대상을 지정할 수도 있다.
        
5. 매퍼 영역 [BoardMapper.java](./src/main/java/board/board/mapper/BoardMapper.java)

6. SQL 작성하기 [sql-board.xml](./src/main/resources/mapper/board/sql-board.xml)

7. 뷰 작성하기 [boardList.html](./src/main/resources/templates/board/boardList.html)

8. [실행 결과 확인하기](localhost:8080/board/openBoardList.do)
    - [schema.sql](./src/main/resources/sql/schema.sql)의 INSERT 쿼리로 데이터를 입력하고 애플리케이션을 실행하고 게시글 목록을 조회하여 게시글이 보이는 것을 확인한다.

#### 게시글 등록 기능 만들기
1. 게시글 등록 화면 만들기 [boardWrite.html](./src/main/resources/templates/board/boardWrite.html)

2. 컨트롤러 영역 [BoardController.java](./src/main/java/board/board/controller/BoardController.java)
    - openBoardWrite(), insertBoard() 메서드 추가
    - 컨트롤러 메서드의 DTO 매개변수에 @ModelAttribute 어노테이션이 생략되어 있다.
        - 일반적인 복합 타입의 매개변수에는 @ModelAttribute가 암묵적으로 적용된다.
        - @ModelAttribute의 기능
          - 요청 파라미터를 객체에 자동으로 바인딩한다.
          - 해당 객체를 Model에 추가하여 뷰에서 사용할 수 있도록 한다.
    - Spring MVC는 일반적으로 요청마다 새로운 DTO 객체를 생성하고 요청 데이터를 바인딩한다.
    - Spring MVC가 자동으로 수행하는 과정
        - BoardDto 객체 생성
        - form의 name과(요청 파라미터명) DTO의 필드명 비교
        - 일치하는 필드에 요청 데이터 저장
        - BoardDto 객체를 Model에 추가
        - 데이터가 담긴 BoardDto 객체를 컨트롤러 메서드의 매개변수에 전달

3. 서비스 및 매퍼 영역 [BoardService.java](./src/main/java/board/board/service/BoardService.java), [BoardServiceImpl.java](./src/main/java/board/board/service/BoardServiceImpl.java), [BoardMapper.java](./src/main/java/board/board/mapper/BoardMapper.java)

4. SQL 작성하기 [sql-board.xml](./src/main/resources/mapper/board/sql-board.xml)

5. [실행 결과 확인하기](localhost:8080/board/openBoardWrite.do)

#### 게시글 상세 화면 만들기
1. 목록 화면 수정하기 [boardList.html](./src/main/resources/templates/board/boardList.html)
    - <a> 태그를 이용해서 게시글 상세 화면으로 링크를 연결한다.

2. 컨트롤러 영역 [BoardController.java](./src/main/java/board/board/controller/BoardController.java)
    - @RequestMapping("/board/openBoardDetail.do")

3. 서비스 및 매퍼 영역 [BoardService.java](./src/main/java/board/board/service/BoardService.java), [BoardServiceImpl.java](./src/main/java/board/board/service/BoardServiceImpl.java), [BoardMapper.java](./src/main/java/board/board/mapper/BoardMapper.java)

4. SQL 작성하기 [sql-board.xml](./src/main/resources/mapper/board/sql-board.xml)

5. 뷰 작성하기 [boardDetail.html](./src/main/resources/templates/board/boardDetail.html)

6. [실행 결과 확인하기](localhost:8080/board/openBoardDetail.do?boardIdx=1)

#### 게시글 수정 및 삭제 기능 만들기
1. 뷰 변경하기 [boardDetail.html](./src/main/resources/templates/board/boardDetail.html)
    - jQuery: HTML 요소 조작, 이벤트 처리, AJAX 통신 등을 간편하게 할 수 있도록 만든 JavaScript 라이브러리
    
2. 컨트롤러 영역 [BoardController.java](./src/main/java/board/board/controller/BoardController.java)
    - @RequestMapping("board/updateBoard.do")
    - @RequestMapping("board/deleteBoard.do")

3. 서비스 및 매퍼 영역 [BoardService.java](./src/main/java/board/board/service/BoardService.java), [BoardServiceImpl.java](./src/main/java/board/board/service/BoardServiceImpl.java), [BoardMapper.java](./src/main/java/board/board/mapper/BoardMapper.java

4. SQL 작성하기 [sql-board.xml](./src/main/resources/mapper/board/sql-board.xml)