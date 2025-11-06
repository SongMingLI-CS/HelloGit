package edu.biwu.json;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONWriter;
import edu.biwu.Student;
import org.junit.Test;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class JSONTest02 {
    @Test
    public void testObjectToJson() {
        Student student = new Student( "张三", 18, "男", "北京", 1);
        System.out.println(JSON.toJSONString(student));
    }

    @Test
    public void testJsonToObject() {
        String json = "{\"id\":1,\"name\":\"张三\",\"age\":18,\"sex\":\"男\",\"address\":\"北京\"}";
        Student student = JSON.parseObject(json, Student.class);
        System.out.println(student);
    }
    @Test
    public void testListToJson() {
        List<Student> students = Arrays.asList(new Student("张三", 18, "男", "北京", 1), new Student("李四", 19, "女", "上海", 2),
        new Student("王五", 20, "男", "广州", 3));
        System.out.println(JSON.toJSONString(students));
        System.out.println(JSON.toJSONString(students, JSONWriter.Feature.PrettyFormat));
    }

    @Test
    public void testJsonToList() {
        String json = "[{\"id\":1,\"name\":\"张三\",\"age\":18,\"sex\":\"男\",\"address\":\"北京\"},{\"id\":2,\"name\":\"李四\",\"age\":19,\"sex\":\"女\",\"address\":\"上海\"}]";
        JSONArray.parseArray(json, Student.class).forEach(System.out::println);
    }

    @Test
    public void testMapToJson() {
        List<Student> students = Arrays.asList(new Student("张三", 18, "男", "北京", 1), new Student("李四", 19, "女", "上海", 2));
        Map<String, Student> collect = students.stream().collect(Collectors.toMap(stu -> stu.getId() + "", student -> student));
        System.out.println(JSON.toJSONString(collect, JSONWriter.Feature.PrettyFormat));
    }

    }

