package in.strikes;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

//@Component("userBean")
public class User  implements BeanNameAware , ApplicationContextAware {


    public User(){
        System.out.println("user called con");
    }
    @Override
    public void setBeanName(String name){
        System.out.println("bean name is " +name);

    }
    public String getBean(){
        return "userBean";
    }



    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("application name is " +applicationContext.getClass());
    }
}

// callback method
