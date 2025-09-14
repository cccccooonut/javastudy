package com.example.projectjava;

import com.example.projectjava.bean.StudentBean;
import com.example.projectjava.bean.ThingBean;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.HashMap;

@SpringBootTest
class ProjectJavaApplicationTests {

    @Test
    void contextLoads() throws JsonProcessingException {
        StudentBean studentBean = new StudentBean("001","john",18);
        ObjectMapper om1=new ObjectMapper();
        String json1=om1.writeValueAsString(studentBean);
        System.out.println(json1);

        HashMap<String,Object> map=new HashMap<>();
        map.put("id","002");
        map.put("name","jane");
        map.put("age",19);
        ObjectMapper om2=new ObjectMapper();
        String json2=om2.writeValueAsString(map);
        System.out.println(json2);

        ArrayList<StudentBean> studentBeanList=new ArrayList<>();
        StudentBean s1=new StudentBean("002","peter",18);
        StudentBean s2=new StudentBean("003","jane",19);
        studentBeanList.add(s1);
        studentBeanList.add(s2);
        ObjectMapper om3=new ObjectMapper();
        String json3=om3.writeValueAsString(studentBeanList);
        System.out.println(json3);

        ArrayList<ThingBean> thingBeanList=new ArrayList<>();
        ThingBean t1=new ThingBean("0001","book",10,20);
        ThingBean t2=new ThingBean("002","pen",5,10);
        ThingBean t3=new ThingBean("003","pencil",2,5);
        thingBeanList.add(t1);
        thingBeanList.add(t2);
        thingBeanList.add(t3);
        ObjectMapper om4=new ObjectMapper();
        String json4=om4.writeValueAsString(thingBeanList);
        System.out.println(json4);
    }

}
