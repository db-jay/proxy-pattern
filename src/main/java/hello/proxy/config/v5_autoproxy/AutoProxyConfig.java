package hello.proxy.config.v5_autoproxy;

import hello.proxy.config.AppV1Config;
import hello.proxy.config.AppV2Config;
import hello.proxy.config.v3_proxyfactory.advice.LogTraceAdvice;
import hello.proxy.trace.logtrace.LogTrace;
import org.springframework.aop.Advisor;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({AppV1Config.class, AppV2Config.class})
public class AutoProxyConfig {


    // 스프링은 자동 프록시 생성기라는( AnnotationAwareAspectJAutoProxyCreator ) 빈 후처리기를 자동으로 등록해준다!
//    @Bean
    public Advisor advisor1(LogTrace logtrace) { // advisor만 등록하면 끝!
        // pointcut
        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
        pointcut.setMappedNames("request*", "order*", "save*");

        //advice
        LogTraceAdvice advice = new LogTraceAdvice(logtrace);
        return new DefaultPointcutAdvisor(pointcut, advice);
    }

//    @Bean
    public Advisor advisor2(LogTrace logTrace) {
        // pointcut

        // AspectJExpressionPointcut : AspectJ 포인트컷 표현식 적용
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();

        /*  AspectJ가 제공하는 포인트컷 표현식.
            * : 모든 반환 타입
            * hello.proxy.app.. : 해당 패키지와 그 하위 패키지
            *(..) : * 모든 메서드 이름, (..) 파라미터는 상관 없음
        */
        pointcut.setExpression("execution(* hello.proxy.app..*(..))"); // hello.proxy.app 패키지에 있어야 AOP(프록시 적용)대상이 되도록 제한

        // advice
        LogTraceAdvice advice = new LogTraceAdvice(logTrace);
        return new DefaultPointcutAdvisor(pointcut, advice);
    }

    @Bean
    public Advisor advisor3(LogTrace logTrace) {
        // pointcut

        // AspectJExpressionPointcut : AspectJ 포인트컷 표현식 적용
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();

        /*  AspectJ가 제공하는 포인트컷 표현식.
            * : 모든 반환 타입
            * hello.proxy.app.. : 해당 패키지와 그 하위 패키지
            *(..) : * 모든 메서드 이름, (..) 파라미터는 상관 없음
        */
        pointcut.setExpression("execution(* hello.proxy.app..*(..)) && !execution(* hello.proxy.app..noLog(..))"); // noLog 메서드는 프록시 대상에서 제외

        // advice
        LogTraceAdvice advice = new LogTraceAdvice(logTrace);
        return new DefaultPointcutAdvisor(pointcut, advice);
    }
}
