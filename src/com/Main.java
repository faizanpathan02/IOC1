package com;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Main {

    public static void main(String[] args) {

        // reading the xml file
        //XMLBeanFactory

        Resource resource = new ClassPathResource("beans.xml");
        BeanFactory beanFactory = new XmlBeanFactory(resource);
        Product product = (Product) beanFactory.getBean("product");
        System.out.println(product.placeOrder());

        //ApplicationContext - Multiple beans can be read in ApplicationContext

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");
        Product product1 = (Product) applicationContext.getBean("product");
        System.out.println(product1.placeOrder());
    }
}