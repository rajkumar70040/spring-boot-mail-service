package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.service.IpurchaseOrder;

@SpringBootApplication
public class SpringBootMailSendMailApplication {

    public static void main(String[] args) {
        // get IOC container
        ApplicationContext ctx = SpringApplication.run(SpringBootMailSendMailApplication.class, args);

        // get Service class object
        IpurchaseOrder order = ctx.getBean("purchaseService", IpurchaseOrder.class);

        // invoke method
        try {
            String msg = order.purchase(
                    new String[] { "shirt", "trouser", "watch" },
                    new double[] { 6000, 7800, 7899 },
                    new String[] { "yadavraj70040@gmail.com", "rajkmar2533@gmail.com", "mukul123@gmail.com" }
            );

            System.out.println(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // close container
        ((ConfigurableApplicationContext) ctx).close();
    }
}
