package in.strikes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//@Component
public class CartService implements BeanNameAware, ApplicationContextAware  /*, DisposableBean  implements InitializingBean*/ {


    Map<Integer , String> map;

    public CartService() {
        map = new HashMap<>();
        System.out.println("cart service con. called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("bean name is " +name);
    }


    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("application name is " +applicationContext.getClass());
    }

    @PostConstruct
    public void start2(){
        System.out.println("Bean Is Ready");
        map.put(1,"om");
        map.put(2, "shiv");
    }


//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Bean Is Ready");
//             map.put(1,"om");
//             map.put(2, "shiv");
//    }

//    public void start(){
//                System.out.println("Bean Is Ready");
//             map.put(1,"om");
//             map.put(2, "shiv");
//    }



    public void addToCart(){
        System.out.println("added to cart");
    }public String getValue(int key){
        return map.get(key);
    }

    @PreDestroy
    public void stop(){
        map.clear();
        System.out.println("stop");
    }

//    public void stop(){
//        System.out.println("stop");
//    }

//    @Override
//    public void destroy() throws Exception {
//        System.out.println("bean is destroy");
//    }
}
