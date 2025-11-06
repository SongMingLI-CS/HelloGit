package edu.biwu.json;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import edu.biwu.Student;
import org.junit.Test;

import java.rmi.MarshalledObject;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class JSONTest01 {
    @Test
    public void testObjectToJSON() {
        Student student = new Student("张三", 18, "男", "北京", 1);
        String json = JSONUtil.toJsonStr(student);
        System.out.println(json);
    }
    @Test
    public void testJSONToObject() {
        String json = "{\"id\":1,\"name\":\"张三\",\"age\":18,\"sex\":\"男\",\"address\":\"北京\"}";//需要转义,故而有这么多\
        Student student = JSONUtil.toBean(json, Student.class);
        System.out.println(student);
    }
    @Test
    public void testArrayToJSON() {
        Student[] students = new Student[2];
        students[0] = new Student("张三", 18, "男", "北京", 1);
        students[1] = new Student("李四", 19, "女", "上海", 2);
        String json = JSONUtil.toJsonStr(students);
        System.out.println(json);
    }
    @Test
    public void testArrayToJSON2() {
        List<Student> students = Arrays.asList(
                new Student("张三", 18, "男", "北京", 1),
                new Student("李四", 19, "女", "上海", 2)
        );
        String json = JSONUtil.toJsonStr(students);
        System.out.println(json);
    }
    @Test
    public void testJSONToArray() {
        String json = "[{\"id\":1,\"name\":\"张三\",\"age\":18,\"sex\":\"男\",\"address\":\"北京\"},{\"id\":2,\"name\":\"李四\",\"age\":19,\"sex\":\"女\",\"address\":\"上海\"}]";
        List<Student> students = JSONUtil.toList(json, Student.class);
        System.out.println(students);
        students.forEach(System.out::println);
    }
    @Test
    public void testMapToJSON() {
        List<Student> students = Arrays.asList(
                new Student("张三", 18, "男", "北京", 1),
                new Student("李四", 19, "女", "上海", 2)
        );
        //将students集合转为map集合
        Map<String, Student> map = students.stream().collect(Collectors.toMap(stu->stu.getId()+ "",stu->stu));
        //将map转为json
        System.out.println(JSONUtil.toJsonStr(map));
        System.out.println(JSONUtil.toJsonPrettyStr(map));
    }


}
