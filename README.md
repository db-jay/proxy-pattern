# Spring Proxy Pattern & AOP 학습 프로젝트

Spring에서 프록시 패턴을 활용하여 AOP가 어떻게 동작하는지 단계별로 학습하는 프로젝트입니다.

## 학습 내용

### 1. 순수 프록시 패턴
- **프록시 패턴**: `Subject` 인터페이스를 구현한 `CacheProxy`를 통해 캐싱 기능 추가
- **데코레이터 패턴**: `MessageDecorator`, `TimeDecorator`를 체이닝하여 부가 기능 적용

### 2. 구체 클래스 기반 프록시
- 인터페이스 없이 구체 클래스를 상속받아 프록시 구현
- `TimeProxy`가 `ConcreteLogic`을 상속받아 실행 시간 측정

### 3. JDK 동적 프록시
- Java Reflection API를 활용한 동적 프록시 생성
- `InvocationHandler`를 구현하여 공통 로직 적용
- 인터페이스 기반으로만 프록시 생성 가능

### 4. Spring 프록시 팩토리
- `ProxyFactory`를 사용하여 JDK 동적 프록시/CGLIB 자동 선택
- `Advice`, `Pointcut`, `Advisor` 개념 학습
- 인터페이스가 있으면 JDK 동적 프록시, 없으면 CGLIB 사용

### 5. 빈 후처리기 (BeanPostProcessor)
- 스프링 빈 등록 시점에 프록시로 교체
- `PackageLogTracePostProcessor`로 특정 패키지의 빈만 프록시 적용

### 6. 자동 프록시 생성기
- `AnnotationAwareAspectJAutoProxyCreator`를 통한 자동 프록시 생성
- Pointcut으로 프록시 적용 대상 필터링

### 7. Spring AOP (@Aspect)
- `@Aspect`, `@Around` 애노테이션 기반 AOP 구현
- AspectJ 표현식을 사용한 Pointcut 정의
- `ProceedingJoinPoint`로 대상 메서드 호출

## 프로젝트 구조

```
src/
├── main/java/hello/proxy/
│   ├── app/
│   │   ├── v1/          # 인터페이스 기반 애플리케이션
│   │   ├── v2/          # 구체 클래스 기반 애플리케이션
│   │   └── v3/          # 컴포넌트 스캔 기반 애플리케이션
│   ├── config/
│   │   ├── v1_proxy/    # 수동 프록시 설정
│   │   ├── v2_dynamicproxy/  # JDK 동적 프록시 설정
│   │   ├── v3_proxyfactory/  # 프록시 팩토리 설정
│   │   ├── v4_postprocessor/ # 빈 후처리기 설정
│   │   ├── v5_autoproxy/     # 자동 프록시 설정
│   │   └── v6_aop/           # @Aspect AOP 설정
│   └── trace/           # 로그 추적 유틸리티
│
└── test/java/hello/proxy/
    ├── pureproxy/       # 순수 프록시/데코레이터 패턴 테스트
    ├── jdkdynamic/      # JDK 동적 프록시 테스트
    ├── proxyfactory/    # 프록시 팩토리 테스트
    ├── advisor/         # Advisor 테스트
    └── postprocessor/   # 빈 후처리기 테스트
```

## 핵심 개념 정리

| 개념 | 설명 |
|------|------|
| Advice | 프록시가 호출하는 부가 기능 (로깅, 트랜잭션 등) |
| Pointcut | 어디에 부가 기능을 적용할지 판단하는 필터링 로직 |
| Advisor | Advice + Pointcut을 하나로 묶은 것 |
| @Aspect | 여러 Advisor를 편리하게 생성하는 애노테이션 |

## 기술 스택
- Java 17+
- Spring Boot
- Gradle
